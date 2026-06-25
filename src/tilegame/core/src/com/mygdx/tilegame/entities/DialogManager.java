package com.mygdx.tilegame.entities;

import java.util.ArrayList;
import java.util.HashMap;
import java.util.List;
import java.util.Map;

/**
 * The DialogManager class manages dialogues for various NPCs in the game.
 * Each NPC has a name and a list of dialogues.
 * This class provides methods to access dialogues for specific NPCs.
 * @author Hafizh u7316882
 */
public class DialogManager {
    // A map to store NPCs and their respective dialogues
    private final Map<String, NPC> npcs;

    /**
     * Constructs a DialogManager and initializes the NPC map.
     */
    public DialogManager() {
        // Initialize the NPC map in the constructor
        npcs = new HashMap<>();

        // Define dialogues for the "girl" NPC
        List<String> girlDialog = new ArrayList<>();
        girlDialog.add("Hello, adventurer!"); // First line of dialogue
        girlDialog.add("I have a quest for you."); // Second line of dialogue
        girlDialog.add("Will you accept it?"); // Third line of dialogue

        // Define dialogues for the "toad" NPC
        List<String> toadDialog = new ArrayList<>();
        toadDialog.add("Get out of my sight!"); // First line of dialogue
        toadDialog.add("You're still here?"); // Second line of dialogue
        toadDialog.add("Here's a health potion for you."); // Third line of dialogue
        toadDialog.add("HAHA, did you actually think I was going to give it to you?"); // Fourth line of dialogue

        // Define dialogues for the "monkey" NPC
        List<String> monkeyDialog = new ArrayList<>();
        monkeyDialog.add("I'm no ordinary human."); // First line of dialogue
        monkeyDialog.add("I can cause trouble."); // Second line of dialogue
        monkeyDialog.add("But I'm feeling lazy today."); // Third line of dialogue

        // Define dialogues for a generic human NPC
        List<String> human1Dialog = new ArrayList<>();
        human1Dialog.add("Greetings, traveler!"); // First line of dialogue
        human1Dialog.add("I have a request for you."); // Second line of dialogue
        human1Dialog.add("Would you be willing to help?"); // Third line of dialogue

        // Define dialogues for another generic human NPC
        List<String> human2Dialog = new ArrayList<>();
        human2Dialog.add("Hello there!"); // First line of dialogue
        human2Dialog.add("I seek assistance with a task."); // Second line of dialogue
        human2Dialog.add("Could you lend a hand?"); // Third line of dialogue

        // Create NPCs and associate them with their respective dialogues
        npcs.put("girl", new NPC("girl", girlDialog));
        npcs.put("toad", new NPC("toad", toadDialog));
        npcs.put("monkey", new NPC("monkey", monkeyDialog));
        npcs.put("human1", new NPC("human1", human1Dialog)); // Adding a generic human NPC
        npcs.put("human2", new NPC("human2", human2Dialog)); // Adding another generic human NPC
    }

    /**
     * Get the dialogues for a specific NPC by their name.
     *
     * @param npcName The name of the NPC.
     * @return A list of dialogues for the NPC, or null if NPC not found.
     */
    public List<String> getDialogForNPC(String npcName) {
        NPC npc = npcs.get(npcName);
        if (npc != null) {
            return npc.getDialog();
        }
        return null; // Return null if NPC not found
    }

    /**
     * A nested class to represent an NPC with a name and dialogues.
     */
    public static class NPC {
        private final String name; // The name of the NPC
        private final List<String> dialog; // The list of dialogues for the NPC

        /**
         * Constructs an NPC with a name and dialogues.
         *
         * @param name   The name of the NPC.
         * @param dialog The list of dialogues for the NPC.
         */
        public NPC(String name, List<String> dialog) {
            this.name = name;
            this.dialog = dialog;
        }

        /**
         * Get the name of the NPC.
         *
         * @return The name of the NPC.
         */
        public String getName() {
            return name;
        }

        /**
         * Get the list of dialogues for the NPC.
         *
         * @return The list of dialogues for the NPC.
         */
        public List<String> getDialog() {
            return dialog;
        }
    }
}