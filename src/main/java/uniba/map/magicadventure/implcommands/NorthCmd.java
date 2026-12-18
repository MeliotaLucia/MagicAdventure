package uniba.map.magicadventure.implcommands;

import java.sql.SQLException;
import uniba.map.magicadventure.database.ConnectionDB;
import static uniba.map.magicadventure.MagicAdventure.engine;
import uniba.map.magicadventure.types.Command;
import uniba.map.magicadventure.types.Room;
import static uniba.map.magicadventure.MagicAdventure.parser;
import uniba.map.magicadventure.swing.Movement;

/**
 * Classe per la gestione del comando nord.
 */
public class NorthCmd extends Command {

    /**
     * Esecuzione del comando nord.
     *
     * @param thisRoom
     * @throws SQLException
     */
    public static void action(Room thisRoom) throws SQLException {
        String newRoom = thisRoom.getNorth();
        if (newRoom != null) {
            thisRoom = ConnectionDB.selectRoom(newRoom);
            String mname = thisRoom.getName();
            mname = mname.toLowerCase();

            switch (mname) {
                case "segrete":
                    if (!engine.isRiddleOneSolved()) {
                        new Movement().new CaricamentoFirstRiddle().start();
                    } else {
                        parser.direction(mname);
                    }
                    break;
                case "sala del tesoro":
                    if (engine.isSalaTronoLocked()) {
                        if (engine.getMyInv().find(ConnectionDB.selectItem("chiave"))) {
                            String[] out = {"<<Per andare avanti serve una chiave... Chissà se questa chiave fa al caso nostro.>>\nIn quello stesso istante, la chiave è volata via dalla mia mano, andando a infilarsi nella serratura. Mi avvicino e provo a girarla.\nVa alla perfezione, possiamo proseguire!"};
                            parser.output(out);
                            engine.setSalaTronoLocked(false);
                            new Movement().new CaricamentoSalaTesoroChiusa().start();
                        } else {
                            String[] out = {"Per andare avanti serve una chiave... Dove può essere?"};
                            parser.output(out);
                        }
                    } else {
                        parser.direction(mname);
                    }
                    break;
                default:
                    parser.direction(mname);
                    break;
            }
        } else {
            String[] out = {"Non c'è nessuna porta lì, non puoi attraversare i muri!"};
            parser.output(out);
        }
    }
}
