package com.internalClanLead;

import net.runelite.client.RuneLite;
import net.runelite.client.externalplugins.ExternalPluginManager;

public class ExampleClanLeadTest
{
	public static void main(String[] args) throws Exception
	{
		ExternalPluginManager.loadBuiltin(InternalClanLeadPlugin.class);
		RuneLite.main(args);
	}
}