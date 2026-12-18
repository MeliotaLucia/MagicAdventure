package uniba.map.magicadventure.characters;

import uniba.map.magicadventure.types.SpellATK;

/**
 * Classe per definire il nemico pipistrello.
 */
public class Bat extends Character implements Enemy {

    private final SpellATK ruggitoATK = new SpellATK(1005, "ruggito", "Attacco speciale : colpisce l'avversario emettendo un ruggito che infligge 40 di danno iniziali", 40);
    private final SpellATK.SpellSideATK ruggitoSide = ruggitoATK.new SpellSideATK(1006, "side ruggito", "Attacco side attacco : l'attacco ruggito continua per più turni stordendo l'avversario e non permettendogli di lanciare incantesimi", 5);

    /**
     * Costruttore di Bat inizializzando i suoi HP.
     *
     * @param HP
     */
    public Bat(int HP) {
        super(HP);
    }

    /**
     * Attacco normale di un pipistrello.
     *
     * @param a
     */
    @Override
    public void normalAttack(Actor a) {
        a.loseHP(testata);
    }

    /**
     * Attacco speciale di un pipistrello.
     *
     * @param a
     */
    @Override
    public void specialAttack(Actor a) {
        a.loseHP(ruggitoATK);
    }

    /**
     * Attacco secondario di un pipistrello.
     *
     * @param a
     */
    @Override
    public void sideAttack(Actor a) {
        a.loseHP(ruggitoSide);
    }

    /**
     * Getter dell'incantesimo secondario del pipistrello.
     *
     * @return
     */
    @Override
    public SpellATK.SpellSideATK getSideATK() {
        return this.ruggitoSide;
    }

    /**
     * Getter dell'incantesimo speciale del pipistrello.
     *
     * @return
     */
    public SpellATK getRuggitoATK() {
        return ruggitoATK;
    }

    /**
     * Getter dell'incantesimo normale del pipistrello.
     *
     * @return
     */
    public SpellATK getTestata() {
        return testata;
    }
}
