const API = '/api';
let currentType = 'ALL';
let selectedVehicle = null;

const $ = (id) => document.getElementById(id);
const esc = (s) => String(s ?? '').replace(/[&<>"']/g, c =>
  ({ '&': '&amp;', '<': '&lt;', '>': '&gt;', '"': '&quot;', "'": '&#39;' }[c]));
const money = (n) => '₹' + Number(n).toLocaleString('en-IN', { maximumFractionDigits: 2 });

async function request(url, options) {
  const res = await fetch(url, options);
  if (!res.ok) {
    let msg = 'Something went wrong';
    try { const e = await res.json(); msg = e.message || msg; } catch (_) {}
    throw new Error(msg);
  }
  return res.json();
}

function showMessage(text, type = 'success') {
  const box = $('message');
  box.textContent = text;
  box.className = 'message ' + type;
  setTimeout(() => box.classList.add('hidden'), 3500);
}

/* ---------------- Tabs & filters ---------------- */
document.querySelectorAll('.tab').forEach(btn => btn.addEventListener('click', () => {
  document.querySelectorAll('.tab').forEach(b => b.classList.remove('active'));
  btn.classList.add('active');
  document.querySelectorAll('.panel').forEach(p => p.classList.add('hidden'));
  $(btn.dataset.tab).classList.remove('hidden');
  if (btn.dataset.tab === 'rentals') loadRentals();
  if (btn.dataset.tab === 'vehicles') loadVehicles();
}));

document.querySelectorAll('.filter').forEach(btn => btn.addEventListener('click', () => {
  document.querySelectorAll('.filter').forEach(b => b.classList.remove('active'));
  btn.classList.add('active');
  currentType = btn.dataset.type;
  loadVehicles();
}));

/* ---------------- Vehicles ---------------- */
function details(v) {
  if (v.type === 'Car') return `${v.seats} seats`;
  if (v.type === 'Jeep') return v.fourWheelDrive ? '4x4 drive' : '2WD';
  if (v.type === 'Bike') return `${v.engineCc} cc`;
  return '';
}

async function loadVehicles() {
  try {
    const vehicles = await request(`${API}/vehicles?type=${currentType}`);
    $('vehicleList').innerHTML = vehicles.map(v => `
      <div class="card vehicle">
        <span class="badge ${esc(v.type)}">${esc(v.type)}</span>
        <h3>${esc(v.brand)} ${esc(v.model)}</h3>
        <p>${esc(v.registrationNumber)} • ${esc(details(v))}</p>
        <div class="price">${money(v.baseRatePerDay)} / day</div>
        <div class="status ${v.available ? 'ok' : 'no'}">${v.available ? '● Available' : '● Rented out'}</div>
        <br>
        <button class="btn" ${v.available ? '' : 'disabled'} data-id="${v.id}">Rent now</button>
      </div>`).join('') || '<p>No vehicles found.</p>';

    document.querySelectorAll('#vehicleList button[data-id]').forEach(b =>
      b.addEventListener('click', () => openRentDialog(vehicles.find(v => v.id == b.dataset.id))));
  } catch (e) { showMessage(e.message, 'error'); }
}

/* ---------------- Rent dialog ---------------- */
async function updateQuote() {
  const days = parseInt($('rDays').value, 10);
  if (!selectedVehicle || !(days >= 1)) { $('rTotal').textContent = '₹0'; return; }
  try {
    const q = await request(`${API}/vehicles/${selectedVehicle.id}/quote?days=${days}`);
    $('rTotal').textContent = money(q.total);
  } catch (e) { $('rTotal').textContent = '—'; }
}

function openRentDialog(vehicle) {
  selectedVehicle = vehicle;
  $('rentTitle').textContent = `Rent ${vehicle.brand} ${vehicle.model}`;
  $('rentForm').reset();
  $('rDays').value = 1;
  updateQuote();
  $('rentDialog').showModal();
}

$('rDays').addEventListener('input', updateQuote);
$('rentCancel').addEventListener('click', () => $('rentDialog').close());

$('rentForm').addEventListener('submit', async (e) => {
  e.preventDefault();
  try {
    const r = await request(`${API}/rentals`, {
      method: 'POST',
      headers: { 'Content-Type': 'application/json' },
      body: JSON.stringify({
        vehicleId: selectedVehicle.id,
        customerName: $('rName').value,
        customerPhone: $('rPhone').value,
        days: parseInt($('rDays').value, 10)
      })
    });
    $('rentDialog').close();
    showMessage(`Booked! Total bill: ${money(r.totalAmount)}`);
    loadVehicles();
  } catch (err) { showMessage(err.message, 'error'); }
});

/* ---------------- Rentals ---------------- */
async function loadRentals() {
  try {
    const rentals = await request(`${API}/rentals`);
    $('rentalBody').innerHTML = rentals.slice().reverse().map(r => `
      <tr>
        <td>${r.id}</td>
        <td>${esc(r.customerName)}</td>
        <td>${esc(r.customerPhone)}</td>
        <td>${esc(r.vehicle.type)} - ${esc(r.vehicle.brand)} ${esc(r.vehicle.model)}</td>
        <td>${r.days}</td>
        <td>${money(r.totalAmount)}</td>
        <td>${esc(r.rentedOn)}</td>
        <td>${r.returned ? 'Returned' : 'Active'}</td>
        <td>${r.returned ? '' : `<button class="btn" data-rid="${r.id}">Return</button>`}</td>
      </tr>`).join('') || '<tr><td colspan="9">No rentals yet.</td></tr>';

    document.querySelectorAll('button[data-rid]').forEach(b =>
      b.addEventListener('click', async () => {
        try {
          await request(`${API}/rentals/${b.dataset.rid}/return`, { method: 'PUT' });
          showMessage('Vehicle returned');
          loadRentals();
        } catch (e) { showMessage(e.message, 'error'); }
      }));
  } catch (e) { showMessage(e.message, 'error'); }
}

/* ---------------- Add vehicle ---------------- */
function toggleExtraFields() {
  const t = $('aType').value;
  $('seatsBox').classList.toggle('hidden', t !== 'Car');
  $('fwdBox').classList.toggle('hidden', t !== 'Jeep');
  $('ccBox').classList.toggle('hidden', t !== 'Bike');
}
$('aType').addEventListener('change', toggleExtraFields);

$('addForm').addEventListener('submit', async (e) => {
  e.preventDefault();
  try {
    await request(`${API}/vehicles`, {
      method: 'POST',
      headers: { 'Content-Type': 'application/json' },
      body: JSON.stringify({
        type: $('aType').value,
        brand: $('aBrand').value,
        model: $('aModel').value,
        registrationNumber: $('aReg').value,
        baseRatePerDay: parseFloat($('aRate').value),
        seats: parseInt($('aSeats').value, 10),
        fourWheelDrive: $('aFwd').value === 'true',
        engineCc: parseInt($('aCc').value, 10)
      })
    });
    $('addForm').reset();
    toggleExtraFields();
    showMessage('Vehicle added successfully');
  } catch (err) { showMessage(err.message, 'error'); }
});

loadVehicles();
