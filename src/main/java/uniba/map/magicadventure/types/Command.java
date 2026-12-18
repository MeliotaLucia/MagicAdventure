package uniba.map.magicadventure.types;

import java.io.Serializable;
import java.util.Arrays;
import java.util.HashSet;
import java.util.Set;

/**
 * Classe per descrivere i comandi.
 */
public class Command implements Serializable {

    private static final long serialVersionUID = 1L;
    private CommandType type;
    private String name;
    private Set<String> alias;

    /**
     * Costruttore vuoto di Command
     */
    public Command() {
    }

    /**
     * Costruttore di Command inizializzando il tipo e il nome.
     *
     * @param type
     * @param name
     */
    public Command(CommandType type, String name) {
        this.type = type;
        this.name = name;
    }

    /**
     * Getter del nome del comando.
     *
     * @return
     */
    public String getName() {
        return name;
    }

    /**
     * Getter degli alias del comando.
     *
     * @return
     */
    public Set<String> getAlias() {
        return alias;
    }

    /**
     * Setter per impostare gli alias di un comando.
     *
     * @param alias
     */
    public void setAlias(String[] alias) {
        this.alias = new HashSet<>(Arrays.asList(alias));
    }

    /**
     * Getter del tipo del comando.
     *
     * @return
     */
    public CommandType getType() {
        return type;
    }
}
