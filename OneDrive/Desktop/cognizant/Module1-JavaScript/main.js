// Module1-JavaScript: main.js
console.log('Welcome to the Community Portal');

window.addEventListener('load', () => {
  alert('Page fully loaded — welcome!');
});

// Sample data (will be replaced by fetch from events.json)
let events = [];

class EventItem {
  constructor(name, date, seats, category, location) {
    this.name = name;
    this.date = new Date(date);
    this.seats = seats;
    this.category = category;
    this.location = location;
  }
  checkAvailability() {
    return this.seats > 0 && this.date >= new Date();
  }
}

// --- Helpers and UI rendering ---
const container = document.getElementById('eventContainer');
const spinner = document.getElementById('spinner');
const eventSelect = document.getElementById('eventSelect');
const messages = document.getElementById('messages');

function renderEvents(list) {
  container.innerHTML = '';
  list.forEach((ev, idx) => {
    if (!ev.checkAvailability()) return; // hide past or full events
    const card = document.createElement('div');
    card.className = 'card';
    card.innerHTML = `
      <h3>${ev.name}</h3>
      <p><strong>Date:</strong> ${ev.date.toLocaleDateString()}</p>
      <p><strong>Seats:</strong> <span id="seats-${idx}">${ev.seats}</span></p>
      <p><strong>Category:</strong> ${ev.category}</p>
      <p><strong>Location:</strong> ${ev.location}</p>
      <button data-idx="${idx}" class="register">Register</button>
    `;
    container.appendChild(card);
  });
}

function populateSelect(list) {
  eventSelect.innerHTML = '';
  list.forEach((ev, idx) => {
    const opt = document.createElement('option');
    opt.value = idx;
    opt.textContent = `${ev.name} — ${ev.date.toLocaleDateString()}`;
    eventSelect.appendChild(opt);
  });
}

// --- CRUD and functional utilities ---
function addEvent(name, date, seats, category, location) {
  const e = new EventItem(name, date, seats, category, location);
  events.push(e);
}

function filterEventsByCategory(category, callback) {
  const result = category === 'all' ? events.slice() : events.filter(e => e.category === category);
  if (callback && typeof callback === 'function') callback(result);
  return result;
}

function registerUser(name, email, eventIdx) {
  try {
    if (!name || !email) throw new Error('Name and email are required');
    const ev = events[eventIdx];
    if (!ev) throw new Error('Event not found');
    if (ev.seats <= 0) throw new Error('No seats available');
    ev.seats--; // decrement seats
    // update UI
    renderEvents(events);
    populateSelect(events);
    messages.textContent = `Registered ${name} for ${ev.name}`;
  } catch (err) {
    console.error('Registration error', err);
    messages.textContent = `Error: ${err.message}`;
  }
}

// Closure example: track total registrations per category
function categoryRegistrationTracker(category) {
  let count = 0;
  return function increment() {
    count++;
    return count;
  };
}

// --- Sample usage and DOM wiring ---
// Basic sample events (also available in events.json)
addEvent('Summer Music Night', '2026-07-15', 50, 'music', 'Main Stage');
addEvent('Farmers Market', '2026-06-01', 20, 'market', 'Town Square');
addEvent('Park Cleanup', '2026-05-20', 0, 'volunteer', 'Riverside'); // full or past tests

// Render initial
renderEvents(events);
populateSelect(events);

// Event delegation for register buttons
container.addEventListener('click', (e) => {
  if (e.target && e.target.matches('button.register')) {
    const idx = parseInt(e.target.getAttribute('data-idx'), 10);
    const name = document.querySelector('form[name]') ? '' : '';
    // For demo, use prompt to capture name/email
    const userName = prompt('Enter your name');
    const userEmail = prompt('Enter your email');
    registerUser(userName, userEmail, idx);
  }
});

// Filter by category
const categoryFilter = document.getElementById('categoryFilter');
categoryFilter.addEventListener('change', (e) => {
  const list = filterEventsByCategory(e.target.value);
  renderEvents(list);
});

// Search by name (keydown quick search)
const searchInput = document.getElementById('searchInput');
searchInput.addEventListener('keydown', (e) => {
  if (e.key === 'Enter') {
    const term = e.target.value.toLowerCase();
    const list = events.filter(ev => ev.name.toLowerCase().includes(term));
    renderEvents(list);
  }
});

// Form handling
const regForm = document.getElementById('regForm');
regForm.addEventListener('submit', (e) => {
  e.preventDefault();
  const form = e.target;
  const name = form.elements['name'].value;
  const email = form.elements['email'].value;
  const idx = parseInt(form.elements['eventSelect'].value, 10);
  registerUser(name, email, idx);
});

// Load events via fetch (mock API)
const loadBtn = document.getElementById('loadBtn');
loadBtn.addEventListener('click', async () => {
  spinner.style.display = 'inline';
  try {
    const res = await fetch('events.json');
    if (!res.ok) throw new Error('Network response not ok');
    const data = await res.json();
    // overwrite events
    events = data.map(d => new EventItem(d.name, d.date, d.seats, d.category, d.location));
    renderEvents(events);
    populateSelect(events);
    console.log('Events loaded via fetch');
  } catch (err) {
    console.error('Fetch error', err);
    messages.textContent = `Fetch error: ${err.message}`;
  } finally {
    spinner.style.display = 'none';
  }
});

// Simulate POST registration with fetch + setTimeout
async function postRegistration(payload) {
  // simulate network delay
  return new Promise((resolve) => {
    setTimeout(() => {
      console.log('POST payload', payload);
      resolve({ status: 'ok', message: 'Registered (simulated)' });
    }, 1000);
  });
}

// Example jQuery usage for basic DOM effect
$(document).ready(() => {
  $('#registerBtn').click((e) => {
    e.preventDefault();
    $('.card').fadeOut(200).fadeIn(200);
  });
});
