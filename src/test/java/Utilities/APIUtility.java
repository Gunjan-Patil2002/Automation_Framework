package Utilities;

import io.restassured.RestAssured;
import io.restassured.response.Response;
import io.restassured.specification.RequestSpecification;

public class APIUtility {

	private RequestSpecification request;

	public APIUtility(String baseURI) {
		RestAssured.baseURI = baseURI;
		request = RestAssured.given();
	}

	public Response get(String endpoint) {
		return request.get(endpoint);
	}

	public Response post(String endpoint, String body) {
		return request.header("Content-Type", "application/json")
				.body(body)
				.post(endpoint);
	}

	public Response put(String endpoint, String body) {
		return request.header("Content-Type", "application/json")
				.body(body)
				.put(endpoint);
	}

	public Response delete(String endpoint) {
		return request.delete(endpoint);
	}

	public void setHeader(String key, String value) {
		request.header(key, value);
	}

	public void setAuthToken(String token) {
		request.header("Authorization", "Bearer " + token);
	}
}
