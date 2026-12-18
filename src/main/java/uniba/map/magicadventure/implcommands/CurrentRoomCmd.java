package uniba.map.magicadventure.implcommands;

import static uniba.map.magicadventure.MagicAdventure.engine;
import static uniba.map.magicadventure.MagicAdventure.parser;
import uniba.map.magicadventure.types.Command;

/**
 * Classe per la gestione del comando currentroom.
 */
public class CurrentRoomCmd extends Command {

    /**
     * Esecuzione comando currentroom.
     */
    public static void action() {
        String[] out = {"Mi trovo in " + engine.getThisRoom().getName()};
        parser.output(out);
    }
}
