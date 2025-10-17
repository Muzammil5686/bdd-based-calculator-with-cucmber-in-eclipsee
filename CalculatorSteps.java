package stepDefinitions;

import calculator.Calculator;
import io.cucumber.java.en.*;
import org.junit.Assert;

public class CalculatorSteps {

    Calculator calculator;
    int result;

    @Given("I have a calculator")
    public void i_have_a_calculator() {
        calculator = new Calculator();
    }

    @When("I add {int} and {int}")
    public void i_add_and(Integer a, Integer b) {
        calculator.add(a, b);
        result = calculator.getResult();
    }

    @When("I subtract {int} and {int}")
    public void i_subtract_and(Integer a, Integer b) {
        calculator.subtract(a, b);
        result = calculator.getResult();
    }

    @When("I multiply {int} and {int}")
    public void i_multiply_and(Integer a, Integer b) {
        calculator.multiply(a, b);
        result = calculator.getResult();
    }

    @When("I divide {int} by {int}")
    public void i_divide_by(Integer a, Integer b) {
        calculator.divide(a, b);
        result = calculator.getResult();
    }

    @Then("the result should be {int}")
    public void the_result_should_be(Integer expected) {
        Assert.assertEquals(expected.intValue(), result);
    }
}
