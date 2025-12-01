package steps;

import io.cucumber.java.en.Given;
import io.cucumber.java.en.Then;
import io.cucumber.java.en.When;
import io.restassured.RestAssured;
import io.restassured.response.Response;
import io.restassured.specification.RequestSpecification;

public class tc_get {
	
	private static final String BASE_URL = "https://api.restful-api.dev/objects";
	Response response;
	RequestSpecification request;
	String output;
	
	@Given("the user in the URL https:\\/\\/api.restful-api.dev\\/objects")
	public void the_user_in_the_URL_https_api_restful_api_dev_objects() 
	{
		System.out.println("User is in the URL page");
		RestAssured.baseURI = BASE_URL;
	}

	@When("he sends the get request")
	public void he_sends_the_get_request() 
	{
		System.out.println("He sends the request");
		request = RestAssured.given();
	    response = request.get(BASE_URL);
	}

	@Then("he gets the response {int}")
	public void he_gets_the_response_of(Integer int1) 
	{
		System.out.println("He gets the response of 200");
		output = response.asString();
		System.out.println(output);
		int statuscode = response.getStatusCode();
		System.out.println(statuscode);
	}

}
