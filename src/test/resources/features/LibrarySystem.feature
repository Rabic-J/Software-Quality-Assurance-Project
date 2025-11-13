Feature: Library System

#  Scenario: A1_scenario
#    Given There is a Library System
#    When "alice" creates session in system "pass123"
#    And borrows book "Animal Farm"
#    Then book "Animal Farm" status is "Checked Out"
#    When user ends session in system
#    And "bob" creates session in system "pass456"
#    Then borrows book "Animal Farm" returns "false"
#    When user ends session in system
#    And "alice" creates session in system "pass123"
#    And returns book "Animal Farm"
#    Then book "Animal Farm" status is "Available"

  Scenario Outline: A1_scenario Outline
    Given There is a Library System
    When "<user1>" creates session in system "<pass1>"
    And borrows book "<bookTitle>"
    Then book "<bookTitle>" status is "Checked Out"
    When user ends session in system
    And "<user2>" creates session in system "<pass2>"
    And borrows book "<bookTitle>" returns "false"
    When user ends session in system
    And "<user1>" creates session in system "<pass1>"
    And returns book "<bookTitle>"
    Then book "<bookTitle>" status is "Available"

    Examples:
      | user1  | pass1   | user2 | pass2   | bookTitle    |
      | alice  | pass123 | bob   | pass456 | Animal Farm  |

#  1. A1_scenario (10 %)
#  Scenario 1 corresponds roughly to A1’s A-TEST-01 but must be rewritten as a human-readable feature.
#  Test the basic borrow-return cycle with two users and one book, demonstrating that:
#     A borrowed book becomes unavailable to other users
#     A returned book becomes available again
#     Only one user can have a book at a time

#  Assert: Availability changes and borrow attempts behave correctly.


###################################################################################################
#  Scenario: multiple_holds_queue_processing
#    Given There is a Library System
#    When "alice" creates session in system "pass123"
#    And borrows book "Animal Farm"
#    Then book "Animal Farm" status is "Checked Out"
#    When user ends session in system
#    And "bob" creates session in system "pass456"
#    And places hold on "Animal Farm"
#    Then first in "Animal Farm" hold queue is "bob"
#    When user ends session in system
#    And "charlie" creates session in system "pass789"
#    And places hold on "Animal Farm"
#    Then first in "Animal Farm" hold queue is "bob"
#    When user ends session in system
#    And "alice" creates session in system "pass123"
#    And returns book "Animal Farm"
#    And user ends session in system
#    And "bob" creates session in system "pass456"
#    Then meets notification conditions is "true"
#    When user ends session in system
#    And "charlie" creates session in system "pass789"
#    Then borrows book "Animal Farm" returns "false"
#    When user ends session in system
#    And "bob" creates session in system "pass456"
#    Then borrows book "Animal Farm" returns "true"
#    And first in "Animal Farm" hold queue is "charlie"


  Scenario Outline: multiple_holds_queue_processing Outline
    Given There is a Library System
    When "<user1>" creates session in system "<pass1>"
    And borrows book "<bookTitle>"
    Then book "<bookTitle>" status is "Checked Out"
    When user ends session in system
    And "<user2>" creates session in system "<pass2>"
    And places hold on "<bookTitle>"
    Then first in "<bookTitle>" hold queue is "<user2>"
    When user ends session in system
    And "<user3>" creates session in system "<pass3>"
    And places hold on "<bookTitle>"
    Then first in "<bookTitle>" hold queue is "<user2>"
    When user ends session in system
    And "<user1>" creates session in system "<pass1>"
    And returns book "<bookTitle>"
    When user ends session in system
    And "<user2>" creates session in system "<pass2>"
    Then meets notification conditions is "true"
    When user ends session in system
    And "<user3>" creates session in system "<pass3>"
    And borrows book "<bookTitle>" returns "false>"
    When user ends session in system
    And "<user2>" creates session in system "<pass2>"
    And borrows book "<bookTitle>" returns "true"
    And first in "<bookTitle>" hold queue is "<user3>"

    Examples:
      | user1  | pass1   | user2 | pass2   | user3   | pass3   | bookTitle    |
      | alice  | pass123 | bob   | pass456 | charlie | pass789 | Animal Farm  |



#  2. multiple_holds_queue_processing (40 %)
#  Test the hold queue system with three users competing for the same book, demonstrating that:
#     Users can place holds on unavailable books
#     Hold queue follows FIFO ordering
#     Notifications are sent to the correct user when book becomes available
#     Only the notified user can borrow the reserved book
#     Queue advances properly when reserved books are borrowed or returned

