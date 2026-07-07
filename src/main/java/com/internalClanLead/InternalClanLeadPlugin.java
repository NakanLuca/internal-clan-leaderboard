package com.internalClanLead;

import com.google.inject.Provides;
import javax.inject.Inject;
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

import java.awt.image.BufferedImage;

@Slf4j
@PluginDescriptor(
	name = "Internal clan leaderboard."
)
public class InternalClanLeadPlugin extends Plugin
{
	private final String strMemberListURL = "https://api.wiseoldman.net/v2/groups/25218";
	private String strClanName;
	@Inject
	private Client client;
	@Inject
	private ExampleClanLeadConfig config;
	@Inject
	private ClientToolbar clientToolbar;
	private MainClanLeadPanel mainPanel;
	private NavigationButton navBtn;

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

		// TODO: remove default log msgs
		//log.debug("Example started!");
	}

	@Override
	protected void shutDown() throws Exception {

		clientToolbar.removeNavigation(navBtn);
		// TODO: remove default log msgs
		log.debug("Example stopped!");
	}

	// Fetches clan member list through the WOM API.
	private void fetchClanMemberList(){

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
