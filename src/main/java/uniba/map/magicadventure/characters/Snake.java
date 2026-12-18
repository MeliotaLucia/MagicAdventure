package uniba.map.magicadventure.characters;

import uniba.map.magicadventure.types.SpellATK;

/**
 * Classe per definire il nemico serpente.
 */
public class Snake extends Character implements Enemy {

    private final SpellATK morsoVelenosoATK = new SpellATK(1003, "morso velenoso", "Attacco speciale : colpisce l'avversario con un morso avvelenandolo e infliggendo 40 di danno iniziali", 40);
    private final SpellATK.SpellSideATK morsoVelenosoSide = morsoVelenosoATK.new SpellSideATK(1004, "side morso velenoso", "Attacco side attacco : l'attacco morso velenoso continua per più turni ingliggendo 20 di danno", 20);

    /**
     * Costruttore di Snake inizializzando i suoi HP.
     *
     * @param HP
     */
    public Snake(int HP) {
        super(HP);
    }

    /**
     * Attacco normale di un serpente.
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
        a.loseHP(morsoVelenosoATK);
    }

    /**
     * Attacco secondario di un serpente.
     *
     * @param a
     */
    @Override
    public void sideAttack(Actor a) {
        a.loseHP(morsoVelenosoSide);
    }

    /**
     * Getter dell'incantesimo secondario del serpente.
     *
     * @return
     */
    @Override
    public SpellATK.SpellSideATK getSideATK() {
        return this.morsoVelenosoSide;
    }

    /**
     * Getter dell'incantesimo speciale del serpente.
     *
     * @return
     */
    public SpellATK getMorsoVelenosoATK() {
        return morsoVelenosoATK;
    }

    /**
     * Getter dell'incantesimo normale del serpente.
     *
     * @return
     */
    public SpellATK getTestata() {
        return testata;
    }
}
