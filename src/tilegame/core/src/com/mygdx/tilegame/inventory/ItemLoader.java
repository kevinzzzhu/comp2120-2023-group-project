package com.mygdx.tilegame.inventory;

import com.badlogic.gdx.utils.Json;
import com.badlogic.gdx.Gdx;
import com.badlogic.gdx.files.FileHandle;

import java.util.ArrayList;

/**
 * A helper ItemLoader class which loads items from a json file.
 * Other classes can use this class to load the specific item by index.
 *
 * @author Kevin Zhu u7338066
 */
public class ItemLoader {

    private ArrayList<Item> items;

    /**
     * Constructor
     *
     * @param jsonFilePath
     */
    public ItemLoader(String jsonFilePath) {
        items = new ArrayList<Item>();
        loadItemsFromJson(jsonFilePath);
    }

    /**
     * Load items from json file
     *
     * @param jsonFilePath
     */
    private void loadItemsFromJson(String jsonFilePath) {
        FileHandle file = Gdx.files.internal(jsonFilePath);
        String jsonContent = file.readString();

        Json json = new Json();
        Item[] itemsArray = json.fromJson(Item[].class, jsonContent);

        for (Item item : itemsArray) {
            items.add(item);
        }
    }

    /**
     * Get item by index
     *
     * @param index
     * @return item
     */
    public Item getItemByIndex(int index) {
        for (int i = 0; i < items.size(); i++) {
            if (i == index) {
                return new Item(items.get(i));
            }
        }
        return null; // Return null if item with given index is not found
    }
}
