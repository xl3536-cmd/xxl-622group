package com.videogamedb.cli.services;

import com.fasterxml.jackson.core.type.TypeReference;
import com.videogamedb.cli.models.AccessTime;
import com.videogamedb.cli.util.ConfigLoader;

import java.time.LocalDateTime;
import java.util.List;

public class AccessTimeService extends ApiClient {
    private static final String BASE_URL = ConfigLoader.getApiBaseUrl() + "/api/access-times";

    public List<AccessTime> getAllAccessTimes() throws Exception {
        return executeGetRequest(BASE_URL, new TypeReference<List<AccessTime>>() {
        });
    }

    public AccessTime getAccessTimeById(String id) throws Exception {
        return executeGetRequest(BASE_URL + "/" + id, new TypeReference<AccessTime>() {
        });
    }

    public List<AccessTime> getAccessTimesByUserId(String userId) throws Exception {
        return executeGetRequest(BASE_URL + "/user/" + userId, new TypeReference<List<AccessTime>>() {
        });
    }

    public List<AccessTime> getAccessTimesAfter(LocalDateTime time) throws Exception {
        return executeGetRequest(BASE_URL + "/after?time=" + time.toString(), new TypeReference<List<AccessTime>>() {
        });
    }

    public List<AccessTime> getAccessTimesBetween(LocalDateTime start, LocalDateTime end) throws Exception {
        return executeGetRequest(BASE_URL + "/range?start=" + start.toString() + "&end=" + end.toString(),
                new TypeReference<List<AccessTime>>() {
                });
    }

    public List<AccessTime> getUserAccessInDateRange(String userId, LocalDateTime start, LocalDateTime end)
            throws Exception {
        return executeGetRequest(
                BASE_URL + "/user/" + userId + "/range?start=" + start.toString() + "&end=" + end.toString(),
                new TypeReference<List<AccessTime>>() {
                });
    }

    public AccessTime createAccessTime(AccessTime accessTime) throws Exception {
        return executePostRequest(BASE_URL, accessTime, new TypeReference<AccessTime>() {
        });
    }

    public AccessTime updateAccessTime(String id, AccessTime accessTime) throws Exception {
        return executePutRequest(BASE_URL + "/" + id, accessTime, new TypeReference<AccessTime>() {
        });
    }

    public void deleteAccessTime(String id) throws Exception {
        executeDeleteRequest(BASE_URL + "/" + id);
    }
}