package com.internalClanLead;

import com.google.inject.Provides;
import javax.inject.Inject;

import com.internalClanLead.Service.ClanService;
import com.internalClanLead.api.HSClient;
import com.internalClanLead.model.ClanMember;
import lombok.extern.slf4j.Slf4j;
import net.runelite.client.plugins.PluginDescriptor;
import net.runelite.client.eventbus.Subscribe;
import net.runelite.api.ChatMessageType;
import net.runelite.api.Client;
import net.runelite.api.GameState;
import net.runelite.api.events.GameStateChanged;
import net.runelite.client.config.ConfigManager;
import net.runelite.client.plugins.Plugin;
import net.runelite.client.ui.ClientToolbar;
import net.runelite.client.ui.NavigationButton;

import com.internalClanLead.components.MainClanLeadPanel;
import net.runelite.client.util.ImageUtil;
import net.runelite.api.events.ClanChannelChanged;

import java.awt.image.BufferedImage;
import java.util.ArrayList;

@Slf4j
@PluginDescriptor(name = "Internal clan leaderboard.")
public class InternalClanLeadPlugin extends Plugin {
	private final String strMemberListURL = "https://api.wiseoldman.net/v2/groups/25218";
	private String strClanName;
	@Inject
	private Client client;
	@Inject
	private ExampleClanLeadConfig config;
	@Inject
	private ClientToolbar clientToolbar;
	@Inject
	private ClanService clanService;
	private MainClanLeadPanel mainPanel;
	private NavigationButton navBtn;
	private ArrayList<ClanMember> clanMembersList;


	// startUp() treated as constructor here
	@Override
	protected void startUp() throws Exception {
		// TODO: fetch clan name of user
		this.strClanName = "";
		this.mainPanel = new MainClanLeadPanel();
		// TODO: change the icon
		BufferedImage navBtnIcon = ImageUtil.loadImageResource(
				InternalClanLeadPlugin.class,
				"info.png"
		);
		this.navBtn = NavigationButton.builder()
						.tooltip(strClanName + " leaderboard")
						.icon(navBtnIcon)
						.priority(5)
						.panel(mainPanel)
						.build();
		this.clientToolbar.addNavigation(navBtn);
		if(client.getClanChannel() != null){
			mainPanel.setTitle(client.getClanChannel().toString());

		}


		// TODO: remove default log msgs
		//log.debug("Example started!");
	}

	@Override
	protected void shutDown() throws Exception {

		clientToolbar.removeNavigation(navBtn);
		// TODO: remove default log msgs
		log.debug("Example stopped!");
	}

	@Subscribe
	public void onClanChannelChanged(ClanChannelChanged event)
	{
		if (event.getClanChannel() != null) {
			// Used for testing api
			//TODO Use clanService to fetch and load data here
			/*
			clanService.getClanIdByName(
					event.getClanChannel().getName(),
					clanId -> {
						mainPanel.setTitle(clanId.toString());
					},
					error -> {

					}
			);*/
			mainPanel.setTitle(event.getClanChannel().getName());
			// Left the clan
			//return;
		}

		// Joined a clan
	}

	private void buildSidePanel(){

	}


	@Subscribe
	public void onGameStateChanged(GameStateChanged gameStateChanged) {
		if (gameStateChanged.getGameState() == GameState.LOGGED_IN) {
			client.addChatMessage(ChatMessageType.GAMEMESSAGE, "", "Example says " + config.greeting(), null);
		}
	}

	@Provides
	ExampleClanLeadConfig provideConfig(ConfigManager configManager) {
		return configManager.getConfig(ExampleClanLeadConfig.class);
	}
}
