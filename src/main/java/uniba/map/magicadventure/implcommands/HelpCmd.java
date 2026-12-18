package uniba.map.magicadventure.implcommands;

import static uniba.map.magicadventure.MagicAdventure.parser;
import uniba.map.magicadventure.types.Command;

/**
 * Classe per la gestione del comando help.
 */
public class HelpCmd extends Command {

    /**
     * Esecuzione del comando help.
     */
    public static void action() {
        String[] out = {"NORTH, SOUTH, WEST, EAST: per muoversi nelle varie stanze                  "
            + "    GRIMOIRE: mostra i tuoi incantesimi"
            + "\nINVENTORY: mostra l'inventario        "
            + "\t                                     PICK + ITEM: per prendere un oggetto"
            + "\nLOOK + ROOM: per osservare nel dettaglio una stanza     "
            + "\t     CAST + SPELL: per lanciare un incantesimo"
            + "\nHP: mostra quanti HP hai            "
            + "\t                                           READ + ITEM: per leggere una pagina di incantesimi"
            + "\nSTANZA: per ricordare in che stanza mi trovo           "
            + "\t              DRINK + ITEM: per bere pozioni e simili"
            + "\nI comandi possono anche essere scritti in italiano!"};
        parser.output(out);
    }
}
