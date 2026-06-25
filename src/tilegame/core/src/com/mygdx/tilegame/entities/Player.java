package com.mygdx.tilegame.entities;

import com.badlogic.gdx.Gdx;
import com.badlogic.gdx.Input;
import com.badlogic.gdx.InputProcessor;
import com.badlogic.gdx.graphics.Texture;
import com.badlogic.gdx.graphics.g2d.Batch;
import com.badlogic.gdx.graphics.g2d.Sprite;
import com.badlogic.gdx.maps.tiled.TiledMapTileLayer;
import com.badlogic.gdx.math.Vector2;
import com.mygdx.tilegame.MyTileGame;
import com.mygdx.tilegame.inventory.Inventory;
import com.mygdx.tilegame.inventory.ItemLoader;
import com.mygdx.tilegame.screens.BattleScreen;
import com.mygdx.tilegame.screens.Dialog;
import com.mygdx.tilegame.screens.InventoryScreen;

import java.util.Random;


public class Player extends Sprite implements InputProcessor {
    private int health = 100;
    private int attack = 10;
    private int defense = 10;
    private boolean isNPC = false;
    private boolean isEnemy = false;

    private static ItemLoader itemLoader = new ItemLoader("items/itemData.json5");

    public static float getPositionX() {
        return positionX;
    }

    public static float getPositionY() {
        return positionY;
    }

    private static float positionX = 40f;

    private static float positionY = 400f;

    public MyTileGame game;


    public int getHealth() {
        return health;
    }

    public void setHealth(int health) {
        this.health = health;
    }

    public int getAttack() {
        return attack;
    }

    public void setAttack(int attack) {
        this.attack = attack;
    }

    public int getDefense() {
        return defense;
    }

    public void setDefense(int defense) {
        this.defense = defense;
    }

    private Status type = Status.NORMAL;  // status of the player

    public void setStatus(Status type) {
        this.type = type;
    }

    public Status getStatus() {
        return type;
    }

    public Vector2 getVelocity() {
        return velocity;
    }

    /**
     * Returns the inventory
     *
     * @return inventory
     * @author Kevin Zhu u7338066
     */
    public static Inventory getInventory() {
        if (inventory == null) {
            inventory = new Inventory();
            Random random = new Random();
            for (int i = 0; i < 24; i++){
                int randomIndex = random.nextInt(8);
                inventory.addItem(itemLoader.getItemByIndex(randomIndex));
            }
        }
        return inventory;
    }

    // Inventory Array
    private static Inventory inventory;

    private Vector2 velocity = new Vector2();

    public float getSpeed() {
        return speed;
    }

    public float getGravity() {
        return gravity;
    }

    public TiledMapTileLayer getCollisionLayer() {
        return collisionLayer;
    }

    private float speed = 2 * 60;
    private float gravity = 60 * 1.8f;
    private TiledMapTileLayer collisionLayer;

    public Player(Sprite sprite, TiledMapTileLayer collisionLayer, Status s, MyTileGame game) {
        super(sprite);
        this.collisionLayer = collisionLayer;
        this.type = s;
        this.game = game;
    }

    @Override
    public void draw(Batch spriteBatch) {
        update(Gdx.graphics.getDeltaTime());
        super.draw(spriteBatch);
    }

