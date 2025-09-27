package com.videogamedb.cli.services;

import org.apache.http.HttpResponse;
import org.apache.http.client.methods.HttpDelete;
import org.apache.http.client.methods.HttpGet;
import org.apache.http.client.methods.HttpPost;
import org.apache.http.client.methods.HttpPut;
import org.apache.http.client.methods.HttpRequestBase;
import org.apache.http.entity.StringEntity;
import org.apache.http.impl.client.CloseableHttpClient;
import org.apache.http.impl.client.HttpClients;
import org.apache.http.util.EntityUtils;

import com.fasterxml.jackson.core.type.TypeReference;
import com.fasterxml.jackson.databind.ObjectMapper;
import com.videogamedb.cli.util.ConfigLoader;

public abstract class ApiClient {
    protected final ObjectMapper objectMapper = new ObjectMapper();

    protected <T> T executeGetRequest(String url, TypeReference<T> typeReference) throws Exception {
        HttpGet request = new HttpGet(url);
        String response = executeRequest(request);
        return objectMapper.readValue(response, typeReference);
    }

    protected <T> T executePostRequest(String url, Object body, TypeReference<T> typeReference) throws Exception {
        HttpPost request = new HttpPost(url);
        String json = objectMapper.writeValueAsString(body);
        request.setEntity(new StringEntity(json));
        request.setHeader("Content-Type", "application/json");

        String response = executeRequest(request);
        return objectMapper.readValue(response, typeReference);
    }

    protected <T> T executePutRequest(String url, Object body, TypeReference<T> typeReference) throws Exception {
        HttpPut request = new HttpPut(url);
        String json = objectMapper.writeValueAsString(body);
        request.setEntity(new StringEntity(json));
        request.setHeader("Content-Type", "application/json");

        String response = executeRequest(request);
        return objectMapper.readValue(response, typeReference);
    }

    protected void executeDeleteRequest(String url) throws Exception {
        HttpDelete request = new HttpDelete(url);
        executeRequest(request);
    }

    protected String executeRequest(HttpRequestBase request) throws Exception {
        String token = ConfigLoader.getJwtToken();
        if (token != null && !token.isEmpty()) {
            request.setHeader("Authorization", "Bearer " + token);
        }

        try (CloseableHttpClient client = HttpClients.createDefault()) {
            HttpResponse response = client.execute(request);
            String responseBody = EntityUtils.toString(response.getEntity());

            if (response.getStatusLine().getStatusCode() >= 400) {
                throw new RuntimeException("API request failed: " + responseBody);
            }

            return responseBody;
        }
    }
}