package com.internalClanLead.model.WOM;

import lombok.Getter;
import lombok.Setter;

// Model class ton contain the needed information (about clans) from the WOM api response.
@Getter
@Setter
public class WOMClan {
    private int id;
    private String name;
    private String clanChat;
    //Initial instanciation to avoid null pointers when building objects from the WOM API response.
    private WOMClanMember[] memberships = new WOMClanMember[0];
}