    public void update(float delta) {
//        velocity.y -= gravity * delta;

//        if (velocity.y > speed) {
//            velocity.y = speed;
//        } else if (velocity.y < speed) {
//            velocity.y = -speed;
//        }

        float oldX = getX(), oldY = getY();
        float tileWidth = collisionLayer.getTileWidth();
        float tileHeight = collisionLayer.getTileHeight();
        boolean collidedX = false;
        boolean collidedY = false;


        setX(getX() + velocity.x * delta);

        if (velocity.x < 0) {
            //top left
            collidedX = collisionLayer.getCell((int) (getX() / tileWidth), (int) ((getY() + getHeight()) / tileHeight)).getTile()
                    .getProperties().containsKey("blocked");
            //middle left
            if (!collidedX) {
                collidedX = collisionLayer.getCell((int) (getX() / tileWidth), (int) ((getY() + getHeight() / 2) / tileHeight)).getTile()
                        .getProperties().containsKey("blocked");

            }
            if (!collidedX) {
                collidedX = collisionLayer.getCell((int) (getX() / tileWidth), (int) ((getY()) / tileHeight)).getTile()
                        .getProperties().containsKey("blocked");
            }

            //detecting enemy or NPC

            //top left
            isNPC = collisionLayer.getCell((int) (getX() / tileWidth), (int) ((getY() + getHeight()) / tileHeight)).getTile()
                    .getProperties().containsKey("NPC");
            isEnemy = collisionLayer.getCell((int) (getX() / tileWidth), (int) ((getY() + getHeight()) / tileHeight)).getTile()
                    .getProperties().containsKey("enemy");
            //middle left
            if(!isNPC){
                isNPC = collisionLayer.getCell((int) (getX() / tileWidth), (int) ((getY() + getHeight() / 2) / tileHeight)).getTile()
                        .getProperties().containsKey("NPC");
            }
            if(!isEnemy){
                isEnemy = collisionLayer.getCell((int) (getX() / tileWidth), (int) ((getY() + getHeight() / 2) / tileHeight)).getTile()
                        .getProperties().containsKey("enemy");
            }
            //bottom left
            if(!isNPC){
                isNPC = collisionLayer.getCell((int) (getX() / tileWidth), (int) ((getY()) / tileHeight)).getTile()
                        .getProperties().containsKey("NPC");
            }
            if(!isEnemy){
                isEnemy = collisionLayer.getCell((int) (getX() / tileWidth), (int) ((getY()) / tileHeight)).getTile()
                        .getProperties().containsKey("enemy");
            }
        } else if (velocity.x > 0) {
            //top right
            collidedX = collisionLayer.getCell((int) ((getX() + getWidth()) / tileWidth), (int) ((getY() + getHeight()) / tileHeight)).getTile()
                    .getProperties().containsKey("blocked");
            //middle right
            if (!collidedX) {
                collidedX = collisionLayer.getCell((int) ((getX() + getWidth()) / tileWidth), (int) ((getY() + getHeight() / 2) / tileHeight)).getTile()
                        .getProperties().containsKey("blocked");
            }
            if (!collidedX) {
                collidedX = collisionLayer.getCell((int) ((getX() + getWidth()) / tileWidth), (int) ((getY()) / tileHeight)).getTile()
                        .getProperties().containsKey("blocked");
            }
            //top right
            isNPC = collisionLayer.getCell((int) ((getX() + getWidth()) / tileWidth), (int) ((getY() + getHeight()) / tileHeight)).getTile()
                    .getProperties().containsKey("NPC");
            isEnemy = collisionLayer.getCell((int) ((getX() + getWidth()) / tileWidth), (int) ((getY() + getHeight()) / tileHeight)).getTile()
                    .getProperties().containsKey("enemy");
            //middle right
            if(!isNPC){
                isNPC = collisionLayer.getCell((int) ((getX() + getWidth()) / tileWidth), (int) ((getY() + getHeight() / 2) / tileHeight)).getTile()
                        .getProperties().containsKey("NPC");
            }
            if(!isEnemy){
                isEnemy = collisionLayer.getCell((int) ((getX() + getWidth()) / tileWidth), (int) ((getY() + getHeight() / 2) / tileHeight)).getTile()
                        .getProperties().containsKey("enemy");
            }
            //bottom right
            if(!isNPC){
                isNPC = collisionLayer.getCell((int) ((getX() + getWidth()) / tileWidth), (int) ((getY()) / tileHeight)).getTile()
                        .getProperties().containsKey("NPC");
            }
            if(!isEnemy){
                isEnemy = collisionLayer.getCell((int) ((getX() + getWidth()) / tileWidth), (int) ((getY()) / tileHeight)).getTile()
                        .getProperties().containsKey("enemy");
            }
        }

        if (collidedX) {
            setX(oldX);
            setY(oldY);
            velocity.x = 0;
        }

        setY(getY() + velocity.y * delta);

        if (velocity.y < 0) {
            //left down
            collidedY = collisionLayer.getCell((int) (getX() / tileWidth), (int) (getY() / tileHeight)).getTile()
                    .getProperties().containsKey("blocked");
            //middle down
            if (!collidedY) {
                collidedY = collisionLayer.getCell((int) ((getX() + getWidth() / 2) / tileWidth), (int) (getY() / tileHeight)).getTile()
                        .getProperties().containsKey("blocked");
            }
            //right down
            if (!collidedY) {
                collidedY = collisionLayer.getCell((int) ((getX() + getWidth()) / tileWidth), (int) (getY() / tileHeight)).getTile()
                        .getProperties().containsKey("blocked");
            }

            isNPC = collisionLayer.getCell((int) (getX() / tileWidth), (int) (getY() / tileHeight)).getTile()
                    .getProperties().containsKey("NPC");
            isEnemy = collisionLayer.getCell((int) (getX() / tileWidth), (int) (getY() / tileHeight)).getTile()
                    .getProperties().containsKey("enemy");
            if(!isNPC){
                isNPC = collisionLayer.getCell((int) ((getX() + getWidth() / 2) / tileWidth), (int) (getY() / tileHeight)).getTile()
                        .getProperties().containsKey("NPC");
            }
            if(!isEnemy){
                isEnemy = collisionLayer.getCell((int) ((getX() + getWidth() / 2) / tileWidth), (int) (getY() / tileHeight)).getTile()
                        .getProperties().containsKey("enemy");
            }
            if(!isNPC){
                isNPC = collisionLayer.getCell((int) ((getX() + getWidth()) / tileWidth), (int) (getY() / tileHeight)).getTile()
                        .getProperties().containsKey("NPC");
            }
            if(!isEnemy){
                isEnemy = collisionLayer.getCell((int) ((getX() + getWidth()) / tileWidth), (int) (getY() / tileHeight)).getTile()
                        .getProperties().containsKey("enemy");
            }
        } else if (velocity.y > 0) {
            //left up
            collidedY = collisionLayer.getCell((int) (getX() / tileWidth), (int) ((getY() + getHeight()) / tileHeight)).getTile()
                    .getProperties().containsKey("blocked");
            //middle up
            if (!collidedY) {
                collidedY = collisionLayer.getCell((int) ((getX() + getWidth() / 2) / tileWidth), (int) ((getY() + getHeight()) / tileHeight)).getTile()
                        .getProperties().containsKey("blocked");
            }
            //right up
            if (!collidedY) {
                collidedY = collisionLayer.getCell((int) ((getX() + getWidth()) / tileWidth), (int) ((getY() + getHeight()) / tileHeight)).getTile()
                        .getProperties().containsKey("blocked");
            }
            isNPC = collisionLayer.getCell((int) (getX() / tileWidth), (int) ((getY() + getHeight()) / tileHeight)).getTile()
                    .getProperties().containsKey("NPC");
            isEnemy = collisionLayer.getCell((int) (getX() / tileWidth), (int) ((getY() + getHeight()) / tileHeight)).getTile()
                    .getProperties().containsKey("enemy");
            if(!isNPC){
                isNPC = collisionLayer.getCell((int) ((getX() + getWidth() / 2) / tileWidth), (int) ((getY() + getHeight()) / tileHeight)).getTile()
                        .getProperties().containsKey("NPC");
            }
            if(!isEnemy){
                isEnemy = collisionLayer.getCell((int) ((getX() + getWidth() / 2) / tileWidth), (int) ((getY() + getHeight()) / tileHeight)).getTile()
                        .getProperties().containsKey("enemy");
            }
            if(!isNPC){
                isNPC = collisionLayer.getCell((int) ((getX() + getWidth()) / tileWidth), (int) ((getY() + getHeight()) / tileHeight)).getTile()
                        .getProperties().containsKey("NPC");
            }
            if(!isEnemy){
                isEnemy = collisionLayer.getCell((int) ((getX() + getWidth()) / tileWidth), (int) ((getY() + getHeight()) / tileHeight)).getTile()
                        .getProperties().containsKey("enemy");
            }
        }
        if (collidedY) {
            setY(oldY);
            velocity.y = 0;
        }
    }

