package uniba.map.magicadventure.database;

import java.io.Serializable;

/**
 * Classe per elencare gli oggetti che sono nelle stanze dal db.
 */
public class ItemsinaRoom implements Serializable {

    private static final long serialVersionUID = 1L;
    private int idRoom;
    private int idItem;
    private int id;
    private int idSpell;
    private boolean pickedUp;
    private boolean read;

    /**
     * Getter dell'id della stanza di dove si trova l'oggetto.
     *
     * @return
     */
    public int getIdRoom() {
        return idRoom;
    }

    /**
     * Setter dell'id della stanza di dove si trova l'oggetto.
     *
     * @param idRoom
     */
    public void setIdRoom(int idRoom) {
        this.idRoom = idRoom;
    }

    /**
     * Getter dell'id dell'oggetto nella stanza.
     *
     * @return
     */
    public int getIdItem() {
        return idItem;
    }

    /**
     * Setter dell'id dell'oggetto nella stanza.
     *
     * @param idItem
     */
    public void setIdItem(int idItem) {
        this.idItem = idItem;
    }

    /**
     * Getter dell'id univoco dell'oggetto nella stanza.
     *
     * @return
     */
    public int getId() {
        return id;
    }

    /**
     * Setter dell'id univoco dell'oggetto nella stanza.
     *
     * @param id
     */
    public void setId(int id) {
        this.id = id;
    }

    /**
     * Getter dell'id dell'incantesimo se l'oggetto è una pagina.
     *
     * @return
     */
    public int getIdSpell() {
        return idSpell;
    }

    /**
     * Setter dell'id dell'incantesimo se l'oggetto è una pagina.
     *
     * @param idSpell
     */
    public void setIdSpell(int idSpell) {
        this.idSpell = idSpell;
    }

    /**
     * Getter per sapere se l'oggetto è raccolto.
     *
     * @return
     */
    public boolean isPickedUp() {
        return pickedUp;
    }

    /**
     * Setter per dichiarare se l'oggetto è raccolto.
     *
     * @param pickedUp
     */
    public void setPickedUp(boolean pickedUp) {
        this.pickedUp = pickedUp;
    }

    /**
     * Getter per sapere se l'oggetto è letto.
     *
     * @return
     */
    public boolean isRead() {
        return read;
    }

    /**
     * Setter per dichiarare se l'oggetto è letto.
     *
     * @param read
     */
    public void setRead(boolean read) {
        this.read = read;
    }
}
