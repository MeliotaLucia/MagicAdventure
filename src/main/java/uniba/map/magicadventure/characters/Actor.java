package uniba.map.magicadventure.characters;

import java.io.Serializable;

import uniba.map.magicadventure.types.SpellATK;
import uniba.map.magicadventure.datastructures.InventoryOfSpell;
import uniba.map.magicadventure.types.SpellDEF;
import uniba.map.magicadventure.types.SpellATK.SpellSideATK;

import static uniba.map.magicadventure.MagicAdventure.parser;

/**
 * Classe per definire i personaggi umani del gioco.
 */
public class Actor extends Character implements Serializable {

    private static final long serialVersionUID = 1L;
    private String name = "";
    private int HPMAX;
    private SpellATK.SpellSideATK sideAttacked = null;
    private boolean sideaAttackableSpider = true;
    private boolean sideaAttackableSnake = true;
    private InventoryOfSpell incantesimi;

    /**
     * Costruttore di Actor vuoto per la serializzazione dell'oggetto.
     */
    public Actor() {
    }

    /**
     * Costruttore di Actor con l'inizializzazione dei valori.
     *
     * @param name
     * @param HP
     * @param HPMAX
     */
    public Actor(String name, int HP, int HPMAX) {
        super(HP);
        this.incantesimi = new InventoryOfSpell();
        this.name = name;
        this.HPMAX = HPMAX;
    }

    /**
     * Getter del nome dell'actor.
     *
     * @return
     */
    public String getName() {
        return name;
    }

    /**
     * Setter del nome dell'actor.
     *
     * @param name
     */
    public void setName(String name) {
        this.name = name;
    }

    /**
     * Getter degli incantesimi posseduto.
     *
     * @return
     */
    public InventoryOfSpell getIncantesimi() {
        return this.incantesimi;
    }

    /**
     * Setter di un incantesimo di tipo attacco all'interno del grimorio.
     *
     * @param incantesimo
     */
    public void setIncantesimo(SpellATK incantesimo) {
        this.incantesimi.add(incantesimo);
    }

    /**
     * Setter di un incantesimo di tipo difesa all'interno del grimorio.
     *
     * @param incantesimo
     */
    public void setIncantesimo(SpellDEF incantesimo) {
        this.incantesimi.add(incantesimo);
    }

    /**
     * Lancio di un incantesimo di tipo attacco.
     *
     * @param c
     * @param s
     */
    public void cast(Character c, SpellATK s) {
        if (this.incantesimi.isThere(s)) {
            c.loseHP(s);
            int hpnow;
            if (c.getHP() <= 0) {
                hpnow = 0;
            } else {
                hpnow = c.getHP();
            }
            String[] out = {"HOORRAY! La vita del nemico scende a: " + hpnow};
            parser.output(out);
        } else {
            String[] out = {"Come hai scoperto questo incantesimo? Non lo hai ancora imparato!"};
            parser.output(out);
        }
    }

    /**
     * Lancio di un incantesimo di tipo difesa.
     *
     * @param s
     */
    public void cast(SpellDEF s) {
        if (incantesimi.isThere(s)) {
            if (sideAttacked != null) {
                if (s.getName().equals("svincolo 1") || s.getName().equals("antidoto 1")) {
                    sideAttacked.setcountDMG();
                    if (sideAttacked.getCountDMG() > 0) {
                        String[] out = {"Perfetto! Ora restano altri " + sideAttacked.getCountDMG() + " turni prima di poter sfuggire alla trappola!"};
                        parser.output(out);
                    } else {
                        sideAttacked = null;
                        String[] out = {"Sono sfuggito dalla trappola!"};
                        parser.output(out);
                    }
                }
            } else {
                String[] out = {"Non ho bisogno di quest'incantesimo ora! Non c'è niente che mi sta danneggiando..."};
                parser.output(out);
            }
        } else {
            String[] out = {"Come hai scoperto questo incantesimo? Non lo hai ancora imparato!"};
            parser.output(out);
        }
    }

    /**
     * Aumento HP dell'actor.
     */
    public void healHP() {
        if (getHP() + 50 <= this.HPMAX) {
            setHP(getHP() + 50);
        } else {
            setHP(HPMAX);
        }
    }

    /**
     * Aumento HP massimi dell'actor.
     */
    public void increaseHP() {
        this.HPMAX = this.HPMAX + 200;
        setHP(HPMAX);
    }

    /**
     * Getter di HP massimi.
     *
     * @return
     */
    public int getHPMAX() {
        return HPMAX;
    }

    /**
     * Getter per sapere se l'actor è colpito da un incantesimo secondario.
     *
     * @return
     */
    public SpellSideATK isSideAttacked() {
        return sideAttacked;
    }

    /**
     * Setter per definire se l'actor è colpito da un incantesimo secondario.
     *
     * @param sideAttacked
     */
    public void setSideAttacked(SpellSideATK sideAttacked) {
        this.sideAttacked = sideAttacked;
    }

    /**
     * Getter per sapere se l'actor può essere colpito da un nemico di tipo
     * ragno.
     *
     * @return
     */
    public boolean isSideaAttackableSpider() {
        return sideaAttackableSpider;
    }

    /**
     * Setter per definire se l'actor può essere colpito da un nemico di tipo
     * ragno.
     *
     * @param sideaAttackableSpider
     */
    public void setSideaAttackableSpider(boolean sideaAttackableSpider) {
        this.sideaAttackableSpider = sideaAttackableSpider;
    }

    /**
     * Getter per sapere se l'actor può essere colpito da un nemico di tipo
     * serpente.
     *
     * @return
     */
    public boolean isSideaAttackableSnake() {
        return sideaAttackableSnake;
    }

    /**
     * Setter per definire se l'actor può essere colpito da un nemico di tipo
     * serpente.
     *
     * @param sideaAttackableSnake
     */
    public void setSideaAttackableSnake(boolean sideaAttackableSnake) {
        this.sideaAttackableSnake = sideaAttackableSnake;
    }
}
