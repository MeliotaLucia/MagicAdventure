package uniba.map.magicadventure.implcommands;

import java.io.File;
import java.io.FileInputStream;
import java.io.IOException;
import java.io.ObjectInputStream;
import java.io.Serializable;
import java.sql.SQLException;
import java.util.List;
import javax.swing.JOptionPane;

import uniba.map.magicadventure.database.ConnectionDB;
import uniba.map.magicadventure.database.ItemsinaRoom;
import uniba.map.magicadventure.dynamics.Engine;
import uniba.map.magicadventure.swing.MagicAdventureSwing;
import uniba.map.magicadventure.swing.Movement;
import uniba.map.magicadventure.types.Command;
import uniba.map.magicadventure.types.Room;

import static uniba.map.magicadventure.MagicAdventure.engine;
import static uniba.map.magicadventure.MagicAdventure.mas;

/**
 * Classe per la gestione del caricamento di una partita.
 */
public class LoadCmd extends Command implements Serializable {

    private static final long serialVersionUID = 1L;
    /**
     * Esecuzione del caricamento.
     */
    public static void action() {
        File file = new File("src/main/resources/GameState.dat");
        if (file.length() > 0) {
            try {
                FileInputStream fileIn = new FileInputStream(file);
                ObjectInputStream in = new ObjectInputStream(fileIn);
                Engine engin = (Engine) in.readObject();
                MagicAdventureSwing swing = (MagicAdventureSwing) in.readObject();
                List<ItemsinaRoom> item = (List<ItemsinaRoom>) in.readObject();
                List<Room> room = (List<Room>) in.readObject();
                engine = engin;
                swing.setTheGame(mas.getFrame());
                mas = swing;
                ConnectionDB.loadDB(item, room);
                new Movement().new CaricamentoLoad().start();
            } catch (IOException | ClassNotFoundException | SQLException i) {
                JOptionPane.showMessageDialog(mas.getFrame(), "Errore", "Alert", JOptionPane.ERROR_MESSAGE);
            }
        } else {
            JOptionPane.showMessageDialog(mas.getFrame(), "Il file di salvataggio è vuoto!", "Errore", JOptionPane.ERROR_MESSAGE);
        }
    }
}
