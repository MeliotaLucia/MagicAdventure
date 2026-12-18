package uniba.map.magicadventure.types;

import java.io.Serializable;
import java.util.Set;

/**
 * Classe per la descrizione degli oggetti.
 */
public class Item implements Serializable {

    private static final long serialVersionUID = 1L;
    private int id;
    private String name;
    private String description;
    private Set<String> alias;
    private boolean readable = false;
    private boolean drinkable = false;
    private boolean pickupable = true;
    private boolean read = false;
    private boolean drunk = false;
    private boolean pickedup = false;

    /**
     * Costruttore vuoto di item.
     */
    public Item() {
    }

    /**
     * Getter per sapere se l'oggetto è preso.
     *
     * @return
     */
    public boolean isPickedup() {
        return pickedup;
    }

    /**
     * Setter per impostare se l'oggetto è preso.
     *
     * @param pickedup
     */
    public void setPickedup(boolean pickedup) {
        this.pickedup = pickedup;
    }

    /**
     * Setter per impostare l'id.
     *
     * @param id
     */
    public void setId(int id) {
        this.id = id;
    }

    /**
     * Getter dell'id.
     *
     * @return
     */
    public int getId() {
        return id;
    }

    /**
     * Getter del nome.
     *
     * @return
     */
    public String getName() {
        return name;
    }

    /**
     * Setter per impostare il nome.
     *
     * @param name
     */
    public void setName(String name) {
        this.name = name;
    }

    /**
     * Getter della descrizione.
     *
     * @return
     */
    public String getDescription() {
        return description;
    }

    /**
     * Setter per impostare la descrizione.
     *
     * @param description
     */
    public void setDescription(String description) {
        this.description = description;
    }

    /**
     * Getter degli alias.
     *
     * @return
     */
    public Set<String> getAlias() {
        return alias;
    }

    /**
     * Setter per impostare gli alias.
     *
     * @param alias
     */
    public void setAlias(Set<String> alias) {
        this.alias = alias;
    }

    /**
     * Getter per sapere se l'oggetto è leggibile.
     *
     * @return
     */
    public boolean isReadable() {
        return readable;
    }

    /**
     * Setter per impostare se l'oggetto è leggibile.
     *
     * @param readable
     */
    public void setReadable(boolean readable) {
        this.readable = readable;
    }

    /**
     * Getter per sapere se l'oggetto è bevibile.
     *
     * @return
     */
    public boolean isDrinkable() {
        return drinkable;
    }

    /**
     * Setter per impostare se l'oggetto è bevibile.
     *
     * @param drinkable
     */
    public void setDrinkable(boolean drinkable) {
        this.drinkable = drinkable;
    }

    /**
     * Getter per sapere se l'oggetto è stato preso.
     *
     * @return
     */
    public boolean isPickupable() {
        return pickupable;
    }

    /**
     * Setter per impostare se l'oggetto è prendibile.
     *
     * @param pickupable
     */
    public void setPickupable(boolean pickupable) {
        this.pickupable = pickupable;
    }

    /**
     * Getter per sapere se l'oggetto è stato letto.
     *
     * @return
     */
    public boolean isRead() {
        return read;
    }

    /**
     * Setter per impostare se l'oggetto è stato letto.
     *
     * @param read
     */
    public void setRead(boolean read) {
        this.read = read;
    }

    /**
     * Getter per sapere se l'oggetto è stato bevuto.
     *
     * @return
     */
    public boolean isDrunk() {
        return drunk;
    }

    /**
     * Setter per impostare se l'oggetto è stato bevuto.
     *
     * @param drunk
     */
    public void setDrunk(boolean drunk) {
        this.drunk = drunk;
    }

    /**
     * HashCode generato per il metodo equals.
     *
     * @return
     */
    @Override
    public int hashCode() {
        int hash = 7;
        hash = 53 * hash + this.id;
        return hash;
    }

    /**
     * Metodo usato per comparare due oggetti di tipo Spell.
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
        final Item other = (Item) obj;
        return this.id == other.id;
    }

    /**
     * Visualizzazione di un item.
     *
     * @return
     */
    @Override
    public String toString() {
        return name + " : " + description + '.';
    }
}
