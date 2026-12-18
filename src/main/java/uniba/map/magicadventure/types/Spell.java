package uniba.map.magicadventure.types;

import java.io.Serializable;
import java.util.Objects;

/**
 * Classe astratta per la descrizione degli incantesimi.
 */
public abstract class Spell implements Serializable {

    private static final long serialVersionUID = 1L;
    private final int id;
    private final String name;
    private final String description;

    /**
     * Costruttore di Spell inizializzando id, nome e descrizione.
     *
     * @param id
     * @param name
     * @param description
     */
    public Spell(int id, String name, String description) {
        this.id = id;
        this.name = name;
        this.description = description;
    }

    /**
     * Getter dell'id.
     *
     * @return
     */
    public int getId() {
        return id;
    }

    /**
     * Getter del nome.
     *
     * @return
     */
    public String getName() {
        return name;
    }

    /**
     * Getter della descrizione.
     *
     * @return
     */
    public String getDescription() {
        return description;
    }

    /**
     * HashCode generato per il metodo equals.
     *
     * @return
     */
    @Override
    public int hashCode() {
        int hash = 7;
        hash = 79 * hash + Objects.hashCode(this.name);
        return hash;
    }

    /**
     * Metodo usato per comparare due oggetti di tipo Spell.
     *
     * @param obj
     * @return
     */
    @Override
    public boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (obj == null) {
            return false;
        }
        if (getClass() != obj.getClass()) {
            return false;
        }
        final Spell other = (Spell) obj;
        return Objects.equals(this.name, other.name);
    }
}
