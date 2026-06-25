package com.mygdx.tilegame.screens;

import com.badlogic.gdx.Gdx;
import com.badlogic.gdx.Screen;
import com.badlogic.gdx.graphics.Color;
import com.badlogic.gdx.graphics.Texture;
import com.badlogic.gdx.graphics.g2d.BitmapFont;
import com.badlogic.gdx.scenes.scene2d.InputEvent;
import com.badlogic.gdx.scenes.scene2d.Stage;
import com.badlogic.gdx.scenes.scene2d.Touchable;
import com.badlogic.gdx.scenes.scene2d.ui.Image;
import com.badlogic.gdx.scenes.scene2d.ui.ImageButton;
import com.badlogic.gdx.scenes.scene2d.ui.Label;
import com.badlogic.gdx.scenes.scene2d.utils.ClickListener;
import com.badlogic.gdx.scenes.scene2d.utils.TextureRegionDrawable;
import com.badlogic.gdx.utils.Align;
import com.mygdx.tilegame.entities.Player;
import com.mygdx.tilegame.inventory.Inventory;

/**
 * The InventoryScreen class represents the game screen for the inventory.
 * It displays the player's stats, equipped items, and items in the inventory.
 * It also allows the player to use and throw items.
 * It also allows the player to wear and take off equipments.
 * It also allows the player to exit the inventory screen.
 *
 * @author Kevin Zhu u7338066
 */
public class InventoryScreen implements Screen {
    // Stage
    private Stage stage;

    public final BitmapFont font = new BitmapFont();

    // Player
    private Player player;

    // Background of inventory
    private Image inventoryBackground;

    // UI of inventory
    private Image inventoryUI;

    // Exit button
    private ImageButton exitButton;

    // Headers
    private Label[] headers;
    private String[] headerStrings = {"Stats", "Equipments", "Description:"};

    // Possible stats of player
    // 0: HP
    // 1: DMG
    // 2: SPD
    // 3: LVL
    private Label[] stats;

    // Buttons that can be pressed to applied to the selected slot
    // 0: Use
    // 1: Throw
    private ImageButton[] slotButtons;
    private Label[] slotButtonsLabels;

    // Description of items
    private Label itemDescriptions;

    // Slot images of items
    private ImageButton[] itemSlots;

    private Image highlightedSlot;
    private Image equippedSlot;

    // Images of wearing equipments
    private Image wearingWeapon;
    private Image wearingHelmet;
    private Image wearingArmor;
    private Image wearingGloves;
    private Image wearingShoes;

    /**
     * Constructor
     * @param player
     */
    public InventoryScreen(Player player) {
        this.player = player;
    }

