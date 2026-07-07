package com.internalClanLead.components;

import com.internalClanLead.model.LeaderboardEntry;
import java.util.ArrayList;

public class LeaderboardTable {

    private String strBossName;
    private ArrayList<LeaderboardEntry> lstEntries;

    public LeaderboardTable(String strBossName) {
        this.strBossName = strBossName;
    }
}
