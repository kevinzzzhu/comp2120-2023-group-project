package com.mygdx.tilegame.inventory;

/**
 * Item class to store items. Has all the functionalities
 * of a normal item such as getting name, description, and type.
 * Also has extra features such as equipment stats and rarity.
 *
 * @author Kevin Zhu u7338066
 */
public class Item {
    // Item's index
    public int index;

    // Name of the item
    public String name;

    // Description of the item
    public String description;

    // The type of the item
    // 0: Equipment
    // 1: Consumable
    public int type;

    // Extra feature: The rarity of the item

    // Extra feature: Equipment stats
    public int hp = 0;
    public int dmg = 0;
    public int def = 0;

    // Image repository of the item
    public String image;

    public boolean selected = false;



    // Determine if this item is equipped
    public boolean equipped = false;

    public Item() {
    }

    /**
     * Copy constructor. Used for deep copying items from the item loader.
     * @param other
     */
    public Item(Item other) {
        this.index = other.index;
        this.name = other.name;
        this.description = other.description;
        this.type = other.type;
        this.hp = other.hp;
        this.dmg = other.dmg;
        this.def = other.def;
        this.image = other.image;
        this.selected = other.selected;
        this.equipped = other.equipped;
    }

    /**
     * For equipment items
     * Gives increased stats and can be sold for gold
     *
     * @param name
     * @param description
     * @param dmg
     * @param def
     */
    public Item(int index, String name, String description, int dmg, int def, String image) {
        this.index = index;
        this.name = name;
        this.description = description;
        this.type = 0;
        this.dmg = dmg;
        this.def = def;
        this.image = image;
    }

    /**
     * For consumable items
     * Only can be consumed for hp or sold for gold
     *
     * @param index
     * @param name
     * @param description
     * @param hp
     */
    public Item(int index, String name, String description, int hp, String image) {
        this.index = index;
        this.name = name;
        this.description = description;
        this.type = 1;
        // Potion Add or Minus HP
        this.hp = hp;
        this.image = image;
    }

    /**
     * Returns the description of the item
     * @return description
     */
    public String getDescription() {
        return description;
    }

    /**
     * Returns the name of the item
     * @return name
     */
    public String getName() {
        return name;
    }

    /**
     * Returns the type of the item
     */
    public int getType() {
        return type;
    }

    /**
     * Returns the index of the item
     */
    public int getIndex() {
        return index;
    }

    /**
     * Returns the hp of the item
     */
    public int getHp() {
        return hp;
    }

    /**
     * Returns the dmg of the item
     */
    public int getDmg() {
        return dmg;
    }

    /**
     * Returns the def of the item
     */
    public int getDef() {
        return def;
    }

    /**
     * Returns the image of the item
     */
    public String getImage() {
        return image;
    }

    /**
     * Returns the selected status of the item
     */
    public boolean isSelected() {
        return selected;
    }

    /**
     * Returns the equipped status of the item
     */
    public boolean isEquipped() {
        return equipped;
    }
}
