describe('Library Book Management', () => {
    beforeEach(() => {
        // Reset items before each test
        cy.request('POST', 'http://localhost:3000/reset');
        cy.visit('http://localhost:3000');
    });

    // 1. A1_scenario
    it('Tests the basic borrow-return cycle with two users and one book', () => {
// Setup
        // "<user1>" creates session in system "<pass1>"
        cy.get('#username').type('alice');
        cy.get('#password').type('pass123');
        cy.get('#loginBtn').click();
        // Navigates to borrow menu
        cy.get('#borrowMenuBtn').click();
        // Borrows book with id=1
        cy.get('input[type="radio"]').check('1');
        cy.get('#checkoutBtn').click();
// A borrowed book becomes unavailable to other users
        // Book with id=1 status is "Checked Out"
        cy.get('#book_1').should('be.visible').and('contain', 'Checked Out');
        // Navigates to main menu
        cy.get('#mainMenuBtn').click();
        // User ends session in system
        cy.get('#logoutBtn').click();
        // "<user2>" creates session in system "<pass2>"
        cy.get('#username').type('bob');
        cy.get('#password').type('pass456');
        cy.get('#loginBtn').click();
        // Navigates to borrow menu
        cy.get('#borrowMenuBtn').click();
        // Trys to borrow book with id=1
        cy.get('input[type="radio"]').check('1');
        cy.get('#checkoutBtn').click();
// Only one user can have a book at a time
        // gets notification
        cy.get('#notify').should('be.visible').and('contain', 'Book not available. Consider placing a hold.');
        // Navigates to main menu
        cy.get('#mainMenuBtn').click();
        // User ends session in system
        cy.get('#logoutBtn').click();
        // "<user1>" creates session in system "<pass1>"
        cy.get('#username').type('alice');
        cy.get('#password').type('pass123');
        cy.get('#loginBtn').click();
        // Navigates to return menu
        cy.get('#returnMenuBtn').click();
        // Returns book with id=1
        cy.get('input[type="radio"]').check('1');
        cy.get('#returnBtn').click();                  //kicked out as user only had 1 book borrowed
        // Navigates to borrow menu
        cy.get('#borrowMenuBtn').click();
// A returned book becomes available again
        // Book with id=1 status is "Available"
        cy.get('#book_1').should('be.visible').and('contain', 'Available');
    });

    // 2. multiple_holds_queue_processing 
    it('Tests the hold queue system with three users competing for the same book', () => {
        // "<user1>" creates session in system "<pass1>"
        cy.get('#username').type('alice');
        cy.get('#password').type('pass123');
        cy.get('#loginBtn').click();
        // Navigates to borrow menu
        cy.get('#borrowMenuBtn').click();
        // Borrows book with id=1
        cy.get('input[type="radio"]').check('1');
        cy.get('#checkoutBtn').click();
        // Navigates to main menu
        cy.get('#mainMenuBtn').click();
        // User ends session in system
        cy.get('#logoutBtn').click();
        // "<user2>" creates session in system "<pass2>"
        cy.get('#username').type('bob');
        cy.get('#password').type('pass456');
        cy.get('#loginBtn').click();
        // Navigates to borrow menu
        cy.get('#borrowMenuBtn').click();
        // Trys to borrow book with id=1
        cy.get('input[type="radio"]').check('1');
        cy.get('#checkoutBtn').click();
        // Places hold
        cy.get('input[type="radio"]').check('1');
        cy.get('#holdBtn').click();
// Users can place holds on unavailable books
        // gets notification
        cy.get('#notify').should('be.visible').and('contain', 'Placed hold on The Great Gatsby');
        // Navigates to main menu
        cy.get('#mainMenuBtn').click();
        // User ends session in system
        cy.get('#logoutBtn').click();
        // "<user3>" creates session in system "<pass3>"
        cy.get('#username').type('charlie');
        cy.get('#password').type('pass789');
        cy.get('#loginBtn').click();
        // Navigates to borrow menu
        cy.get('#borrowMenuBtn').click();
        // Trys to borrow book with id=1
        cy.get('input[type="radio"]').check('1');
        cy.get('#checkoutBtn').click();
        // gets notification
        cy.get('#notify').should('be.visible').and('contain', 'Book not available. Consider placing a hold.');
        // Places hold
        cy.get('input[type="radio"]').check('1');
        cy.get('#holdBtn').click();
        // Navigates to main menu
        cy.get('#mainMenuBtn').click();
        // User ends session in system
        cy.get('#logoutBtn').click();
        // "<user1>" creates session in system "<pass1>"
        cy.get('#username').type('alice');
        cy.get('#password').type('pass123');
        cy.get('#loginBtn').click();
        // Navigates to return menu
        cy.get('#returnMenuBtn').click();
        // Returns book with id=1
        cy.get('input[type="radio"]').check('1');
        cy.get('#returnBtn').click();                  //kicked out as user only had 1 book borrowed
        // Navigates to borrow menu
        cy.get('#borrowMenuBtn').click();
        // Book with id=1 status is "On Hold"
        cy.get('#book_1').should('be.visible').and('contain', 'On Hold');
        // Navigates to return menu
        cy.get('#mainMenuBtn').click();
        // User ends session in system
        cy.get('#logoutBtn').click();
        // "<user3>" creates session in system "<pass3>"
        cy.get('#username').type('charlie');
        cy.get('#password').type('pass789');
        cy.get('#loginBtn').click();
        // Navigates to borrow menu
        cy.get('#borrowMenuBtn').click();
        // Trys to borrow book with id=1
        cy.get('input[type="radio"]').check('1');
        cy.get('#checkoutBtn').click();
// Hold queue follows FIFO ordering
// Only the notified user can borrow the reserved book
        // gets notification
        cy.get('#notify').should('be.visible').and('contain', 'Book is on hold. You are in the queue, but not first.');
        // Navigates to main menu
        cy.get('#mainMenuBtn').click();
        // User ends session in system
        cy.get('#logoutBtn').click();
        // "<user2>" creates session in system "<pass2>"
        cy.get('#username').type('bob');
        cy.get('#password').type('pass456');
        cy.get('#loginBtn').click();
// Notifications are sent to the correct user when book becomes available
        // gets notification
        cy.get('#notify').should('be.visible').and('contain', 'Notification: The following books you placed on hold are now available for you: The Great Gatsby');
        // Navigates to borrow menu
        cy.get('#borrowMenuBtn').click();
        // Book with id=1 status is "On Hold"
        cy.get('#book_1').should('be.visible').and('contain', 'On Hold');
        // Trys to borrow book with id=1
        cy.get('input[type="radio"]').check('1');
        cy.get('#checkoutBtn').click();
// Only the notified user can borrow the reserved book
        // Book with id=1 status is "Checked Out"
        cy.get('#book_1').should('be.visible').and('contain', 'Checked Out');
        // Navigates to main menu
        cy.get('#mainMenuBtn').click();
        // Navigates to return menu
        cy.get('#returnMenuBtn').click();
        // Returns book with id=1
        cy.get('input[type="radio"]').check('1');
        cy.get('#returnBtn').click();                  //kicked out as user only had 1 book borrowed
        // User ends session in system
        cy.get('#logoutBtn').click();
        // "<user3>" creates session in system "<pass3>"
        cy.get('#username').type('charlie');
        cy.get('#password').type('pass789');
        cy.get('#loginBtn').click();
        // Navigates to borrow menu
        cy.get('#borrowMenuBtn').click();
// Queue advances properly when reserved books are borrowed or returned
        // Book with id=1 status is "On Hold"
        cy.get('#book_1').should('be.visible').and('contain', 'On Hold');
        // Trys to borrow book with id=1
        cy.get('input[type="radio"]').check('1');
        cy.get('#checkoutBtn').click();
    });

    // 3. borrowing_limit_and_hold_interactions
    it('Tests the interaction between borrowing limits and holds', () => {
        // "<user1>" creates session in system "<pass1>"
        cy.get('#username').type('alice');
        cy.get('#password').type('pass123');
        cy.get('#loginBtn').click();
        // Navigates to borrow menu
        cy.get('#borrowMenuBtn').click();
        // Borrows book with id=1
        cy.get('input[type="radio"]').check('1');
        cy.get('#checkoutBtn').click();
        // Book with id=1 status is "Checked Out"
        cy.get('#book_1').should('be.visible').and('contain', 'Checked Out');
        // Navigates to main menu
        cy.get('#mainMenuBtn').click();
        // User ends session in system
        cy.get('#logoutBtn').click();

        // "<user2>" creates session in system "<pass2>"
        cy.get('#username').type('bob');
        cy.get('#password').type('pass456');
        cy.get('#loginBtn').click();
        // Navigates to borrow menu
        cy.get('#borrowMenuBtn').click();
        // Borrows book with id=2
        cy.get('input[type="radio"]').check('2');
        cy.get('#checkoutBtn').click();
        // Borrows book with id=3
        cy.get('input[type="radio"]').check('3');
        cy.get('#checkoutBtn').click();
        // Borrows book with id=4
        cy.get('input[type="radio"]').check('4');
        cy.get('#checkoutBtn').click();
        // Trys to borrow book with id=1
        cy.get('input[type="radio"]').check('5');
        cy.get('#checkoutBtn').click();
// Users cannot exceed the 3-book borrowing limit
        // gets notification
        cy.get('#notify').should('be.visible').and('contain', 'Book limit reached');

        // Places hold
        cy.get('input[type="radio"]').check('1');
        cy.get('#holdBtn').click();
// Users can place holds even when at the borrowing limit (i.e., when they already have 3 books borrowed)
        // gets notification
        cy.get('#notify').should('be.visible').and('contain', 'Placed hold on The Great Gatsby');
        // Navigates to main menu
        cy.get('#mainMenuBtn').click();
        // User ends session in system
        cy.get('#logoutBtn').click();
        // "<user1>" creates session in system "<pass1>"
        cy.get('#username').type('alice');
        cy.get('#password').type('pass123');
        cy.get('#loginBtn').click();
        // Navigates to return menu
        cy.get('#returnMenuBtn').click();
        // Returns book with id=1
        cy.get('input[type="radio"]').check('1');
        cy.get('#returnBtn').click();                  //kicked out as user only had 1 book borrowed
        // Navigates to borrow menu
        cy.get('#borrowMenuBtn').click();
        // Book with id=1 status is "On Hold"
        cy.get('#book_1').should('be.visible').and('contain', 'On Hold');
        // Navigates to main menu
        cy.get('#mainMenuBtn').click();
        // User ends session in system
        cy.get('#logoutBtn').click();

        // "<user2>" creates session in system "<pass2>"
        cy.get('#username').type('bob');
        cy.get('#password').type('pass456');
        cy.get('#loginBtn').click();
// If that user is next in the hold queue for a book, they receive a notification that the book is now available for them to borrow
        // gets notification
        cy.get('#notify').should('be.visible').and('contain','Notification: The following books you placed on hold are now available for you: The Great Gatsby');
        // Navigates to return menu
        cy.get('#returnMenuBtn').click();
        // Returns book with id=2
        cy.get('input[type="radio"]').check('2');
        cy.get('#returnBtn').click();
        // Navigates to main menu                 *Not kicked out as user has more then 1 book borrowed
        cy.get('#mainMenuBtn').click();
        // Navigates to borrow menu
        cy.get('#borrowMenuBtn').click();
        // Book with id=1 status is "On Hold"
        cy.get('#book_1').should('be.visible').and('contain', 'On Hold');
        // Trys to borrow book with id=1
        cy.get('input[type="radio"]').check('1');
        cy.get('#checkoutBtn').click();
// When a user at the borrowing limit returns a book, they drop below the limit
        // Book with id=1 status is "Checked Out"
        cy.get('#book_1').should('be.visible').and('contain', 'Checked Out');
    });  
});