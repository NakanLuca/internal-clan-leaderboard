package com.internalClanLead.api;

import com.google.gson.Gson;
import com.internalClanLead.model.HS.HSActivity;
import com.internalClanLead.model.HS.HSPlayer;
import lombok.extern.slf4j.Slf4j;
import okhttp3.*;
import javax.inject.Inject;
import javax.inject.Singleton;
import java.io.IOException;
import java.util.function.Consumer;

@Slf4j
@Singleton
public class HSClient {

    /*
    TODO: Fetch the clan member's highscore entry from the official OSRS API
            Based on the member list of WOMClan, with the WOMPlayer displayname.
    */
    // TODO: Manage the response of the official OSRS API and store it in appropriate model (ClanMember). -- DONE
    // TODO: Test the user's boss kc list to match his.
    private final String strBaseURL = "https://secure.runescape.com/m=hiscore_oldschool/index_lite.json";
    // URL to get player osrs highscore info
    // https://secure.runescape.com/m=hiscore_oldschool/index_lite.json?player=[RSN]
    private final OkHttpClient httpClient;
    private final Gson gson;

    @Inject
    public HSClient(OkHttpClient httpClient, Gson gson) {

        this.httpClient = httpClient;
        this.gson = gson;
    }

    // Method to fetch player highscore details based on RSN via the OSRS Hiscore API
    public void getPlayerHsByName (String strRSN, Consumer<HSPlayer> onSuccess, Consumer<Exception> onFailure) {

        HttpUrl baseUrl = HttpUrl.parse(strBaseURL);
        HttpUrl.Builder HsUrlBuilder;
        if(baseUrl != null){
            HsUrlBuilder = baseUrl.newBuilder();
            HttpUrl HsUrl = HsUrlBuilder
                    .addQueryParameter("player", strRSN)
                    .build();
            Request request = new Request.Builder().url(HsUrl).build();
            Call apiCall = httpClient.newCall(request);
            apiCall.enqueue(new Callback() {
                @Override
                public void onResponse(Call call, Response response) {

                    if(!response.isSuccessful()){
                        onFailure.accept(new IOException("Failed HTTP response " + response.code()));
                        return;
                    }
                    try(response){
                        HSPlayer currentPlayer = handleHsPlayerResponse(response);
                        if(currentPlayer != null)
                            onSuccess.accept(currentPlayer);  // Store HS player to access from method call.
                        else
                            onFailure.accept(new IOException("Failure in fetching the player's highscores."));
                    } catch(Exception e){
                        log.debug("Error in the fetching of the player's highscores.");
                        onFailure.accept(e);
                    }
                }
                @Override
                public void onFailure(Call call, IOException e){
                    log.debug("Failed to fetch the player's highscores from the OSRS Highscore API.");
                    onFailure.accept(e);
                }
            });
        }
    }

    private HSPlayer handleHsPlayerResponse(Response apiResponse){
        HSPlayer hsPlayer = null;
        ResponseBody respBody = apiResponse.body();
        if(respBody != null){
            hsPlayer = gson.fromJson(respBody.charStream(), HSPlayer.class);
        }
        return hsPlayer;
    }
}
