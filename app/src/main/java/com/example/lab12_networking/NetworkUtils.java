package com.example.lab12_networking;

import org.json.JSONArray;
import org.json.JSONException;
import org.json.JSONObject;

import java.io.BufferedReader;
import java.io.IOException;
import java.io.InputStreamReader;
import java.net.HttpURLConnection;
import java.net.URL;

public class NetworkUtils {

    private static final String API_URL = "https://jsonplaceholder.typicode.com/posts";

    public static String fetchFirstPostTitle() throws IOException, JSONException {
        HttpURLConnection urlConnection = null;
        BufferedReader reader = null;
        String jsonResponse = null;

        try {
            URL url = new URL(API_URL);
            urlConnection = (HttpURLConnection) url.openConnection();
            urlConnection.setRequestMethod("GET");
            urlConnection.connect();

            int responseCode = urlConnection.getResponseCode();
            if (responseCode == HttpURLConnection.HTTP_OK) {
                StringBuilder builder = new StringBuilder();
                reader = new BufferedReader(new InputStreamReader(urlConnection.getInputStream()));
                String line;
                while ((line = reader.readLine()) != null) {
                    builder.append(line).append("\n");
                }
                jsonResponse = builder.toString();
            } else {
                throw new IOException("HTTP Error code: " + responseCode);
            }

        } finally {
            if (urlConnection != null) {
                urlConnection.disconnect();
            }
            if (reader != null) {
                try {
                    reader.close();
                } catch (IOException e) {
                    e.printStackTrace();
                }
            }
        }

        if (jsonResponse != null) {
            JSONArray postsArray = new JSONArray(jsonResponse);
            if (postsArray.length() > 0) {
                JSONObject firstPost = postsArray.getJSONObject(0);
                return firstPost.getString("title");
            }
        }

        return null;
    }
}
