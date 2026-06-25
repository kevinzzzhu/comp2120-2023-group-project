package com.mygdx.tilegame.entities;

import com.badlogic.gdx.Game;
import com.badlogic.gdx.Input;
import com.badlogic.gdx.InputProcessor;
import com.mygdx.tilegame.MyTileGame;
import com.mygdx.tilegame.entities.Enemy;
import com.mygdx.tilegame.entities.Player;
import com.mygdx.tilegame.entities.Status;
import com.mygdx.tilegame.screens.Play;

import static com.badlogic.gdx.math.MathUtils.random;

public class BattleSystem implements InputProcessor {

    /**
     * The `BattleSystem` class handles the game logic for battles between a player and an enemy.
     * It implements the `InputProcessor` interface to capture user input during battle.
     * This class manages player and enemy statistics, combat actions, and battle outcomes.
     *
     * @author Steven u7108792
     * @version 1.0
     */

    // Indicates if the battle has ended
    public boolean battleEnd = false;

    private Player player;
    private Enemy enemy;
    private int turn = 0;

    /**
     * Constructs a new `BattleSystem` instance with the given player and enemy.
     *
     * @param player The player character participating in the battle.
     * @param enemy  The enemy character the player is facing in battle.
     */

    public BattleSystem(Player player, Enemy enemy) {
        this.player = player;
        this.enemy = enemy;
    }

    public Player getPlayer() {
        return player;
    }

    public Enemy getEnemy() {
        return enemy;
    }

    private int subtract(int a, int b) {
        int result = a - b;
        return Math.max(result, 0);
    }

    protected boolean battle() {
        while(player.getHealth() > 0 && enemy.getHealth() > 0){
            if (turn % 2 == 0) {
                enemy.setStatus(Status.ATTACK);
            } else {
                enemy.setStatus(Status.DEFEND);
            }
            turn++;
            if(player.getHealth() <= 0 || enemy.getHealth() <= 0){
                battleEnd = true;
                break;
            }
        }
        return battleEnd;
    }


    /**
     * Handles the 'attack' action during a battle.
     * Adjusts player and enemy health based on the outcome of the attack.
     */
    private void attack() {
        // Store the player's previous status
        Status prev = player.getStatus();

        // Set the player's status to 'ATTACK'
        player.setStatus(Status.ATTACK);

        // Calculate the damage to player and enemy
        int damageToPlayer = enemy.getAttack();
        int damageToEnemy = player.getAttack();

        // Determine the enemy's current status and react accordingly
        switch (enemy.getStatus()) {
            case ATTACK:
                // Reduce player's health and enemy's health
                player.setHealth(subtract(player.getHealth(), damageToPlayer));
                enemy.setHealth(subtract(enemy.getHealth(), damageToEnemy));
                break;
            case DEFEND:
                // Reduce enemy's health based on the difference between enemy's attack and player's defense
                enemy.setHealth(subtract(enemy.getHealth(), Math.max(0, enemy.getAttack() - player.getDefense())));

                // Reduce enemy's defense
                enemy.setDefense(enemy.getDefense() - 1);
                break;
            case HEAL:
                // Reduce enemy's health based on player's attack
                enemy.setHealth(subtract(enemy.getHealth(), player.getAttack()));

                // If enemy's health is still positive, apply a random healing bonus
                if (enemy.getHealth() > 0) {
                    enemy.setHealth(enemy.getHealth() + random.nextInt(30, 60));
                }
                break;
        }

        // Restore the player's previous status
        player.setStatus(prev);
    }

