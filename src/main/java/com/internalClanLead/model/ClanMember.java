package com.internalClanLead.model;

import java.util.HashMap;

public class ClanMember {

    private String strRSN;
    private HashMap<String, Integer> hmBossKcs;

    public ClanMember(String strRSN){
        this.strRSN = strRSN;
    }
}
