package com.internalClanLead.model;

import lombok.Getter;
import lombok.Setter;

// Model class to contain the needed information (about clanMembers) from the WOM api response.
@Getter
@Setter
public class WOMClanMember {
    private WOMPlayer player;
}
