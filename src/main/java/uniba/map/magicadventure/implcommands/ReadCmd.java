package uniba.map.magicadventure.implcommands;

import java.sql.SQLException;
import uniba.map.magicadventure.database.ConnectionDB;
import uniba.map.magicadventure.types.Command;
import uniba.map.magicadventure.datastructures.Inventory;
import uniba.map.magicadventure.datastructures.InventoryOfSpell;
import uniba.map.magicadventure.types.Item;
import uniba.map.magicadventure.types.Room;
import uniba.map.magicadventure.types.SpellATK;
import uniba.map.magicadventure.types.SpellDEF;

import static uniba.map.magicadventure.MagicAdventure.engine;
import static uniba.map.magicadventure.MagicAdventure.parser;

/**
 * Classe per la gestione del comando read.
 */
public class ReadCmd extends Command {

    /**
     * Esecuzione del comando read.
     *
     * @param item
     * @param r
     * @param myInvSpell
     * @param myInv
     * @throws SQLException
     */
    public static void action(String item, Room r, InventoryOfSpell myInvSpell, Inventory myInv) throws SQLException {
        Item i = ConnectionDB.selectItem(item);
        if (i != null) {
            if (i.isReadable()) {
                if (myInv.find(i)) {
                    int id = ConnectionDB.selectSpellPage(i.getId(), r.getId());
                    SpellATK sATK = ConnectionDB.selectSpellATK(id);
                    if (sATK == null) {
                        SpellDEF sDEF = ConnectionDB.selectSpellDEF(id);
                        myInvSpell.add(sDEF);
                        String[] out = {"Ho imparato " + sDEF.getName() + "!\n" + sDEF.getDescription()};
                        ConnectionDB.setPageRead(i.getId(), r.getId());
                        if (sDEF.getName().equals("svincolo 2")) {
                            engine.getHero().setSideaAttackableSpider(false);
                        }
                        if (sDEF.getName().equals("antidoto 2")) {
                            engine.getHero().setSideaAttackableSnake(false);
                        }
                        parser.output(out);
                    } else {
                        myInvSpell.add(sATK);
                        String[] out = {"Ho imparato " + sATK.getName() + "!\n" + sATK.getDescription()};
                        ConnectionDB.setPageRead(i.getId(), r.getId());
                        parser.output(out);
                    }
                    myInv.remove(i);
                } else {
                    String[] out = {"Non ho niente da leggere nel mio inventario"};
                    parser.output(out);
                }
            } else {
                String[] out = {"Non posso leggere " + i.getName()};
                parser.output(out);
            }
        } else {
            String[] out = {"Non c'è niente da leggere..."};
            parser.output(out);
        }
    }
}
