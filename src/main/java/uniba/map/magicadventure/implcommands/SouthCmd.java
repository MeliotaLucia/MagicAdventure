package uniba.map.magicadventure.implcommands;

import java.sql.SQLException;
import uniba.map.magicadventure.database.ConnectionDB;
import uniba.map.magicadventure.types.Command;
import uniba.map.magicadventure.types.Room;
import static uniba.map.magicadventure.MagicAdventure.parser;

/**
 * Classe per la gestione del comando sud.
 */
public class SouthCmd extends Command {

    /**
     * Esecuzione del comando sud.
     *
     * @param thisRoom
     * @throws SQLException
     */
    public static void action(Room thisRoom) throws SQLException {
        String newRoom = thisRoom.getSouth();
        if (thisRoom.getName().toLowerCase().equals("sala grande")) {
            String[] out = {"Non posso andare via adesso! Devo salvare mia madre."};
            parser.output(out);
        } else {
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
}
