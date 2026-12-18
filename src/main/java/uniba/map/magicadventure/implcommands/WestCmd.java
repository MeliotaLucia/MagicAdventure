package uniba.map.magicadventure.implcommands;

import java.sql.SQLException;
import uniba.map.magicadventure.database.ConnectionDB;
import uniba.map.magicadventure.swing.Movement;
import uniba.map.magicadventure.types.Command;
import uniba.map.magicadventure.types.Room;

import static uniba.map.magicadventure.MagicAdventure.engine;
import static uniba.map.magicadventure.MagicAdventure.parser;

/**
 * Classe per la gestione del comando ovest.
 */
public class WestCmd extends Command {

    /**
     * Esecuzione del comando ovest.
     *
     * @param thisRoom
     * @throws SQLException
     */
    public static void action(Room thisRoom) throws SQLException {
        String newRoom = thisRoom.getWest();
        if (newRoom != null) {
            thisRoom = ConnectionDB.selectRoom(newRoom);
            String mname = thisRoom.getName();
            mname = mname.toLowerCase();

            if (mname.equals("segrete")) {
                if (!engine.isRiddleTwoSolved()) {
                    new Movement().new CaricamentoSecondRiddle().start();
                } else {
                    parser.direction(mname);
                }
            } else {
                parser.direction(mname);
            }
        } else {
            String[] out = {"Non c'è nessuna porta lì, non puoi attraversare i muri!"};
            parser.output(out);
        }
    }
}
