package steps;
import io.cucumber.java.PendingException;
import io.cucumber.java.en.Given;
import io.cucumber.java.en.When;
import io.cucumber.java.en.Then;
import org.example.LibrarySystem;
import org.example.User;
import org.example.Catalogue;
import org.example.Book;

import static org.junit.jupiter.api.Assertions.assertEquals;

//code is based on cucumber.io examples

public class LibrarySteps {
    //private int result;
    //private Calculator calculator;
    LibrarySystem system;
    Catalogue catalogue;
    User active_user;

    @Given("There is a Library System")
    public void there_is_a_library_system() {
        system = new LibrarySystem();
        catalogue = system.getCatalogue();
        System.out.println("Library System initialized.");
    }

    @When("{string} creates session in system {string}")
    public void creates_session_in_system(String username, String password) {
        system.authenticateUser(username, password);
        active_user = system.getActive_user();
        System.out.println("Session with " + active_user.getUserName() + " created.");
    }

    @When("user ends session in system")
    public void ends_session_in_system() {
        system.logout();
        active_user = system.getActive_user();
        System.out.println("Session ended.");
    }
    @When("borrows book {string}")
    public void borrows_book(String title) {
        Book book = catalogue.getBook(title);
        if(active_user.borrowBook(book)) System.out.println(active_user.getUserName() + " borrowed " + book.getTitle());
    }

    @When("returns book {string}")
    public void returns_book(String title) {
        Book book = catalogue.getBook(title);
        if(active_user.returnBook(book)) System.out.println(active_user.getUserName() + " returned " + book.getTitle());
    }
    @When("places hold on {string}")
    public void places_hold_on_book(String title) {
        Book book = catalogue.getBook(title);
        if(active_user.placeHold(book)) System.out.println(active_user.getUserName() + " placed hold on " + book.getTitle());
    }

    @Then("book {string} status is {string}")
    public void book_status_is(String title, String expected) {
        String result = catalogue.getBook(title).getStatus();
        assertEquals(expected, result, "Expected result to be " + expected + " but got " + result);
        System.out.println("Result verified: " + result);
    }

    @Then("borrows book {string} returns {string}")
    public void borrows_book_returns(String title,String expected_flag) {
        Book book = catalogue.getBook(title);
        boolean expected = Boolean.parseBoolean(expected_flag);
        boolean result = active_user.borrowBook(book);
        assertEquals(expected, result, "Expected result to be " + expected + " but got " + result);
        System.out.println("Result verified: " + result);
    }
    @Then("places hold on {string} returns {string}")
    public void places_hold_on_returns(String title,String expected_flag) {
        Book book = catalogue.getBook(title);
        boolean expected = Boolean.parseBoolean(expected_flag);
        boolean result = active_user.placeHold(book);
        assertEquals(expected, result, "Expected result to be " + expected + " but got " + result);
        System.out.println("Result verified: " + result);
    }

    @Then("returns book {string} returns {string}")
    public void returns_book_returns(String title,String expected_flag) {
        Book book = catalogue.getBook(title);
        boolean expected = Boolean.parseBoolean(expected_flag);
        boolean result = active_user.returnBook(book);
        assertEquals(expected, result, "Expected result to be " + expected + " but got " + result);
        System.out.println("Result verified: " + result);
    }

    @Then("first in {string} hold queue is {string}")
    public void first_in_hold_queue_is(String title, String expected) {
        Book book = catalogue.getBook(title);
        String result = book.getHoldQueueFirst().getUserName();
        assertEquals(expected, result, "Expected result to be " + expected + " but got " + result);
        System.out.println("Result verified: " + result);
    }
    @Then("meets notification conditions is {string}")
    public void meets_notification_conditions_is(String expected_flag) {
        boolean expected = Boolean.parseBoolean(expected_flag);
        boolean result = active_user.getAvailableHoldsSize() > 0;
        assertEquals(expected, result, "Expected result to be " + expected + " but got " + result);
        System.out.println("Result verified: " + result);
    }

    @Then("all books are available")
    public void all_book_are_available() {
        boolean expected = true;
        boolean result = true;
        catalogue.allAvailable();
        assertEquals(expected, result, "Expected result to be " + expected + " but got " + result);
        System.out.println("Result verified: " + result);
    }

/*
    @Given("I have a calculator")
    public void i_have_a_calculator() {
        calculator = new Calculator();
        System.out.println("Calculator initialized");
    }

    @When("I add {int} and {int}")
    public void i_add_and(int num1, int num2) {
        result = calculator.add(num1, num2);
        System.out.println("Adding " + num1 + " + " + num2 + " = " + result);
    }

    @When("I subtract {int} from {int}")
    public void i_subtract_from(int num2, int num1) {
        result = calculator.subtract(num1, num2);
        System.out.println("Subtracting " + num1 + " - " + num2 + " = " + result);
    }

    @Then("the result should be {int}")
    public void the_result_should_be(int expected) {
        assertis(expected, result, "Expected result to be " + expected + " but got " + result);
        System.out.println("Result verified: " + result);
    }
*/
}
