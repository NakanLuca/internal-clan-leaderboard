package com.internalClanLead.api;

import com.google.gson.Gson;
import com.internalClanLead.model.WOM.WOMClan;
import lombok.extern.slf4j.Slf4j;
import okhttp3.*;

import javax.inject.Inject;
import javax.inject.Singleton;
import java.io.IOException;
import java.util.function.Consumer;

@Slf4j
@Singleton
public class WOMClient {
    // TODO: Fetch the clan list matching the clan name from the WOM API. -- DONE
    // TODO: Test matching of clan.
    // TODO: Fetch the clan details matching the clan ID from the WOM API. -- DONE
    // TODO: Test player list of clan.

    private final OkHttpClient httpClient;
    private final Gson gson;
    private final String strBaseURL = "https://api.wiseoldman.net/v2";
    // URL used to fetch WOM clan ID from clan name.
    // "https://api.wiseoldman.net/v2/groups/?name=[clanName]";
    // URL used to fetch clan members from WOM clan ID.
    // "https://api.wiseoldman.net/v2/groups/[clanId]";

    @Inject
    public WOMClient(OkHttpClient httpClient, Gson gson) {

        this.httpClient = httpClient;
        this.gson = gson;
    }

    // method which makes the request to fetch the clan details based on a clanId via the WOM API
    public void getClanDetailsById(int clanId, Consumer<WOMClan> onSuccess, Consumer<Exception> onFailure) {

        HttpUrl womClanUrl = HttpUrl.parse(strBaseURL + "/groups/" + clanId);

        if(womClanUrl != null){
            Request request = new Request.Builder().url(womClanUrl).build();
            Call apiCall = httpClient.newCall(request);
            apiCall.enqueue(new Callback() {
                @Override
                public void onResponse(Call call, Response response) {

                    if(!response.isSuccessful()){
                        onFailure.accept(new IOException("Failed HTTP response " + response.code()));
                        return;
                    }
                    try(response){
                        WOMClan playerClan = handleClanDetailResponse(response);
                        if(playerClan != null)
                            onSuccess.accept(playerClan); // Store the WOM clan details to access from method call.
                        else
                            onFailure.accept(new IOException("Failure in fetching the details of the clan"));
                    } catch(Exception e){
                        log.debug("Error in the fetching of the details of the clan.");
                        onFailure.accept(e);
                    }
                }
                @Override
                public void onFailure(Call call, IOException e){
                    log.debug("Failed to fetch the clan details from the WOM API.");
                    onFailure.accept(e);
                }
            });
        }
    }

    // method which makes the request to fetch clans matching the clanName via the WOM API
    public void getClanIdByName(String clanName, Consumer<WOMClan[]> onSuccess, Consumer<Exception> onFailure) {
        // TODO: might have to update group (clan) to update clan members data.

        HttpUrl baseUrl = HttpUrl.parse(strBaseURL + "/groups/");
        HttpUrl.Builder WOMClanUrlBuilder;
        if(baseUrl != null){

            WOMClanUrlBuilder = baseUrl.newBuilder();
            HttpUrl womClansUrl = WOMClanUrlBuilder
                                    .addQueryParameter("name", clanName)
                                    .build();
            Request request = new Request.Builder().url(womClansUrl).build();
            Call apiCall = httpClient.newCall(request);
            apiCall.enqueue(new Callback() {
                @Override
                public void onResponse(Call call, Response response) {

                    if(!response.isSuccessful()){
                        onFailure.accept(new IOException("Failed HTTP response " + response.code()));
                        return;
                    }
                    try(response){
                        WOMClan[] clanList = handleClanListResponse(response);
                        if(clanList.length > 0)
                            onSuccess.accept(clanList);  // Store the WOM clan list to access from method call.
                        else
                            onFailure.accept(new IOException("Failure in fetching the matching clan list"));
                    } catch(Exception e){
                        log.debug("Error in the fetching of the matching clan list.");
                        onFailure.accept(e);
                    }
                }
                @Override
                public void onFailure(Call call, IOException e){
                    log.debug("Failed to fetch the clan list from the WOM API.");
                    onFailure.accept(e);
                }
            });
        }
    }

    // Method to handle the clan list WOM API response and convert it to it's corresponding json Model
    private WOMClan[] handleClanListResponse (Response apiResponse){
        WOMClan[] matchingClans = new WOMClan[0];
        ResponseBody respBody = apiResponse.body();
        if(respBody != null){
            matchingClans = gson.fromJson(respBody.charStream(), WOMClan[].class);
        }
        return matchingClans;
    }

    // Method to handle the clan details WOM API response and convert it to it's corresponding json Model
    private WOMClan handleClanDetailResponse(Response apiResponse){
        WOMClan playerClan = null;
        ResponseBody respBody = apiResponse.body();
        if(respBody != null){
            playerClan = gson.fromJson(respBody.charStream(), WOMClan.class);
        }
        return playerClan;
    }
}
