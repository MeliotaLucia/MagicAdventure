package uniba.map.magicadventure.implcommands;

import java.sql.SQLException;

import uniba.map.magicadventure.database.ConnectionDB;
import uniba.map.magicadventure.types.Command;
import uniba.map.magicadventure.datastructures.Inventory;
import uniba.map.magicadventure.types.Item;
import uniba.map.magicadventure.types.Room;

import static uniba.map.magicadventure.MagicAdventure.parser;

/**
 * Classe per la gestione del comando pick.
 */
public class PickCmd extends Command {

    /**
     * Esecuzione del comando pickup.
     *
     * @param item
     * @param r
     * @param myInv
     * @throws SQLException
     */
    public static void action(String item, Room r, Inventory myInv) throws SQLException {
        Item i = ConnectionDB.selectItem(item);
        if (i != null) {
            if (i.isPickupable()) {
                if (r.getItems().contains(i.getName())) {
                    String output;
                    if (!ConnectionDB.isPickedUp(i.getId(), r.getId())) {
                        myInv.add(i);
                        ConnectionDB.setItemPickedUp(i.getId(), r.getId());
                        output = i.getName() + " aggiunto al tuo inventario!";
                    } else {
                        output = "Questo oggetto l'ho già raccolto!";
                    }
                    String[] out = {output};
                    parser.output(out);
                } else {
                    String[] out = {"Non trovo quest'oggetto in questa stanza..."};
                    parser.output(out);
                }
            } else {
                String[] out = {"Non posso raccogliere " + i.getName()};
                parser.output(out);
            }
        } else {
            String[] out = {"Posso raccogliere solo oggetti..."};
            parser.output(out);
        }
    }
}
