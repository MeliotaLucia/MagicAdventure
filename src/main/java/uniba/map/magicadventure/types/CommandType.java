package uniba.map.magicadventure.types;

import java.io.Serializable;

/**
 * Tipo enumerativo per i tipi dei comandi.
 */
public enum CommandType implements Serializable {

    /**
     * Uscita del gioco.
     */
    END,
    /**
     * Visualizzazione inventario.
     */
    INVENTORY,
    /**
     * Visualizzazione del grimorio.
     */
    GRIMOIRE,
    /**
     * Andare a nord di una stanza.
     */
    NORTH,
    /**
     * Andare a sud di una stanza.
     */
    SOUTH,
    /**
     * Andare a ovest di una stanza.
     */
    WEST,
    /**
     * Andare a est di una stanza.
     */
    EAST,
    /**
     * Esaminare una stanza.
     */
    LOOK,
    /**
     * Prendere un oggetto.
     */
    PICK,
    /**
     * Visualizzazione degli HP.
     */
    SHOWHP,
    /**
     * Lancio di un incantesimo.
     */
    CAST,
    /**
     * Bere un oggetto (pozione/elisir).
     */
    DRINK,
    /**
     * Lettura di un oggetto (pagina).
     */
    READ,
    /**
     * Salvataggio del gioco.
     */
    SAVE,
    /**
     * Caricamento del gioco.
     */
    LOAD,
    /**
     * Visualizzazione di tutti i comandi.
     */
    HELP,
    /**
     * Visualizzazione della stanza corretnte.
     */
    CURRENTROOM,
    /**
     * Visualizzazione del testo dell'indovinello.
     */
    REREAD
}
