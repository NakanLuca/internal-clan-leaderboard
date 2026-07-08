package com.internalClanLead.api;

import com.google.gson.Gson;
import okhttp3.OkHttpClient;

import javax.inject.Inject;

public class WOMClient {

    private final OkHttpClient client;
    private final Gson gson;

    @Inject
    public WOMClient(OkHttpClient client, Gson gson) {

        this.client = client;
        this.gson = gson;
    }

    public void getClanMembers() {

    }
}