    @Override
    public boolean keyDown(int keycode) {
        switch (keycode) {
            case Input.Keys.W:
                velocity.y = speed;
                break;
            case Input.Keys.A:
                velocity.x = -speed;
                break;
            case Input.Keys.D:
                velocity.x = speed;
                break;
            case Input.Keys.S:
                velocity.y = -speed;
                break;
            case Input.Keys.I:
                this.positionX = getX();
                this.positionY = getY();
                game.setScreen(new InventoryScreen(this));
                break;
            case Input.Keys.SPACE:
                if(isNPC){
                    //setScreen to the dialogue screen
                    //test whether it works
                    this.positionX = getX();
                    this.positionY = getY();
                    game.setScreen(new Dialog(this));
                }
                if(isEnemy){
                    //setScreen to the battle system
                    //test whether it works
                    this.positionX = getX();
                    this.positionY = getY();
                    game.setScreen(new BattleScreen(this, new Enemy(new Sprite(new Texture("img/enemy.png")), null, Status.ATTACK, game), game));
                }
        }
        return true;
    }


    @Override
    public boolean keyUp(int keycode) {
        switch (keycode) {
            case Input.Keys.W:
            case Input.Keys.S:
                velocity.y = 0;
                break;
            case Input.Keys.A:
            case Input.Keys.D:
                velocity.x = 0;
                break;
        }
        return true;
    }

    @Override
    public boolean keyTyped(char character) {
        return false;
    }

    @Override
    public boolean touchDown(int screenX, int screenY, int pointer, int button) {
        return false;
    }

    @Override
    public boolean touchUp(int screenX, int screenY, int pointer, int button) {
        return false;
    }

    @Override
    public boolean touchCancelled(int screenX, int screenY, int pointer, int button) {
        return false;
    }

    @Override
    public boolean touchDragged(int screenX, int screenY, int pointer) {
        return false;
    }

    @Override
    public boolean mouseMoved(int screenX, int screenY) {
        return false;
    }

    @Override
    public boolean scrolled(float amountX, float amountY) {
        return false;
    }

}
