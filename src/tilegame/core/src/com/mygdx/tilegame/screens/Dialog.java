package com.mygdx.tilegame.screens;

import com.badlogic.gdx.Gdx;
import com.badlogic.gdx.Input;
import com.badlogic.gdx.Screen;
import com.badlogic.gdx.graphics.Texture;
import com.badlogic.gdx.graphics.g2d.BitmapFont;
import com.badlogic.gdx.graphics.g2d.Sprite;
import com.badlogic.gdx.graphics.g2d.SpriteBatch;
import com.badlogic.gdx.utils.ScreenUtils;
import com.mygdx.tilegame.entities.DialogManager;
import com.mygdx.tilegame.entities.Player;

import java.util.Random;

/**
 * The Dialog class represents the game screen for dialogues with NPCs.
 * It displays background images, NPC images, dialog boxes, and text.
 * @author Hafizh u7316882
 */
public class Dialog implements Screen {
    // Textures for the background and dialog box
    public static Sprite backgroundSprite;
    public static Sprite dialogBox;
    public static Sprite NPCImage;

    // SpriteBatch for rendering
    private final SpriteBatch spriteBatch;

    // BitmapFont for text rendering
    private final BitmapFont font; // You need to initialize this font

    // DialogManager to manage NPC dialogues
    private DialogManager dialogs;

    // Index of the current line of dialogue
    private int currentLineIndex;

    // Name of the current NPC speaking
    private final String currentNPCName;

    // Instantiating the game
    private final Player player;

    /**
     * Constructs a Dialog screen.
     *
     * @param player The player object.
     */
    public Dialog(Player player) {
        // Initialize the SpriteBatch and BitmapFont
        spriteBatch = new SpriteBatch();
        font = new BitmapFont(); // Initialize your font as needed
        this.player = player;

        // Load textures and initialize variables
        loadTextures();

        // Choose a random NPC to start the dialog
        String[] npcNames = {"girl", "toad", "monkey"};
        Random random = new Random();
        int randomIndex = random.nextInt(npcNames.length);
        currentNPCName = npcNames[randomIndex];
    }

    private void loadTextures() {
        // Load background and dialog box textures
        backgroundSprite = new Sprite(new Texture("img/dialog-background.png"));
        dialogBox = new Sprite(new Texture("img/dialog.png"));
        NPCImage = new Sprite(new Texture("img/npc.png"));

        // Initialize the DialogManager and currentLineIndex
        dialogs = new DialogManager();
        currentLineIndex = 0;
    }

    /**
     * Render the background image.
     */
    public void renderBackground() {
        spriteBatch.begin();
        backgroundSprite.setSize(800, 800);
        backgroundSprite.draw(spriteBatch);
        spriteBatch.end();
    }

    /**
     * Render the NPC image.
     */
    public void renderNPC() {
        float npcWidth = 250; // Adjust the NPC's width as needed
        float npcHeight = 450; // Adjust the NPC's height as needed
        float npcX = (Gdx.graphics.getWidth() - npcWidth) / 2;
        float npcY = (Gdx.graphics.getHeight() - npcHeight) / 2;

        spriteBatch.begin();
        spriteBatch.draw(NPCImage, npcX, npcY, npcWidth, npcHeight);
        spriteBatch.end();
    }

    /**
     * Render the dialog image on the screen.
     */
    public void renderDialogImage() {
        float dialogWidth = 600;
        float dialogHeight = 150;
        float dialogX = (Gdx.graphics.getWidth() - dialogWidth) / 2;
        float dialogY = 20;

        spriteBatch.begin();
        spriteBatch.draw(dialogBox, dialogX, dialogY, dialogWidth, dialogHeight);
        spriteBatch.end();
    }

    /**
     * Render the current line of dialogue.
     */
    public void renderDialogue() {
        float boxWidth = 550;
        float boxHeight = 150;
        float boxX = (Gdx.graphics.getWidth() - boxWidth) / 2;
        float boxY = 10;

        spriteBatch.begin();
        spriteBatch.setColor(1, 1, 1, 1);

        // Calculate text position
        float textX = boxX + 20;
        float textY = boxY + boxHeight - 20;

        // Check if currentLineIndex is within bounds
        if (currentLineIndex >= 0 && currentLineIndex < dialogs.getDialogForNPC(currentNPCName).size()) {
            // Get the current line of dialogue
            String line = dialogs.getDialogForNPC(currentNPCName).get(currentLineIndex);

            // Increase the text scale (adjust the value as needed)
            font.getData().setScale(1.2f);

            // Draw only the visible characters
            font.draw(spriteBatch, line, textX, textY);
            int remainingChars = line.length();

            if (remainingChars > 0) {
                // Check if Enter is pressed to skip to the next line
                if (Gdx.input.isKeyJustPressed(Input.Keys.ENTER)) {
                    currentLineIndex++; // Move to the next line
                }
            }
        } else {
            // All dialogue lines have been displayed
            // Transition to the Play screen
            player.game.setScreen(new Play(this.player));
        }

        spriteBatch.end();
    }

    @Override
    public void render(float delta) {
        // Clear the screen
        ScreenUtils.clear(1, 1, 1, 1);

        // Render the background image
        renderBackground();

        // Render the NPC image in the middle of the screen
        renderNPC();

        // Render the dialog image on top of the background
        renderDialogImage();

        // Render the dialog text on top of everything
        renderDialogue();
    }

    @Override
    public void show() {

    }

    @Override
    public void resize(int width, int height) {

    }

    @Override
    public void pause() {

    }

    @Override
    public void resume() {

    }

    @Override
    public void hide() {

    }

    @Override
    public void dispose() {
        // Dispose of any resources when this screen is no longer needed
        spriteBatch.dispose();
        font.dispose();
    }
}