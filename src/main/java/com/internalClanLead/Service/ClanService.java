package com.internalClanLead.Service;

import com.internalClanLead.api.HSClient;
import com.internalClanLead.api.WOMClient;
import com.internalClanLead.model.WOM.WOMClan;

import javax.inject.Inject;
import javax.inject.Singleton;
import java.util.function.Consumer;

// TODO: Contain the business logic and manages API calls.
@Singleton
public class ClanService {
    // TODO: Manage the WOM API response (WOM clan list) and match the user's clan to the correct one.
    // TODO: Manage the WOM API response (Clan Member's list) and store it in the appropriate model.
    private final WOMClient womClient;
    private final HSClient hsClient;

    @Inject
    public ClanService(WOMClient womClient, HSClient hsClient){
        this.womClient = womClient;
        this.hsClient = hsClient;
    }
    //TODO: remove, test method
    public void getClanIdByName(String clanName, Consumer<Integer> onSuccess, Consumer<Exception> onFailure){

        womClient.getClanIdByName(
            clanName,
            womClans -> {
                int clanId = findClanIdByName(clanName, womClans);
                if(clanId > 0)
                    onSuccess.accept(clanId);
                else
                    onFailure.accept(new Exception("Error in matching the clan name with an existing clan."));
            },
            error ->
            {
            });
    }

    private int findClanIdByName(String clanName, WOMClan[] womClans){
        int clanId = -1;
        for(WOMClan current: womClans){
            if(current.getName().equalsIgnoreCase(clanName)){
                clanId = current.getId();
                break;
            }
            else if(current.getClanChat().equalsIgnoreCase(clanName)){
                clanId = current.getId();
                break;
            }
        }
        return clanId;
    }
    public void loadUserClan(String clanName) {
        //TODO: Method to return all clan members with their boss KC based on the clan name from client.
    }
}
