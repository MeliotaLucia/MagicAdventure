package uniba.map.magicadventure.characters;

import java.io.Serializable;
import uniba.map.magicadventure.types.SpellATK;

/**
 * Classe astratta per la descrizione dei personaggi del gioco.
 */
public abstract class Character implements Serializable {

    private static final long serialVersionUID = 1L;
    private int HP;

    /**
     * Costruttore vuoto di Character.
     */
    public Character() {
    }

    /**
     * Costruttore di Character inizializzando i suoi HP.
     *
     * @param HP
     */
    public Character(int HP) {
        this.HP = HP;
    }

    /**
     * Getter degli hp del personaggio.
     *
     * @return
     */
    public int getHP() {
        return HP;
    }

    /**
     * Setter degli hp del personaggio.
     *
     * @param HP
     */
    public void setHP(int HP) {
        this.HP = HP;
    }

    /**
     * Metodo per perdere hp in base all'attacco di un incantesimo.
     *
     * @param s
     */
    public void loseHP(SpellATK s) {
        if (getHP() - s.getDamage() <= 0) {
            setHP(0);
        } else {
            setHP(getHP() - s.getDamage());
        }
    }
}
