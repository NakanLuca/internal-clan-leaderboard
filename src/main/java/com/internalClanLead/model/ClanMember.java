package com.internalClanLead.model;
import lombok.Getter;

import java.util.HashMap;

public class ClanMember {

    private String strRSN;
    @Getter
    private HashMap<String, Integer> hmBossKcs;

    public ClanMember(String strRSN){
        this.strRSN = strRSN;
        this.hmBossKcs = new HashMap<>();
    }
}
