package org.dev.microservices.hackerrank;

import java.io.BufferedReader;
import java.io.IOException;
import java.io.InputStreamReader;
import java.net.URL;
import java.net.URLConnection;
import java.util.HashMap;

import org.springframework.http.HttpEntity;
import org.springframework.http.HttpHeaders;
import org.springframework.http.HttpMethod;
import org.springframework.http.HttpStatus;
import org.springframework.http.MediaType;
import org.springframework.http.ResponseEntity;
import org.springframework.web.client.RestTemplate;

import com.google.gson.Gson;
import com.google.gson.JsonArray;
import com.google.gson.JsonElement;
import com.google.gson.JsonObject;

public class CoutingMovies {

	public static void main(String[] args) throws IOException {
		int movies = getNumberOfMovies4("maze");
		System.out.println("Number of movies: " + movies);
	}

	public static int getNumberOfMovies1(String substr) {
		int numberOfMovies = 0;

		String uri = "https://jsonmock.hackerrank.com/api/moviesdata/search/?Title=" + substr;
		HttpHeaders headers = new HttpHeaders();
		headers.set(HttpHeaders.ACCEPT, MediaType.APPLICATION_JSON_VALUE);
		HttpEntity<Object> entity = new HttpEntity<>(headers);

		HashMap<Object, Object> params = new HashMap<>();
		params.put("Title", substr);

		RestTemplate restTemplate = new RestTemplate();
		ResponseEntity<String> response = restTemplate.exchange(uri, HttpMethod.GET, entity, String.class);

		if (response != null && response.getStatusCode().value() == HttpStatus.OK.value()) {
			JsonObject jsResp = new Gson().fromJson(response.getBody(), JsonObject.class);
			numberOfMovies = jsResp.get("total").getAsInt();
		}
		return numberOfMovies;
	}

	public static int getNumberOfMovies2(String substr) {
		int numberOfMovies = 0;
		int pageNumber = 1;
		int numberOfPages = 0;

		while (numberOfPages != pageNumber) {
			String uri = "https://jsonmock.hackerrank.com/api/moviesdata/search/?Title=" + substr + "&page="
					+ pageNumber;
			HttpHeaders headers = new HttpHeaders();
			headers.set(HttpHeaders.ACCEPT, MediaType.APPLICATION_JSON_VALUE);
			HttpEntity<Object> entity = new HttpEntity<>(headers);

			RestTemplate restTemplate = new RestTemplate();
			ResponseEntity<String> response = restTemplate.exchange(uri, HttpMethod.GET, entity, String.class);
			System.out.println(response.getBody());

			if (response != null && response.getStatusCode().value() == HttpStatus.OK.value()) {
				JsonObject jsResp = new Gson().fromJson(response.getBody(), JsonObject.class);
				if (pageNumber == 1) {
					numberOfPages = jsResp.get("total_pages").getAsInt();
					numberOfPages += 1;
				}
				JsonArray jsonArray = jsResp.getAsJsonArray("data");
				for (JsonElement jsonElement : jsonArray) {
					numberOfMovies++;
				}
			}
			pageNumber++;
		}
		return numberOfMovies;
	}

	public static int getNumberOfMovies3(String substr) throws IOException {

		int numberOfPages = 1;
		int numberOfMovies = 0;
		String tmpLine = null;

		for (int page = 1; page <= numberOfPages; page++) {
			URL url = new URL(
					"https://jsonmock.hackerrank.com/api/moviesdata/search/?Title=" + substr + "&page=" + page);
			URLConnection oc = url.openConnection();
			BufferedReader bufferedReader = new BufferedReader(new InputStreamReader(oc.getInputStream()));

			while ((tmpLine = bufferedReader.readLine()) != null) {
				JsonObject jsonResponse = new Gson().fromJson(tmpLine, JsonObject.class);
				numberOfPages = jsonResponse.get("total_pages").getAsInt();
				JsonArray asJsonArray = jsonResponse.getAsJsonArray("data");
				for (JsonElement ele : asJsonArray) {
					numberOfMovies++;
				}
			}
			bufferedReader.close();
		}
		return numberOfMovies;
	}

	public static int getNumberOfMovies4(String substr) throws IOException {
		int numberOfMovies = 0;
		int pageNumber = 1;
		int numberOfPages = 0;
		String tmpLine = null;

		while (numberOfPages != pageNumber) {
			String uri = "https://jsonmock.hackerrank.com/api/moviesdata/search/?Title=" + substr + "&page="
					+ pageNumber;
			URL url = new URL(uri);
			URLConnection oc = url.openConnection();
			BufferedReader bufferedReader = new BufferedReader(new InputStreamReader(oc.getInputStream()));

			while ((tmpLine = bufferedReader.readLine()) != null) {
				JsonObject jsonResponse = new Gson().fromJson(tmpLine, JsonObject.class);
				if (pageNumber == 1) {
					numberOfPages = jsonResponse.get("total_pages").getAsInt();
					numberOfPages += 1;
				}
				JsonArray asJsonArray = jsonResponse.getAsJsonArray("data");
				for (JsonElement ele : asJsonArray) {
					numberOfMovies++;
				}
			}
			bufferedReader.close();
			pageNumber++;
		}
		return numberOfMovies;
	}
}
