const express = require('express');
const path = require('path');
const bodyParser = require('body-parser');

const app = express();
const PORT = 3000;

app.use(bodyParser.json());
app.use(express.static(path.join(__dirname, 'public')));



// In-memory data
let activeUser = null;
const users = [
  { username: 'alice', password: 'pass123', borrowedBooks: [], holds: [], bookLimit: 3 },
  { username: 'bob', password: 'pass456', borrowedBooks: [], holds: [], bookLimit: 3 },
  { username: 'charlie', password: 'pass789', borrowedBooks: [], holds: [], bookLimit: 3 }
];

const books = [
  { id: 1, title: 'The Great Gatsby', author: 'F. Scott Fitzgerald', status: 'Available', dueDate: '--------', holdQueue: [] },
  { id: 2, title: 'To Kill a Mockingbird', author: 'Harper Lee', status: 'Available', dueDate: '--------', holdQueue: [] },
  { id: 3, title: '1984', author: 'George Orwell', status: 'Available', dueDate: '--------', holdQueue: [] },
  { id: 4, title: 'Pride and Prejudice', author: 'Jane Austen', status: 'Available', dueDate: '--------', holdQueue: [] },
  { id: 5, title: 'The Hobbit', author: 'J.R.R. Tolkien', status: 'Available', dueDate: '--------', holdQueue: [] },
  { id: 6, title: 'Harry Potter', author: 'J.K. Rowling', status: 'Available', dueDate: '--------', holdQueue: [] },
  { id: 7, title: 'The Catcher in the Rye', author: 'J.D. Salinger', status: 'Available', dueDate: '--------', holdQueue: [] },
  { id: 8, title: 'Animal Farm', author: 'George Orwell', status: 'Available', dueDate: '--------', holdQueue: [] },
  { id: 9, title: 'Lord of the Flies', author: 'William Golding', status: 'Available', dueDate: '--------', holdQueue: [] },
  { id: 10, title: 'Jane Eyre', author: 'Charlotte Brontë', status: 'Available', dueDate: '--------', holdQueue: [] },
  { id: 11, title: 'Wuthering Heights', author: 'Emily Brontë', status: 'Available', dueDate: '--------', holdQueue: [] },
  { id: 12, title: 'Moby Dick', author: 'Herman Melville', status: 'Available', dueDate: '--------', holdQueue: [] },
  { id: 13, title: 'The Odyssey', author: 'Homer', status: 'Available', dueDate: '--------', holdQueue: [] },
  { id: 14, title: 'Hamlet', author: 'William Shakespeare', status: 'Available', dueDate: '--------', holdQueue: [] },
  { id: 15, title: 'War and Peace', author: 'Leo Tolstoy', status: 'Available', dueDate: '--------', holdQueue: [] },
  { id: 16, title: 'The Divine Comedy', author: 'Dante Alighieri', status: 'Available', dueDate: '--------', holdQueue: [] },
  { id: 17, title: 'Crime and Punishment', author: 'Fyodor Dostoevsky', status: 'Available', dueDate: '--------', holdQueue: [] },
  { id: 18, title: 'Don Quixote', author: 'Miguel de Cervantes', status: 'Available', dueDate: '--------', holdQueue: [] },
  { id: 19, title: 'The Iliad', author: 'Homer', status: 'Available', dueDate: '--------', holdQueue: [] },
  { id: 20, title: 'Ulysses', author: 'James Joyce', status: 'Available', dueDate: '--------', holdQueue: [] }
];

// ===================== INITIAL DATA =====================


// Helper functions
function findBook(id) {
  return books.find(b => b.id == id);
}

app.post('/reset', (req, res) => {
  // Reset active user
  activeUser = null;

  // Reset users
  users.forEach(u => {
    u.borrowedBooks = [];
    u.holds = [];
  });

  // Reset books
  books.forEach(b => {
    b.status = 'Available';
    b.dueDate = '--------';
    b.borrower = null;
    b.holdQueue = [];
  });

  res.json({ success: true, message: 'System reset successfully' });
});


