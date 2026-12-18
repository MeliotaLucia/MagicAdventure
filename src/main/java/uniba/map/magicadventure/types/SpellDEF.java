package uniba.map.magicadventure.types;

import java.io.Serializable;

/**
 * Classe per la descrizione di incantesimi di difesa.
 */
public class SpellDEF extends Spell implements Serializable {

    private static final long serialVersionUID = 1L;
    private boolean hasALife = false;
    private int life; //vita della barriera

    /**
     * Costruttore di SpellDEF
     *
     * @param id
     * @param name
     * @param description
     * @param hasALife
     * @param life
     */
    public SpellDEF(int id, String name, String description, boolean hasALife, int life) {
        super(id, name, description);
        this.hasALife = hasALife;
        this.life = life;
    }

    /**
     * Getter per sapere se l'incantesimo di difesa ha una vita, come la
     * barriera.
     *
     * @return
     */
    public boolean HasALife() {
        return hasALife;
    }

    /**
     * Setter per impostare se l'incantesimo di difesa ha una vita.
     *
     * @param hasALife
     */
    public void setHasALife(boolean hasALife) {
        this.hasALife = hasALife;
    }

    /**
     * Getter della vita dell'incantesimo.
     *
     * @return
     */
    public int getLife() {
        return life;
    }

    /**
     * Setter della vita dell'incantesimo.
     *
     * @param life
     */
    public void setLife(int life) {
        this.life = life;
    }

    /**
     * Visualizzazione dell'incantesimo di difesa.
     *
     * @return
     */
    @Override
    public String toString() {
        return super.getName() + " : " + super.getDescription();
    }
}
