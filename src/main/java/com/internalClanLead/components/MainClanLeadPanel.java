package com.internalClanLead.components;

import java.awt.BorderLayout;
import javax.swing.*;

import net.runelite.client.ui.PluginPanel;

public class MainClanLeadPanel extends PluginPanel {

    // Title of the main panel
    private final JLabel panelTitle = new JLabel("Internal clan leaderboard");
    //Constructor
    public MainClanLeadPanel() {
        BorderLayout blMain = new BorderLayout();
        JPanel mainContent = new JPanel();
        JButton testBtn = new JButton("Testing.");
        setLayout(blMain);
        mainContent.add(panelTitle);
        mainContent.add(testBtn);

        testBtn.addActionListener(e -> {
            panelTitle.setText("WHOA it works!");
        });

        add(mainContent, BorderLayout.NORTH);
    }

    // Getters and Setters.
    public String getTitle () {
        return this.panelTitle.getText();
    }
    public void setTitle (String newTitle){
        this.panelTitle.setText(newTitle);
    }
}
