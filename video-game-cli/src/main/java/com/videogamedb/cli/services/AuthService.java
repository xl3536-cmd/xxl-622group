package com.videogamedb.cli.services;

import com.fasterxml.jackson.databind.ObjectMapper;
import com.videogamedb.cli.models.LoginRequest;
import com.videogamedb.cli.models.JwtResponse;
import com.videogamedb.cli.models.SignUpRequest;
import com.videogamedb.cli.util.ConfigLoader;
import org.apache.http.HttpResponse;
import org.apache.http.client.methods.HttpPost;
import org.apache.http.entity.StringEntity;
import org.apache.http.impl.client.CloseableHttpClient;
import org.apache.http.impl.client.HttpClients;
import org.apache.http.util.EntityUtils;

import java.util.HashMap;
import java.util.Map;

public class AuthService {
    private static final String AUTH_BASE_URL = ConfigLoader.getApiBaseUrl() + "/api/auth";
    private final ObjectMapper objectMapper = new ObjectMapper();

    public JwtResponse login(String username, String password) throws Exception {
        try (CloseableHttpClient client = HttpClients.createDefault()) {
            HttpPost post = new HttpPost(AUTH_BASE_URL + "/login");

            LoginRequest loginRequest = new LoginRequest(username, password);
            String json = objectMapper.writeValueAsString(loginRequest);

            post.setEntity(new StringEntity(json));
            post.setHeader("Content-Type", "application/json");

            HttpResponse response = client.execute(post);
            String responseBody = EntityUtils.toString(response.getEntity());

            if (response.getStatusLine().getStatusCode() == 200) {
                JwtResponse jwtResponse = objectMapper.readValue(responseBody, JwtResponse.class);
                ConfigLoader.setJwtToken(jwtResponse.getToken());
                return jwtResponse;
            } else {
                throw new RuntimeException("Login failed: " + responseBody);
            }
        }
    }

    public Map<String, Object> register(SignUpRequest signUpRequest) throws Exception {
        try (CloseableHttpClient client = HttpClients.createDefault()) {
            HttpPost post = new HttpPost(AUTH_BASE_URL + "/register");

            String json = objectMapper.writeValueAsString(signUpRequest);
            post.setEntity(new StringEntity(json));
            post.setHeader("Content-Type", "application/json");

            HttpResponse response = client.execute(post);
            String responseBody = EntityUtils.toString(response.getEntity());

            if (response.getStatusLine().getStatusCode() == 200) {
                return objectMapper.readValue(responseBody, HashMap.class);
            } else {
                throw new RuntimeException("Registration failed: " + responseBody);
            }
        }
    }
}