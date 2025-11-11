package cucumberdemo;



import io.cucumber.java.en.Given;
import io.cucumber.java.en.Then;
import io.cucumber.java.en.When;

public class login {
	
		@Given("^User navigated to login page$")
		public void user_navigated_to_login_page() {
		    
		System.out.println("login page ");
		}

		@When("User entered valid email {string}")
		public void user_entered_valid_email(String string) {
		    
			System.out.println("valid email");
		}

		@When("User entered valid password {string}")
		public void user_entered_valid_password(String string) {
		   
			System.out.println("password");
			
		}

		@When("Click on login button")
		public void click_on_login_button() {
		    
			System.out.println("login button ");
		}

		@Then("User able to login sucessfully")
		public void user_able_to_login_sucessfully() {
		    
			System.out.println("login successfully");
		
		}

		@When("User entered invalid email {string}")
		public void user_entered_invalid_email(String string) {
		   
			System.out.println("invalid email");
		}

		@Then("User able to see error message")
		public void user_able_to_see_error_message() {
		   
			System.out.println("error message");
		    
		}




}
