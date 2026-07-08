package com.internalClanLead.model;

import lombok.Getter;
import lombok.Setter;

// Model class ton contain the needed information (about clans) from the WOM api response.
@Getter
@Setter
public class WOMClan {
    private int id;
    private String name;
    private String clanChat;
}
