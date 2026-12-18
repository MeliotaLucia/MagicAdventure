package uniba.map.magicadventure.datastructures;

import java.io.Serializable;
import java.util.ArrayList;
import java.util.List;
import uniba.map.magicadventure.types.Item;

/**
 * Classe per la descrizione dell'inventario.
 */
public class Inventory implements Serializable {

    private static final long serialVersionUID = 1L;
    private final List<Item> list = new ArrayList<>();

    /**
     * Metodo per aggiungere un oggetto.
     *
     * @param o
     */
    public void add(Item o) {
        if (o != null) {
            list.add(o);
        }
    }

    /**
     * Metodo per rimuovere un oggetto.
     *
     * @param o
     */
    public void remove(Item o) {
        if (o != null) {
            list.remove(o);
        }
    }

    /**
     * Metodo per cercare un oggetto.
     * @param o
     * @return 
     */
    public boolean find(Item o) {
        boolean found = false;
        if (list.contains(o))
            found = true;
        return found;
    }
    
    /**
     * Visualizzazione di un oggetto di tipo inventory.
     *
     * @return
     */
    @Override
    public String toString() {
        String stringa = "";
        if (list.isEmpty()) {
            stringa = "   Non ci sono strumenti.";
        } else {
            for (Item i : list) {
                stringa = stringa + "   -  " + i.toString() + "\n";
            }
        }
        return stringa;
    }
}
