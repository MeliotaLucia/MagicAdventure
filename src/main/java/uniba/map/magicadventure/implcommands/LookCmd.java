package uniba.map.magicadventure.implcommands;

import static uniba.map.magicadventure.MagicAdventure.parser;
import uniba.map.magicadventure.types.Command;
import uniba.map.magicadventure.types.Room;

/**
 * Classe per la gestione del comando look.
 */
public class LookCmd extends Command {

    /**
     * Esecuzione del comando lookat
     *
     * @param thisRoom
     */
    public static void action(Room thisRoom) {
        String[] out = {thisRoom.getDescriptionLook()};
        parser.output(out);
    }
}
