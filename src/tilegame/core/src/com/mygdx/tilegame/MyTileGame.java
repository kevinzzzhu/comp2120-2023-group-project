package com.mygdx.tilegame;

import com.badlogic.gdx.Game;
import com.badlogic.gdx.graphics.Texture;
import com.badlogic.gdx.graphics.g2d.Sprite;
import com.badlogic.gdx.graphics.g2d.SpriteBatch;
import com.badlogic.gdx.maps.tiled.TiledMapTileLayer;
import com.badlogic.gdx.maps.tiled.TmxMapLoader;
import com.badlogic.gdx.utils.ScreenUtils;
import com.mygdx.tilegame.entities.Enemy;
import com.mygdx.tilegame.entities.Player;
import com.mygdx.tilegame.entities.Status;
import com.mygdx.tilegame.screens.BattleScreen;
import com.mygdx.tilegame.screens.InventoryScreen;
import com.mygdx.tilegame.screens.Play;

public class MyTileGame extends Game {

    @Override
    public void create() {
        setScreen(new Play(this));
    }

    @Override
    public void render() {
        super.render();
    }

    @Override
    public void dispose() {
        super.dispose();
    }

    @Override
    public void resize(int width, int height) {
        super.resize(width, height);
    }

    @Override
    public void pause() {
        super.pause();
    }

    @Override
    public void resume() {
        super.resume();
    }


}
