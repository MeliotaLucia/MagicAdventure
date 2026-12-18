package uniba.map.magicadventure.implcommands;

import java.io.FileOutputStream;
import java.io.IOException;
import java.io.ObjectOutputStream;
import java.io.Serializable;
import java.sql.SQLException;
import javax.swing.JOptionPane;

import static uniba.map.magicadventure.MagicAdventure.mas;
import uniba.map.magicadventure.database.ConnectionDB;
import uniba.map.magicadventure.dynamics.Engine;
import uniba.map.magicadventure.swing.MagicAdventureSwing;
import uniba.map.magicadventure.types.Command;

/**
 * Classe per la gestione del salvataggio del gioco.
 */
public class SaveCmd extends Command implements Serializable {

    private static final long serialVersionUID = 1L;
    /**
     * Esecuzione del salvataggio del gioco.
     *
     * @param engine
     * @param swing
     */
    public static void action(Engine engine, MagicAdventureSwing swing) {
        try {
            FileOutputStream fileOut = new FileOutputStream("src/main/resources/GameState.dat");
            ObjectOutputStream out = new ObjectOutputStream(fileOut);
            JOptionPane.showMessageDialog(mas.getFrame(), "Salvataggio completato!", "Save", JOptionPane.INFORMATION_MESSAGE);
            out.writeObject(engine);
            out.writeObject(swing);
            out.writeObject(ConnectionDB.selectItemsinaRoom());
            out.writeObject(ConnectionDB.selectRoomAll());
        } catch (IOException | SQLException i) {
            JOptionPane.showMessageDialog(mas.getFrame(), "Errore nel salvataggio", "Alert", JOptionPane.ERROR_MESSAGE);
        }
    }
}
