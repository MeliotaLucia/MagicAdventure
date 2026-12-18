package uniba.map.magicadventure.characters;

import uniba.map.magicadventure.types.SpellATK;
import uniba.map.magicadventure.types.SpellATK.SpellSideATK;

/**
 * Interfaccia per definire il funzionamento dei nemici.
 */
public interface Enemy {

    /**
     * Costante di attacco normale comune ad ogni nemico.
     */
    static final SpellATK testata = new SpellATK(1000, "testata", "Attacco base : colpisce l'avversario con una testata infliggendo 20 di danno", 20);

    /**
     * Dichiarazione del metodo per l'attacco normale dei nemici.
     *
     * @param a
     */
    void normalAttack(Actor a);

    /**
     * Dichiarazione del metodo per l'attacco speciale dei nemici.
     *
     * @param a
     */
    void specialAttack(Actor a);

    /**
     * Dichiarazione del metodo per l'attacco secondario dei nemici.
     *
     * @param a
     */
    void sideAttack(Actor a);

    /**
     * Dichiarazione del metodo getter per ricavare l'attacco secondario dei
     * nemici.
     *
     * @return
     */
    SpellSideATK getSideATK();
}
