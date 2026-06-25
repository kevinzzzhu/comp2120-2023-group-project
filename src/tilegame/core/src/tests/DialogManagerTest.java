package tests;

import com.mygdx.tilegame.entities.DialogManager;
import org.junit.Before;
import org.junit.Test;

import java.util.List;

import static org.junit.Assert.*;

public class DialogManagerTest {

    private DialogManager dialogManager;

    @Before
    public void setUp() {
        dialogManager = new DialogManager();
    }

    @Test
    public void testGetDialogForExistingNPC() {
        // Test getting dialog for an existing NPC ("girl")
        String npcName = "girl";
        assertEquals(3, dialogManager.getDialogForNPC(npcName).size());
    }

    @Test
    public void testGetDialogForNonExistentNPC() {
        // Test getting dialog for a non-existent NPC
        String npcName = "nonExistentNPC";
        assertNull(dialogManager.getDialogForNPC(npcName));
    }

    @Test
    public void testGetDialogForToadNPC() {
        // Test getting dialog for the "toad" NPC
        String npcName = "toad";
        assertEquals(4, dialogManager.getDialogForNPC(npcName).size());
    }

    @Test
    public void testGetDialogForMonkeyNPC() {
        // Test getting dialog for the "monkey" NPC
        String npcName = "monkey";
        assertEquals(3, dialogManager.getDialogForNPC(npcName).size());
    }

    @Test
    public void testGetDialogForHuman1NPC() {
        // Test getting dialog for the "human1" NPC
        String npcName = "human1";
        assertEquals(3, dialogManager.getDialogForNPC(npcName).size());
    }

    @Test
    public void testGetDialogForHuman2NPC() {
        // Test getting dialog for the "human2" NPC
        String npcName = "human2";
        assertEquals(3, dialogManager.getDialogForNPC(npcName).size());
    }

    @Test
    public void testGetDialogForGirlNPCSecondLine() {
        // Test getting the second line of dialog for the "girl" NPC
        String npcName = "girl";
        assertEquals("I have a quest for you.", dialogManager.getDialogForNPC(npcName).get(1));
    }

    @Test
    public void testGetDialogForToadNPCThirdLine() {
        // Test getting the third line of dialog for the "toad" NPC
        String npcName = "toad";
        assertEquals("Here's a health potion for you.", dialogManager.getDialogForNPC(npcName).get(2));
    }

    @Test
    public void testGetDialogForGirlNPC_FirstLine() {
        // Test getting the first line of dialog for the "girl" NPC
        String npcName = "girl";
        List<String> dialog = dialogManager.getDialogForNPC(npcName);
        assertEquals("Hello, adventurer!", dialog.get(0));
    }

    @Test
    public void testGetDialogForToadNPC_SecondLine() {
        // Test getting the second line of dialog for the "toad" NPC
        String npcName = "toad";
        List<String> dialog = dialogManager.getDialogForNPC(npcName);
        assertEquals("You're still here?", dialog.get(1));
    }

    @Test
    public void testGetDialogForMonkeyNPC_ThirdLine() {
        // Test getting the third line of dialog for the "monkey" NPC
        String npcName = "monkey";
        List<String> dialog = dialogManager.getDialogForNPC(npcName);
        assertEquals("But I'm feeling lazy today.", dialog.get(2));
    }

    @Test
    public void testGetDialogForHuman1NPC_SecondLine() {
        // Test getting the second line of dialog for the "human1" NPC
        String npcName = "human1";
        List<String> dialog = dialogManager.getDialogForNPC(npcName);
        assertEquals("I have a request for you.", dialog.get(1));
    }

    @Test
    public void testGetDialogForHuman2NPC_FirstLine() {
        // Test getting the first line of dialog for the "human2" NPC
        String npcName = "human2";
        List<String> dialog = dialogManager.getDialogForNPC(npcName);
        assertEquals("Hello there!", dialog.get(0));
    }

    @Test
    public void testGetDialogForToadNPC_NonExistentLine() {
        // Test getting a non-existent line of dialog for the "toad" NPC
        String npcName = "toad";
        List<String> dialog = dialogManager.getDialogForNPC(npcName);
        try {
            String element = dialog.get(5);
            fail("Expected IndexOutOfBoundsException, but got element: " + element);
        } catch (IndexOutOfBoundsException e) {
            // This is expected, and the test will pass
        }
    }

}
