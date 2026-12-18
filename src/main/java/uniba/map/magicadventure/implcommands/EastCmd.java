package uniba.map.magicadventure.implcommands;

import java.sql.SQLException;
import uniba.map.magicadventure.database.ConnectionDB;
import static uniba.map.magicadventure.MagicAdventure.parser;
import uniba.map.magicadventure.types.Command;
import uniba.map.magicadventure.types.Room;

/**
 * Classe per la gestione del comando est.
 */
public class EastCmd extends Command {

    /**
     * Esecuzione del comando est.
     *
     * @param thisRoom
     * @throws SQLException
     */
    public static void action(Room thisRoom) throws SQLException {
        String newRoom = thisRoom.getEast();
        if (newRoom != null) {
            thisRoom = ConnectionDB.selectRoom(newRoom);
            String mname = thisRoom.getName();
            mname = mname.toLowerCase();

            parser.direction(mname);
        } else {
            String[] out = {"Non c'è nessuna porta lì, non puoi attraversare i muri!"};
            parser.output(out);
        }
    }
}