    /**
     * Handles the 'defend' action during a battle.
     * Modifies player and enemy attributes based on the defensive action.
     */
    private void defend() {
        // Store the player's previous status
        Status prev = player.getStatus();

        // Set the player's status to 'DEFEND'
        player.setStatus(Status.DEFEND);

        // Calculate the damage to player based on the difference between enemy's attack and player's defense
        int damageToPlayer = Math.max(0, enemy.getAttack() - player.getDefense());

        // Determine the enemy's current status and react accordingly
        switch (enemy.getStatus()) {
            case ATTACK:
                // Reduce player's health based on the difference between enemy's attack and player's defense
                player.setHealth(subtract(player.getHealth(), subtract(enemy.getAttack(), player.getDefense())));

                // Reduce player's defense
                player.setDefense(player.getDefense() - 1);

                // Increase player's attack temporarily
                player.setAttack(player.getAttack() + 20);
                break;
            case DEFEND:
                // Increase player's and enemy's defense
                player.setDefense(player.getDefense() + 2);
                enemy.setDefense(enemy.getDefense() + 2);
                break;
            case HEAL:
                // Increase player's defense
                player.setDefense(player.getDefense() + 5);

                // If enemy's health is still positive, apply a random healing bonus
                if (enemy.getHealth() > 0) {
                    enemy.setHealth(enemy.getHealth() + random.nextInt(30, 60));
                }
                break;
        }

        // Restore the player's previous status
        player.setStatus(prev);
    }

    /**
     * Handles the 'run' action during a battle.
     * Determines the player's next status based on the enemy's health.
     */
    private void run() {
        // Store the player's previous status
        Status prev = player.getStatus();

        // Set the player's status to 'RUN'
        player.setStatus(Status.RUN);

        // Check if the enemy's health is below a threshold for running
        if (enemy.getHealth() < 50) {
            // Set the player's status to 'TRYING_TO_RUN' and change the game screen
            player.setStatus(Status.TRYING_TO_RUN);
            player.game.setScreen(new Play(player));
        } else {
            // Set the player's status to 'CONFUSED'
            player.setStatus(Status.CONFUSED);
        }
    }

    /**
     * Handles the 'heal' action during a battle.
     * Increases the player's health with a random healing bonus.
     */
    private void heal() {
        // Set the player's status to 'HEAL'
        player.setStatus(Status.HEAL);
        // Increase the player's health with a random value in the range [30, 60]
        player.setHealth(player.getHealth() + random.nextInt(30, 60));
        // Restore the player's status to 'NORMAL'
        player.setStatus(Status.NORMAL);
        switch (enemy.getStatus()) {
            case ATTACK:
                // Reduce player's health and enemy's health
                player.setHealth(subtract(player.getHealth(), enemy.getAttack()));
                break;
        }
    }

    /**
     * InputProcessor method key down overide
     * @param keycode the key pressed chooses which action to take
     * bypasses the controls laid out in the Player class
     */
    @Override
    public boolean keyDown(int keycode) {
        switch (keycode) {
            case Input.Keys.W:
                run();
                isBattleEnd();
                break;
            case Input.Keys.A:
                attack();
                isBattleEnd();
                break;
            case Input.Keys.D:
                defend();
                isBattleEnd();
                break;
            case Input.Keys.S:
                heal();
                isBattleEnd();
                break;
        }
        return false;
    }

    public void isBattleEnd() {
        if (player.getHealth() <= 0 || enemy.getHealth() <= 0) {
            battleEnd = true;
            player.game.setScreen(new Play(player));
        }
    }

    // Other InputProcessor methods...

    @Override
    public boolean keyUp(int keycode){
        return false;
    }

    @Override
    public boolean keyTyped(char character){
        return false;
    }

    @Override
    public boolean touchDown(int screenX, int screenY, int pointer, int button){
        return false;
    }

    @Override
    public boolean touchUp(int screenX, int screenY, int pointer, int button){
        return false;
    }

    @Override
    public boolean touchCancelled(int screenX, int screenY, int pointer, int button){
        return false;
    }

    @Override
    public boolean touchDragged(int screenX, int screenY, int pointer){
        return false;
    }

    @Override
    public boolean mouseMoved(int screenX, int screenY){
        return false;
    }

    @Override
    public boolean scrolled(float amountX, float amountY){
        return false;
    }

}