#  Assert: Hold-queue order and notifications are correct.


###################################################################################################
#  Scenario: borrowing_limit_and_hold_interactions
#    Given There is a Library System
#    Given There is a Library System
#    When "alice" creates session in system "pass123"
#    And borrows book "Crime and Punishment"
#    And user ends session in system
#    And "bob" creates session in system "pass456"
#    And borrows book "Don Quixote"
#    And borrows book "The Iliad"
#    And borrows book "Ulysses"
#    Then borrows book "The Divine Comedy" returns "false"
#    And places hold on "Crime and Punishment" returns "true"
#    When user ends session in system
#    And "alice" creates session in system "pass123"
#    And returns book "Crime and Punishment"
#    And user ends session in system
#    And "bob" creates session in system "pass456"
#    Then meets notification conditions is "true"
#    When returns book "Don Quixote"
#    Then borrows book "Crime and Punishment" returns "true"


  Scenario Outline: borrowing_limit_and_hold_interactions Outline
    Given There is a Library System
    When "<user1>" creates session in system "<pass1>"
    And borrows book "<book1>"
    When user ends session in system
    And "<user2>" creates session in system "<pass2>"
    And borrows book "<book2>"
    And borrows book "<book3>"
    And borrows book "<book4>"
    Then borrows book "<book5>" returns "false"
    And places hold on "<book1>" returns "true"
    When user ends session in system
    And "<user1>" creates session in system "<pass1>"
    And returns book "<book1>"
    When user ends session in system
    And "<user2>" creates session in system "<pass2>"
    Then meets notification conditions is "true"
    When returns book "<book2>"
    Then borrows book "<book1>" returns "true"

    Examples:
      | user1  | pass1   | user2 | pass2   | book1                | book2           | book3       | book4      | book5             |
      | alice  | pass123 | bob   | pass456 | Crime and Punishment | Don Quixote     | The Iliad   | Ulysses    | The Divine Comedy |


#  3. borrowing_limit_and_hold_interactions (40 %)
#  Test the interaction between borrowing limits and holds, demonstrating that:
#     Users cannot exceed the 3-book borrowing limit
#     Users can place holds even when at the borrowing limit (i.e., when they already have 3 books borrowed)
#     When a user at the borrowing limit returns a book, they drop below the limit
#     If that user is next in the hold queue for a book, they receive a notification that the book is now available for them to borrow

#  Assert: Users can't exceed 3 books, can place holds at the limit, gain borrowing capacity after
#  returns, and receive notifications when their held books are returned by others (regardless of
#  their current borrowing capacity).



###################################################################################################
#  Scenario: no_books_borrowed_scenario
#    Given There is a Library System
#    When "alice" creates session in system "pass123"
#    Then returns book "Don Quixote" returns "false"
#    When borrows book "Don Quixote"
#    And returns book "Don Quixote"
#    And user ends session in system
#    And "bob" creates session in system "pass456"
#    And borrows book "The Iliad"
#    And returns book "The Iliad"
#    And user ends session in system
#    And "charlie" creates session in system "pass789"
#    And borrows book "Ulysses"
#    And returns book "Ulysses"
#    Then all books are available

  Scenario Outline: no_books_borrowed_scenario
    Given There is a Library System
    When "<user1>" creates session in system "<pass1>"
    Then returns book "<book1>" returns "false"
    When borrows book "<book1>"
    And returns book "<book1>"
    And user ends session in system
    And "<user2>" creates session in system "<pass2>"
    And borrows book "<book2>"
    And returns book "<book2>"
    And user ends session in system
    And "<user3>" creates session in system "<pass3>"
    And borrows book "<book3>"
    And returns book "<book3>"
    Then all books are available

    Examples:
      | user1  | pass1   | user2 | pass2   | user3   | pass3   | book1       | book2     | book3   |
      | alice  | pass123 | bob   | pass456 | charlie | pass789 | Don Quixote | The Iliad | Ulysses |
#  4. no_books_borrowed_scenario (10 %)
#  When no books are borrowed, the system should display an informative message consistent with UC-03 Extension 1a (“no books currently borrowed”).
#
#  Test system behaviour when users have no borrowed books, demonstrating that:
#     System correctly handles return operations with an empty borrowed list
#     All books show as available when none are borrowed
#     Multiple users with no books borrowed are handled correctly

# Assert: System correctly reports when users have no borrowed books.
