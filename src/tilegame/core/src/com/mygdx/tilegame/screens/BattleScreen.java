package com.mygdx.tilegame.screens;

import com.badlogic.gdx.Gdx;
import com.badlogic.gdx.Screen;
import com.badlogic.gdx.graphics.Texture;
import com.badlogic.gdx.graphics.g2d.BitmapFont;
import com.badlogic.gdx.graphics.g2d.Sprite;
import com.badlogic.gdx.graphics.g2d.SpriteBatch;
import com.mygdx.tilegame.MyTileGame;
import com.mygdx.tilegame.entities.BattleSystem;
import com.mygdx.tilegame.entities.Enemy;
import com.mygdx.tilegame.entities.Player;
import com.mygdx.tilegame.entities.Status;

/**
 * The BattleScreen class represents the screen where battles take place in the game.
 * It handles rendering the battle environment, player and enemy stats, and input processing.
 *
 * @author Steven u7108792
 * @version 1.0
 */
public class BattleScreen implements Screen {

    private Player player;
    private Enemy enemy;
    public static Texture backgroundTexture;
    public static Sprite backgroundSprite;
    private SpriteBatch spriteBatch;

    private MyTileGame game;
    private BattleSystem battle;

    private Texture statBoxTexture;
    private Sprite statBoxSprite;

    private BitmapFont font;

    private Sprite enemySprite;
    private Sprite playerSprite;

    protected boolean battleOver = false;

    /**
     * Loads the necessary textures for the battle screen.
     */
    private void loadTextures(){
        backgroundTexture = new Texture("battle zone/battle.png");
        backgroundSprite = new Sprite(backgroundTexture);
        statBoxTexture = new Texture("battle zone/dialog.png");
        statBoxSprite = new Sprite(statBoxTexture);

        Texture playerTestTexture = new Texture("img/player.png");
        playerSprite = new Sprite(playerTestTexture);
        Texture enemyTestTexture = new Texture("img/enemy.png");
        enemySprite = new Sprite(enemyTestTexture);
    }

    /**
     * Constructs a new BattleScreen with the provided player, enemy, and game instance.
     *
     * @param player The player character.
     * @param enemy  The enemy character.
     * @param game   The game instance.
     */
    public BattleScreen(Player player, Enemy enemy, MyTileGame game){
        loadTextures();
        spriteBatch = new SpriteBatch();
        this.player = player;
        this.enemy = enemy;
    }

    /**
     * Renders the background of the battle screen.
     */
    public void renderBackground(){
        backgroundSprite.setSize(800, 800);
        backgroundSprite.draw(spriteBatch);
    }

    /**
     * Renders the statistics box, displaying player and enemy stats.
     */
    public void renderStatBox(){
        statBoxSprite.setSize(800, 200);
        statBoxSprite.draw(spriteBatch);
        updateStatBox();
    }

    /**
     * Renders the player character's sprite.
     */
    private void renderPlayerBox(){
        playerSprite.setSize(100, 300);
        playerSprite.setPosition(100, 50);
        playerSprite.draw(spriteBatch);
    }

    /**
     * Renders the enemy character's sprite.
     */
    private void renderEnemyBox(){
        enemySprite.setSize(500, 450);
        enemySprite.setPosition(370, 250);
        enemySprite.draw(spriteBatch);
    }

    /**
     * Updates the statistics displayed in the stat box.
     */
    private void updateStatBox(){
        font = new BitmapFont();
        font.getData().setScale(2);
        font.draw(spriteBatch, "Player HP: " + battle.getPlayer().getHealth(), 550, 160);
        font.draw(spriteBatch, "Player ATK: " + battle.getPlayer().getAttack(), 550, 110);
        font.draw(spriteBatch, "Player DEF: " + battle.getPlayer().getDefense(), 550, 60);
        font.draw(spriteBatch, "Enemy HP: " + battle.getEnemy().getHealth(), 500, 700);
        font.draw(spriteBatch, "Enemy Status: " + battle.getEnemy().getStatus(), 450, 750);
        font.draw(spriteBatch, "Attack [A]", 60, 160);
        font.draw(spriteBatch, "Defend [D]", 250, 160);
        font.draw(spriteBatch, "Heal [S]", 60, 60);
        font.draw(spriteBatch, "Run [W]", 250, 60);
        font.draw(spriteBatch, "Player Status: " + battle.getPlayer().getStatus(), 50, 750);
        font.draw(spriteBatch, runed(), 50, 700);
    }

    /**
     * Determines the run status and provides corresponding messages.
     *
     * @return A message regarding the running status.
     */
    private String runed(){
        do {
            if(battle.getPlayer().getStatus().equals(Status.CONFUSED)){
                return "You can't run away!";
            } else if(battle.getPlayer().getStatus().equals(Status.TRYING_TO_RUN)){
                return "You ran away!";
            }
        } while(battle.getPlayer().getStatus().equals("RUN"));
        return "";
    }

    @Override
    public void render(float delta){
        spriteBatch.begin();
        renderBackground(); // Render the background first.
        renderEnemyBox();
        renderPlayerBox();
        renderStatBox();
        spriteBatch.end();
    }

    @Override
    public void show(){
        battle = new BattleSystem(player, enemy);
        Gdx.input.setInputProcessor(battle);
    }

    @Override
    public void resize(int width, int height){

    }

    @Override
    public void pause(){

    }

    @Override
    public void resume(){

    }

    @Override
    public void hide(){

    }

    @Override
    public void dispose(){

    }
}