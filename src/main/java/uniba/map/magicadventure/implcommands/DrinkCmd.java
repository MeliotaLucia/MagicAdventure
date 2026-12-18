package uniba.map.magicadventure.implcommands;

import java.sql.SQLException;
import uniba.map.magicadventure.database.ConnectionDB;
import uniba.map.magicadventure.types.Command;
import uniba.map.magicadventure.datastructures.Inventory;
import uniba.map.magicadventure.types.Item;
import static uniba.map.magicadventure.MagicAdventure.engine;
import static uniba.map.magicadventure.MagicAdventure.parser;

/**
 * Classe per la gestione del comando drink.
 */
public class DrinkCmd extends Command {

    /**
     * Esecuzione del comando drink.
     *
     * @param item
     * @param myInv
     * @throws SQLException
     */
    public static void action(String item, Inventory myInv) throws SQLException {
        Item i = ConnectionDB.selectItem(item);
        if (i != null) {
            if (myInv.find(i)) {
                if (i.isDrinkable()) {
                    if (i.getName().equals("pozione")) {
                        int oldHP = engine.getHero().getHP();
                        engine.getHero().healHP();
                        String[] out = {"HP acquisiti: " + (engine.getHero().getHP() - oldHP)};
                        parser.output(out);
                    }
                    if (i.getName().equals("elisir della forza")) {
                        engine.getHero().increaseHP();
                        String[] out = {"Level UP! Ora posseggo " + engine.getHero().getHPMAX() + " punti vita"};
                        parser.output(out);
                    }
                    myInv.remove(i);
                } else {
                    String[] out = {"Non posso bere " + i.getName()};
                    parser.output(out);
                }
            } else {
                String[] out = {"Non posseggo quest'oggetto"};
                parser.output(out);
            }
        } else {
            String[] out = {"Non c'è niente da bere..."};
            parser.output(out);
        }
    }
}
