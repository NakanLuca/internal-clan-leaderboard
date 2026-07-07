package com.internalClanLead.api;

import com.google.gson.Gson;
import okhttp3.*;
import javax.inject.Inject;
import java.io.IOException;

public class HighScoreClient {

    private final OkHttpClient client;
    private final Gson gson;

    @Inject
    public HighScoreClient(OkHttpClient client, Gson gson) {

        this.client = client;
        this.gson = gson;
    }

    public void getPlayerInfo (String strRSN, Callback callback) {

        String url = "https://secure.runescape.com/m=hiscore_oldschool/index_lite.ws?player=" + strRSN;
        Request request = new Request.Builder().url(url).build();
        client.newCall(request).enqueue(callback);
    }
}
