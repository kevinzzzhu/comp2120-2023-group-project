package com.mygdx.tilegame.entities;

import com.badlogic.gdx.graphics.g2d.Sprite;
import com.badlogic.gdx.maps.tiled.TiledMapTileLayer;
import com.mygdx.tilegame.MyTileGame;

public class Enemy extends Player {
    public Enemy(Sprite sprite, TiledMapTileLayer collisionLayer, Status s, MyTileGame game){
        super(sprite, collisionLayer, s, game);
    }

}
