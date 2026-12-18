package uniba.map.magicadventure.characters;

import uniba.map.magicadventure.types.SpellATK;

/**
 * Classe per definire il nemico pipistrello.
 */
public class Spider extends Character implements Enemy {

    private final SpellATK ragnatelaATK = new SpellATK(1001, "ragnatela", "Attacco speciale : colpisce l'avversario con ragnatele infliggendo 40 di danno iniziali", 40);
    private final SpellATK.SpellSideATK ragnatelaSide = ragnatelaATK.new SpellSideATK(1002, "side ragnatela", "Attacco side attacco : l'attacco ragnatela continua per più turni ingliggendo 15 di danno", 15);

    /**
     * Costruttore di Spider inizializzando i suoi HP.
     *
     * @param HP
     */
    public Spider(int HP) {
        super(HP);
    }

    /**
     * Attacco normale di un ragno.
     *
     * @param a
     */
    @Override
    public void normalAttack(Actor a) {
        a.loseHP(testata);
    }

    /**
     * Attacco speciale di un ragno.
     *
     * @param a
     */
    @Override
    public void specialAttack(Actor a) {
        a.loseHP(ragnatelaATK);
    }

    /**
     * Attacco secondario di un ragno.
     *
     * @param a
     */
    @Override
    public void sideAttack(Actor a) {
        a.loseHP(ragnatelaSide);
    }

    /**
     * Getter dell'incantesimo secondario del ragno.
     *
     * @return
     */
    @Override
    public SpellATK.SpellSideATK getSideATK() {
        return this.ragnatelaSide;
    }

    /**
     * Getter dell'incantesimo speciale del ragno.
     *
     * @return
     */
    public SpellATK getRagnatelaATK() {
        return ragnatelaATK;
    }

    /**
     * Getter dell'incantesimo normale del ragno.
     *
     * @return
     */
    public SpellATK getTestata() {
        return testata;
    }
}
