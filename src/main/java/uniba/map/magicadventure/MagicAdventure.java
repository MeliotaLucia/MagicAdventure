package uniba.map.magicadventure;

import java.sql.SQLException;
import uniba.map.magicadventure.database.ConnectionDB;
import uniba.map.magicadventure.dynamics.Engine;
import uniba.map.magicadventure.parser.Parser;
import uniba.map.magicadventure.swing.MagicAdventureSwing;

/**
 * Classe main principale del gioco.
 *
 * @author Meliota Lucia and Stanco Raffaele
 */
public class MagicAdventure {

    public static MagicAdventureSwing mas = new MagicAdventureSwing();
    public static Engine engine = new Engine();
    public static Parser parser = new Parser();

    /**
     * Main eseguito.
     *
     * @param args
     * @throws SQLException
     */
    public static void main(String[] args) throws SQLException {
        ConnectionDB connection = new ConnectionDB();
        engine.setFirstSpells();
        mas.swingAction();
    }
}
