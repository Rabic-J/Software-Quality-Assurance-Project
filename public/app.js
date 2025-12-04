
async function login() {
  const username = document.getElementById('username').value;
  const password = document.getElementById('password').value;

  const response = await fetch('/login', {
    method: 'POST',
    headers: { 'Content-Type': 'application/json' },
    body: JSON.stringify({ username, password })
  });

  const result = await response.json();
  if (result.success) {
    renderMainMenu();
    if (result.notification && result.notification.trim() !== '') {
      document.getElementById('notify').innerHTML = result.notification;
    }
  }
}


async function logout() {
  await fetch('/logout', { method: 'POST' });
  renderLogin();
}

function renderLogin() {
  document.getElementById('menu').innerHTML = `
    <h2>Login</h2>
    <input id="username" placeholder="Username">
    <input id="password" placeholder="Password" type="password">
    <button id="loginBtn" onclick="login()">Login</button>
  `;
}

function renderMainMenu() {
  document.getElementById('menu').innerHTML = `
    <h2>Main Menu</h2>
    <button id="borrowMenuBtn" onclick="renderBorrowMenu()">Borrow a Book</button>
    <button id="returnMenuBtn" onclick="renderReturnMenu()">Return a Book</button>
    <button id="logoutBtn" onclick="logout()">Logout</button>
  `;
}

async function renderBorrowMenu() {
  const response = await fetch('/books');
  const data = await response.json(); // { books, borrowedCount }
  const books = data.books;
  const booksHtml = books.map(b => `
    <div id="book_${b.id}" class="book-item">
      <input type="radio" name="selectedBook" value="${b.id}">
      <span "class="book-title">${b.title}</span>
      <span class="book-author">by ${b.author}</span>
      <span class="book-status">[${b.status}]</span>
      <span class="book-due">Due: ${b.dueDate}</span>
    </div>
  `).join('');


  document.getElementById('menu').innerHTML = `
    <h2>Borrow Book</h2>
    <p>You have borrowed ${data.borrowedCount} book(s).</p>
    <hr>
    ${booksHtml}
    <hr>
    <button id="checkoutBtn" onclick="checkoutSelectedBook()" disabled>Check Out</button>
    <button id="holdBtn" onclick="holdSelectedBook()" disabled>Place Hold</button>
    <button id="mainMenuBtn" onclick="renderMainMenu()">Return to Main Menu</button>
  `;

  // Enable buttons when a book is selected
  document.querySelectorAll('input[name="selectedBook"]').forEach(radio => {
    radio.addEventListener('change', () => {
      document.getElementById('checkoutBtn').disabled = false;
      document.getElementById('holdBtn').disabled = false;
    });
  });
}

function checkoutSelectedBook() {
  const selected = document.querySelector('input[name="selectedBook"]:checked');
  if (!selected) {
    document.getElementById('notif').innerHTML ="Please select a book to check out.";
    return;
  }
  borrowBook(selected.value);
  renderBorrowMenu();
}

function holdSelectedBook() {
  const selected = document.querySelector('input[name="selectedBook"]:checked');
  if (!selected) {
    document.getElementById('notif').innerHTML ="Please select a book to place a hold.";
    return;
  }
  placeHold(selected.value);
  renderBorrowMenu();
}

async function borrowBook(id) {
  const response = await fetch(`/borrow/${id}`, { method: 'POST' });
  const result = await response.json();
  document.getElementById('notify').innerHTML = result.message;
}

async function placeHold(id) {
  const response = await fetch(`/hold/${id}`, { method: 'POST' });
  const result = await response.json();
  document.getElementById('notify').innerHTML = result.message;
}

async function renderReturnMenu() {
  const response = await fetch('/borrowedBooks');
  const books = await response.json();

  if (books.length === 0) {
    renderMainMenu();
    document.getElementById('notify').innerHTML ="Notification: You currently have no books checked out";
  } else {
    const booksHtml = books.map(b => `
      <div id="book_${b.id}" class="book-item">
        <input type="radio" name="selectedBook" value="${b.id}">
        <span class="book-title">${b.title}</span>
        <span class="book-author">by ${b.author}</span>
        <span class="book-status">[${b.status}]</span>
        <span class="book-due">Due: ${b.dueDate}</span>
      </div>
    `).join('');


    document.getElementById('menu').innerHTML = `
      <h2>Return Book</h2>
      <hr>
      ${booksHtml}
      <hr>
      <button id="returnBtn" onclick="returnSelectedBook()" disabled>Return</button>
      <button id="mainMenuBtn" onclick="renderMainMenu()">Return to Main Menu</button>
    `;

    // Enable buttons when a book is selected
    document.querySelectorAll('input[name="selectedBook"]').forEach(radio => {
      radio.addEventListener('change', () => {
      document.getElementById('returnBtn').disabled = false;
      })
    });
  }
}
function returnSelectedBook() {
  const selected = document.querySelector('input[name="selectedBook"]:checked');
  if (!selected) {
    document.getElementById('notify').innerHTML =`Please select a book to return.`;
    return;
  }
  returnBook(selected.value);
  renderReturnMenu();
}

async function returnBook(id) {
  const response = await fetch(`/return/${id}`, { method: 'POST' });
  const result = await response.json();
  document.getElementById('notify').innerHTML = result.message;
}

renderLogin();