app.post('/login', (req, res) => {
  const { username, password } = req.body;
  const user = users.find(u => u.username === username && u.password === password);

  if (user) {
    activeUser = user;

    // Check if any books in the user's hold list are now available AND user is first in queue
    const availableHolds = user.holds
      .map(id => books.find(b => b.id === id))
      .filter(book => book && book.status === 'On Hold' && book.holdQueue[0] === user.username);

    let notification = '';
    if (availableHolds.length > 0) {
      const titles = availableHolds.map(b => b.title).join(', ');
      notification = `Notification: The following books you placed on hold are now available for you: ${titles}`;
    }

    res.json({
      success: true,
      message: `Logged in as ${username}`,
      notification
    });
  } else {
    res.json({ success: false, message: 'Invalid credentials' });
  }
});

app.post('/logout', (req, res) => {
  activeUser = null;
  res.json({ success: true, message: 'Logged out' });
});

app.get('/books', (req, res) => {
  const borrowedCount = activeUser ? activeUser.borrowedBooks.length : 0;
  res.json({
    books,
    borrowedCount
  });
});

app.get('/borrowedBooks', (req, res) => {
  console.log("called")
  const borrowed = activeUser.borrowedBooks.map(id => books.find(b => b.id === id));
  res.json(borrowed);
});

app.post('/borrow/:id', (req, res) => {
  if (!activeUser) return res.json({ success: false, message: 'Not logged in' });

  const book = findBook(req.params.id);
  if (!book) return res.json({ success: false, message: 'Book not found' });

  if (activeUser.borrowedBooks.includes(book.id)) {
    return res.json({ success: false, message: 'You already have this book' });
  }
  if (activeUser.borrowedBooks.length >= activeUser.bookLimit) {
    return res.json({ success: false, message: 'Book limit reached' });
  }

  // ✅ Case 1: Book is Available
  if (book.status === 'Available') {
    book.status = 'Checked Out';
    book.borrower = activeUser.username;
    const due = new Date();
    due.setDate(due.getDate() + 14);
    book.dueDate = due.toISOString().split('T')[0];
    activeUser.borrowedBooks.push(book.id);
    return res.json({ success: true, message: `Borrowed ${book.title}`, book });
  }

  // ✅ Case 2: Book is On Hold
  if (book.status === 'On Hold') {
    if (book.holdQueue[0] === activeUser.username) {
      // ✅ User is first in queue → allow borrow
      book.holdQueue.shift();
      book.status = 'Checked Out';
      book.borrower = activeUser.username;
      const due = new Date();
      due.setDate(due.getDate() + 14);
      book.dueDate = due.toISOString().split('T')[0];
      activeUser.borrowedBooks.push(book.id);

      // Remove from user's hold list
      const holdIndex = activeUser.holds.indexOf(book.id);
      if (holdIndex !== -1) activeUser.holds.splice(holdIndex, 1);

      return res.json({ success: true, message: `Borrowed ${book.title} (from hold)`, book });
    } else {
      // ✅ User is in queue but not first
      return res.json({
        success: false,
        message: `Book is on hold. You are in the queue, but not first.`
      });
    }
  }


  // ✅ Otherwise, not available
  return res.json({ success: false, message: 'Book not available. Consider placing a hold.' });
});

app.post('/hold/:id', (req, res) => {
  if (!activeUser) return res.json({ success: false, message: 'Not logged in' });

  const book = findBook(req.params.id);
  if (!book) return res.json({ success: false, message: 'Book not found' });

  if (activeUser.borrowedBooks.includes(book.id)) {
    return res.json({ success: false, message: 'You already have this book' });
  }
  if (activeUser.holds.includes(book.id)) {
    return res.json({ success: false, message: 'You already have this book on hold' });
  }

  // Add user to hold queue
  book.holdQueue.push(activeUser.username);
  activeUser.holds.push(book.id);

  // ✅ Only change status if book is currently Available
  if (book.status === 'Available') {
    book.status = 'On Hold';
  }

  res.json({ success: true, message: `Placed hold on ${book.title}`, book });
});

app.post('/return/:id', (req, res) => {
  if (!activeUser) return res.json({ success: false, message: 'Not logged in' });
  const book = findBook(req.params.id);
  if (!book) return res.json({ success: false, message: 'Book not found' });

  const index = activeUser.borrowedBooks.indexOf(book.id);
  if (index === -1) return res.json({ success: false, message: 'You do not have this book' });

  activeUser.borrowedBooks.splice(index, 1);
  book.status = book.holdQueue.length > 0 ? 'On Hold' : 'Available';
  book.dueDate = '--------';
  book.borrower = null;
  res.json({ success: true, message: `Returned ${book.title}`, book });
});



app.listen(PORT, () => console.log(`Server running at http://localhost:${PORT}`));