    /**
     * Show the inventory screen
     */
    @Override
    public void show() {
        stage = new Stage();

        // set input processor
        Gdx.input.setInputProcessor(stage);

        // Initialize and position the inventory background
        inventoryBackground = new Image(new Texture("img/background.png"));
        inventoryBackground.setSize(Gdx.graphics.getWidth(), Gdx.graphics.getHeight());
        inventoryBackground.setPosition(0, 0); // Position at the bottom-left corner
        stage.addActor(inventoryBackground);

        // Initialize and position UI elements
        inventoryUI = new Image(new Texture("img/inventoryUI.png"));
        float desiredWidth = Gdx.graphics.getWidth();

        // Calculate the scale factor based on the desired width and the original width of the PNG
        float scaleFactor = desiredWidth / 2296f;

        // Calculate the height based on the scale factor
        float uiWidth = 2296 * scaleFactor;
        float uiHeight = 1741 * scaleFactor * 1.1f;
        inventoryUI.setSize(uiWidth, uiHeight);

        // Position the UI in the center of the screen
        float uiX = (Gdx.graphics.getWidth() - uiWidth) / 2;
        float uiY = (Gdx.graphics.getHeight() - uiHeight) / 2;
        inventoryUI.setPosition(uiX, uiY);
        stage.addActor(inventoryUI);

        // Initialize and position the exit button
        exitButton = new ImageButton(new TextureRegionDrawable(new Texture("img/exit.png")));
        exitButton.setSize(64, 64); // Resize the button
        exitButton.setPosition(10, Gdx.graphics.getHeight() - exitButton.getHeight() - 10); // Position at top left with a small margin
        exitButton.addListener(new ClickListener() {
            @Override
            public void clicked(InputEvent event, float x, float y) {
                player.game.setScreen(new Play(player));
            }
        });
        stage.addActor(exitButton);

        // Fonts and Colors
        Label.LabelStyle[] labelColors = new Label.LabelStyle[] {
                new Label.LabelStyle(font, new Color(1, 1, 1, 1)), // white
                new Label.LabelStyle(font, new Color(0, 190 / 255.f, 1, 1)), // blue
                new Label.LabelStyle(font, new Color(1, 212 / 255.f, 0, 1)), // yellow
                new Label.LabelStyle(font, new Color(0, 1, 60 / 255.f, 1)), // green
                new Label.LabelStyle(font, new Color(220 / 255.f, 0, 0, 1)), // red
        };

        // Initialize headers
        headers = new Label[headerStrings.length];

        for (int i = 0; i < headers.length; i++) {
            headers[i] = new Label(headerStrings[i], labelColors[0]);
            headers[i].setFontScale(2f);
            if (i == 2) headers[2].setFontScale(1.3f);
            headers[i].setTouchable(Touchable.disabled);
            headers[i].setAlignment(Align.center); // Align to center for better positioning

            // Position each header
            float centerX = Gdx.graphics.getWidth() / 2 - headers[i].getWidth() / 2; // Center x-coordinate
            if (i == 0) headers[0].setPosition(centerX/2 - 125f, Gdx.graphics.getHeight()*3 / 4 + 80f); // Stats
            else if (i == 1) headers[1].setPosition(centerX/2 - 90f, Gdx.graphics.getHeight() / 2 + 40f); // Equipments
            else if (i == 2) headers[2].setPosition(centerX + 60f, Gdx.graphics.getHeight()*3 / 4 + 60f); // Description

            stage.addActor(headers[i]);
        }

        // Create stats TODO: Add stats to inventory
        stats = new Label[4];
        for (int i = 0; i < stats.length; i++) {
            stats[i] = new Label("", labelColors[0]);
            stats[i].setSize(62, 4);
            stats[i].setFontScale(1f);
            stats[i].setTouchable(Touchable.disabled);
            stats[i].setAlignment(Align.left);
            if (i == 0) stats[0].setStyle(labelColors[3]);
            else if (i == 1) stats[1].setStyle(labelColors[4]);
            else if (i == 2) stats[2].setStyle(labelColors[1]);
            else if (i == 3) stats[3].setStyle(labelColors[2]);
            stage.addActor(stats[i]);
        }

        slotButtons = new ImageButton[2];
        slotButtonsLabels = new Label[2];
        String[] texts = { "USE", "THROW" };
        for (int i = 0; i < 2; i++) {
            if (i == 0) {
                slotButtons[i] = new ImageButton(new TextureRegionDrawable(new Texture("img/use.png")));
                slotButtons[i].setPosition(Gdx.graphics.getWidth() / 2 + 3, Gdx.graphics.getHeight() * 3 / 4 - 100);
                slotButtons[i].addListener(new ClickListener() {
                    @Override
                    public void clicked(InputEvent event, float x, float y) {
                        Player.getInventory().useSelectedItem();
                        player.game.setScreen(new InventoryScreen(player));
                    }
                });
            } else if (i == 1) {
                slotButtons[i] = new ImageButton(new TextureRegionDrawable(new Texture("img/throw.png")));
                slotButtons[i].setPosition(Gdx.graphics.getWidth() / 2 + 170, Gdx.graphics.getHeight() * 3 / 4 - 100);
                slotButtons[i].addListener(new ClickListener() {
                    @Override
                    public void clicked(InputEvent event, float x, float y) {
                        Player.getInventory().throwSelectedItems();
                        player.game.setScreen(new InventoryScreen(player));
                    }
                });
            }
            slotButtons[i].setSize(50, 50);

            slotButtonsLabels[i] = new Label(texts[i], labelColors[4]);
            slotButtonsLabels[i].setFontScale(1.5f);
            slotButtonsLabels[i].setSize(100, 50);
            slotButtonsLabels[i].setAlignment(Align.left);
            slotButtonsLabels[i].setTouchable(Touchable.enabled);

            if (i == 0) {
                slotButtonsLabels[i].setPosition(Gdx.graphics.getWidth() / 2 + 70, Gdx.graphics.getHeight() * 3 / 4 - 100);
                slotButtonsLabels[i].addListener(new ClickListener() {
                    @Override
                    public void clicked(InputEvent event, float x, float y) {
                        Player.getInventory().useSelectedItem();
                        player.game.setScreen(new InventoryScreen(player));

                    }
                });
            } else if (i == 1) {
                slotButtonsLabels[i].setPosition(Gdx.graphics.getWidth() / 2 + 220, Gdx.graphics.getHeight() * 3 / 4 - 100);
                slotButtonsLabels[i].addListener(new ClickListener() {
                    @Override
                    public void clicked(InputEvent event, float x, float y) {
                        Player.getInventory().throwSelectedItems();
                        player.game.setScreen(new InventoryScreen(player));
                    }
                });
            }
            stage.addActor(slotButtons[i]);
            stage.addActor(slotButtonsLabels[i]);
        }

        // Descriptions of items
        if (Player.getInventory().getSelectedItem() != null){
            itemDescriptions = new Label(Player.getInventory().getSelectedItem().description, labelColors[4]);
            itemDescriptions.setFontScale(1f);
            itemDescriptions.setPosition(Gdx.graphics.getWidth() / 2 + 10, Gdx.graphics.getHeight()*3 / 4 + 10);
            stage.addActor(itemDescriptions);
        }

        // Item slots
        itemSlots = new ImageButton[Inventory.NUM_SLOTS];
        for (int i = 0; i < Player.getInventory().getNumItems(); i++) {
            // Calculate column and row based on item index
            int column = i % 4; // 0, 1, 2, 3 for the first row, then 0, 1, 2, 3 for the second row, and so on
            int row = i / 4;   // 0 for the first row, 1 for the second row, and so on

            // Calculate x and y positions based on column and row
            float xPosition = Gdx.graphics.getWidth() / 2 + 14 + column * 83;
            float yPosition = Gdx.graphics.getHeight() * 3 / 4 - 160 - row * 64;

            // Highlight and wear equipped items
            if (Player.getInventory().getItem(i) == null) continue; // Skip empty slots
            if (Player.getInventory().getItem(i).equipped){
                // Highlight equipped item
                equippedSlot = new Image(new Texture("items/equipped.png"));
                equippedSlot.setSize(80, 80);
                equippedSlot.setPosition(xPosition - 15, yPosition - 15);
                stage.addActor(equippedSlot);

                // Wear equipped item
                // Weapon
                if (Player.getInventory().getWearingWeapon() != null){
                    wearingWeapon = new Image(new Texture(Player.getInventory().getWearingWeapon().image));
                    wearingWeapon.setSize(60, 60);
                    wearingWeapon.setPosition(75, Gdx.graphics.getHeight()/2 - 150);
                    stage.addActor(wearingWeapon);
                }
                // Helmet
                if (Player.getInventory().getWearingHelmet() != null){
                    wearingHelmet = new Image(new Texture(Player.getInventory().getWearingHelmet().image));
                    wearingHelmet.setSize(60, 60);
                    wearingHelmet.setPosition(155, Gdx.graphics.getHeight()/2 - 60);
                    stage.addActor(wearingHelmet);
                }
                // Armor
                if (Player.getInventory().getWearingArmor() != null){
                    wearingArmor = new Image(new Texture(Player.getInventory().getWearingArmor().image));
                    wearingArmor.setSize(60, 60);
                    wearingArmor.setPosition(155, Gdx.graphics.getHeight()/2 - 150);
                    stage.addActor(wearingArmor);
                }
                // Gloves
                if (Player.getInventory().getWearingGloves() != null){
                    wearingGloves = new Image(new Texture(Player.getInventory().getWearingGloves().image));
                    wearingGloves.setSize(60, 60);
                    wearingGloves.setPosition(235, Gdx.graphics.getHeight()/2 - 150);
                    stage.addActor(wearingGloves);
                }
                // Shoes
                if (Player.getInventory().getWearingShoes() != null){
                    wearingShoes = new Image(new Texture(Player.getInventory().getWearingShoes().image));
                    wearingShoes.setSize(60, 60);
                    wearingShoes.setPosition(155, Gdx.graphics.getHeight()/2 - 240);
                    stage.addActor(wearingShoes);
                }
            }

            // Slots
            itemSlots[i] = new ImageButton(new TextureRegionDrawable(new Texture(Player.getInventory().getItem(i).image)));
            itemSlots[i].setSize(50, 50);

            itemSlots[i].setPosition(xPosition, yPosition);
            final int finalI = i;
            itemSlots[i].addListener(new ClickListener() {
                @Override
                public void clicked(InputEvent event, float x, float y) {
                    Player.getInventory().selectedItemChange();
                    Player.getInventory().getItem(finalI).selected = true;
                    player.game.setScreen(new InventoryScreen(player));
                }
            });

            // Highlight selected item
            if (Player.getInventory().getItem(i).isSelected()){
                highlightedSlot = new Image(new Texture("items/selected.png"));
                highlightedSlot.setSize(60, 60);
                highlightedSlot.setPosition(xPosition - 5, yPosition - 5);
                stage.addActor(highlightedSlot);
            }
            stage.addActor(itemSlots[i]);
        }
    }

    /**
     * Render the inventory screen
     * @param delta The time in seconds since the last render.
     */
    @Override
    public void render(float delta) {
        // Clear screen
        Gdx.gl.glClear(Gdx.gl.GL_COLOR_BUFFER_BIT);

        // Draw stage
        stage.act(delta);
        stage.draw();
    }

    /**
     * Resize the inventory screen
     * @param width
     * @param height
     */
    @Override
    public void resize(int width, int height) {

    }

    /**
     * Pause the inventory screen
     */
    @Override
    public void pause() {

    }

    /**
     * Resume the inventory screen
     */
    @Override
    public void resume() {

    }

    /**
     * Hide the inventory screen
     */
    @Override
    public void hide() {

    }

    /**
     * Dispose the inventory screen
     */
    @Override
    public void dispose() {
        stage.dispose();
    }
}
