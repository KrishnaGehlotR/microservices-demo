package org.dev.microservices.hackerrank;

import java.io.BufferedReader;
import java.io.IOException;
import java.io.InputStreamReader;
import java.net.URL;
import java.net.URLConnection;

import com.google.gson.Gson;
import com.google.gson.JsonArray;
import com.google.gson.JsonElement;
import com.google.gson.JsonObject;

public class CountingOfVotes {

	public static void main(String[] args) throws IOException {
		int numberOfVotes = getNumberOfVotes("Houston", 350);
		System.out.println(numberOfVotes);
	}

	public static int getNumberOfVotes(String city, int cost) throws IOException {
		System.out.println(city);
		System.out.println(cost);
		
		int numberOfVotes = 0;
		String tmpLine = null;

		URL url = new URL("https://jsonmock.hackerrank.com/api/food_outlets?city=" + city + "&estimated_cost=" + cost);
		URLConnection oc = url.openConnection();
		BufferedReader bufferedReader = new BufferedReader(new InputStreamReader(oc.getInputStream()));

		if ((tmpLine = bufferedReader.readLine()) != null) {
			JsonObject jsonResponse = new Gson().fromJson(tmpLine, JsonObject.class);
			JsonArray asJsonArray = jsonResponse.getAsJsonArray("data");
			if (asJsonArray.size() > 0) {
				for (JsonElement ele : asJsonArray) {
					JsonObject asJsonObject = ele.getAsJsonObject();
					JsonObject asJsonObject2 = asJsonObject.getAsJsonObject("user_rating");
					numberOfVotes = numberOfVotes + asJsonObject2.get("votes").getAsInt();
				}
			} else {
				numberOfVotes = -1;
			}

		}
		bufferedReader.close();
		return numberOfVotes;
	}
}
