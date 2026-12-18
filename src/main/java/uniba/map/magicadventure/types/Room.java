package uniba.map.magicadventure.types;

import java.io.Serializable;
import java.util.ArrayList;
import java.util.List;

/**
 * Classe per la descrizione di una stanza.
 */
public class Room implements Serializable {

    private static final long serialVersionUID = 1L;
    private int id;
    private String name;
    private String descriptionBeforeAttack;
    private String description;
    private String descriptionLook;
    private String north = null;
    private String south = null;
    private String west = null;
    private String east = null;
    private List<String> items = new ArrayList<>();
    private String enemy = null;

    /**
     * Costruttore vuoto di Room.
     */
    public Room() {
    }

    /**
     * Costruttore di Room inizializzando id, nome e descrizione.
     *
     * @param id
     * @param name
     * @param description
     */
    public Room(int id, String name, String description) {
        this.id = id;
        this.name = name;
        this.description = description;
    }

    /**
     * Getter della descrizione prima di un attacco.
     *
     * @return
     */
    public String getDescriptionBeforeAttack() {
        return descriptionBeforeAttack;
    }

    /**
     * Setter per impostare la descrizione prima di un attacco.
     *
     * @param descriptionBeforeAttack
     */
    public void setDescriptionBeforeAttack(String descriptionBeforeAttack) {
        this.descriptionBeforeAttack = descriptionBeforeAttack;
    }

    /**
     * Setter dell'id della stanza.
     *
     * @param id
     */
    public void setId(int id) {
        this.id = id;
    }

    /**
     * Getter dell'id della stanza.
     *
     * @return
     */
    public int getId() {
        return id;
    }

    /**
     * Getter del nome della stanza.
     *
     * @return
     */
    public String getName() {
        return name;
    }

    /**
     * Setter del nome della stanza.
     *
     * @param name
     */
    public void setName(String name) {
        this.name = name;
    }

    /**
     * Getter della descrizione iniziale di una stanza.
     *
     * @return
     */
    public String getDescription() {
        return description;
    }

    /**
     * Setter della descrizione iniziale di una stanza.
     *
     * @param description
     */
    public void setDescription(String description) {
        this.description = description;
    }

    /**
     * Getter della descrizione della stanza dopo aver fatto il comando osserva.
     *
     * @return
     */
    public String getDescriptionLook() {
        return descriptionLook;
    }

    /**
     * Setter della descrizione della stanza dopo aver fatto il comando osserva.
     *
     * @param descriptionLook
     */
    public void setDescriptionLook(String descriptionLook) {
        this.descriptionLook = descriptionLook;
    }

    /**
     * Getter della stanza a nord.
     *
     * @return
     */
    public String getNorth() {
        return north;
    }

    /**
     * Setter della stanza a nord.
     *
     * @param north
     */
    public void setNorth(String north) {
        this.north = north;
    }

    /**
     * Getter della stanza a sud.
     *
     * @return
     */
    public String getSouth() {
        return south;
    }

    /**
     * Setter della stanza a sud.
     *
     * @param south
     */
    public void setSouth(String south) {
        this.south = south;
    }

    /**
     * Getter della stanza a ovest.
     *
     * @return
     */
    public String getWest() {
        return west;
    }

    /**
     * Setter della stanza a ovest.
     *
     * @param west
     */
    public void setWest(String west) {
        this.west = west;
    }

    /**
     * Getter della stanza a est.
     *
     * @return
     */
    public String getEast() {
        return east;
    }

    /**
     * Setter della stanza a est.
     *
     * @param east
     */
    public void setEast(String east) {
        this.east = east;
    }

    /**
     * Getter del nemico presente nella stanza.
     *
     * @return
     */
    public String getEnemy() {
        return enemy;
    }

    /**
     * Setter del nemico presente nella stanza.
     *
     * @param enemy
     */
    public void setEnemy(String enemy) {
        this.enemy = enemy;
    }

    /**
     * Getter della lista degli item nella stanza.
     *
     * @return
     */
    public List<String> getItems() {
        return items;
    }

    /**
     * Setter della lista degli item nella stanza.
     *
     * @param items
     */
    public void setItems(List<String> items) {
        this.items = items;
    }
    
    /**
     * HashCode generato per il metodo equals.
     *
     * @return
     */
    @Override
    public int hashCode() {
        int hash = 7;
        hash = 29 * hash + this.id;
        return hash;
    }

    /**
     * Metodo usato per comparare due oggetti di tipo Room.
     *
     * @param obj
     * @return
     */
    @Override
    public boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (obj == null) {
            return false;
        }
        if (getClass() != obj.getClass()) {
            return false;
        }
        final Room other = (Room) obj;
        return this.id == other.id;
    }
    
    
}
