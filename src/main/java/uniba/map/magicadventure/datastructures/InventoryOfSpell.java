package uniba.map.magicadventure.datastructures;

import java.io.Serializable;
import java.util.ArrayList;
import java.util.List;
import uniba.map.magicadventure.types.SpellATK;
import uniba.map.magicadventure.types.SpellDEF;

/**
 * Classe per la descrizione del grimorio.
 */
public class InventoryOfSpell implements Serializable {

    private static final long serialVersionUID = 1L;
    private final List<SpellDEF> spellsDEF = new ArrayList<>();
    private final List<SpellATK> spellsATK = new ArrayList<>();

    /**
     * Metodo per aggiungere un incantesimo d'attacco.
     *
     * @param o
     */
    public void add(SpellATK o) {
        spellsATK.add(o);
    }

    /**
     * Metodo per aggiungere un incantesimo di difesa.
     *
     * @param o
     */
    public void add(SpellDEF o) {
        spellsDEF.add(o);
    }

    /**
     * Metodo per sapere se è presente un incantesimo di attacco nel grimorio.
     *
     * @param spell
     * @return
     */
    public boolean isThere(SpellATK spell) {
        boolean isThere = false;
        for (SpellATK s : spellsATK) {
            if (spell.equals(s)) {
                isThere = true;
            }
        }
        return isThere;
    }

    /**
     * Metodo per sapere se è presente un incantesimo di difesa nel grimorio.
     *
     * @param spell
     * @return
     */
    public boolean isThere(SpellDEF spell) {
        boolean isThere = false;
        for (SpellDEF s : spellsDEF) {
            if (spell.equals(s)) {
                isThere = true;
            }
        }
        return isThere;
    }
    
    public boolean isEmpty() {
        boolean empty = false;
        if (spellsATK.isEmpty() && spellsDEF.isEmpty())
            empty = true;
        return empty;
    }

    /**
     * Visualizzazione di tutti gli incantesimi.
     *
     * @return
     */
    @Override
    public String toString() {
        String stringa = "";
        if (spellsATK.isEmpty() && spellsDEF.isEmpty()) {
            stringa = "   Non hai imparato alcun incantesimo.";
        } else {
            for (SpellATK i : spellsATK) {
                stringa = stringa + "   -  " + i.toString() + "\n";
            }
            for (SpellDEF i : spellsDEF) {
                stringa = stringa + "   -  " + i.toString() + "\n";
            }
        }
        return stringa;
    }
}
