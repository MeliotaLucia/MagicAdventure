package uniba.map.magicadventure.types;

import java.io.Serializable;

/**
 * Classe per la descrizione di incantesimo d'attacco.
 */
public class SpellATK extends Spell implements Serializable {

    private static final long serialVersionUID = 1L;
    private int damage;

    /**
     * Costruttore del SpellATK.
     *
     * @param id
     * @param name
     * @param description
     * @param damage
     */
    public SpellATK(int id, String name, String description, int damage) {
        super(id, name, description);
        this.damage = damage;
    }

    /**
     * Getter del danno che può procurare.
     *
     * @return
     */
    public int getDamage() {
        return damage;
    }

    /**
     * Setter del danno che può procurare.
     *
     * @param damage
     */
    public void setDamage(int damage) {
        this.damage = damage;
    }

    /**
     * Visualizzazione degli incantesimi d'attacco.
     *
     * @return
     */
    @Override
    public String toString() {
        return super.getName() + " : " + super.getDescription() + " [ATK: " + damage + ']';
    }

    /**
     * Sottoclasse per la descrizione degli attacchi secondari.
     */
    public class SpellSideATK extends SpellATK {

        private int countDMG = 2;

        /**
         * Costruttore di SpellSideATK.
         *
         * @param id
         * @param name
         * @param description
         * @param damage
         */
        public SpellSideATK(int id, String name, String description, int damage) {
            super(id, name, description, damage);
        }

        /**
         * Getter del contatore dei danni.
         *
         * @return
         */
        public int getCountDMG() {
            return countDMG;
        }

        /**
         * Setter del contatore dei danni a se stesso meno uno.
         */
        public void setcountDMG() {
            countDMG = countDMG - 1;
        }

        /**
         * Metodo per ripristinare il contatore dei danni.
         */
        public void resetCountDMG() {
            countDMG = 2;
        }

        /**
         * Visualizzazione dell'incantesimo secondario
         *
         * @return
         */
        @Override
        public String toString() {
            return super.getName() + " : " + super.getDescription() + " [ATK a turno: " + damage + ']';
        }
    }
}
