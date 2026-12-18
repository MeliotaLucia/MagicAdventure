package uniba.map.magicadventure.implcommands;

import uniba.map.magicadventure.types.Command;
import java.awt.Container;
import javax.swing.JOptionPane;
import static uniba.map.magicadventure.MagicAdventure.engine;
import static uniba.map.magicadventure.MagicAdventure.mas;

/**
 * Classe per la gestione del comando end.
 */
public class EndCmd extends Command {

    /**
     * Esecuzione del comando end.
     *
     * @throws InterruptedException
     */
    public void action() throws InterruptedException {
        Container conEndCmd = new Container();
        mas.setIsHero(false);
        mas.setIsOther(false);
        String[] out = {"Eravamo così vicini..."};
        mas.setInputBar(conEndCmd, out, mas.setHeroCenter("src/main/resources/Images/hero.png"), null, 1, 0, false);
        mas.setIsHero(true);
        conEndCmd.add(mas.getPanelCorrente());
        mas.getFrame().setContentPane(conEndCmd);
        mas.getFrame().setVisible(true);
        new returnStartPage().start();
    }

    /**
     * Thread per il rimando al menu iniziale.
     */
    public class returnStartPage extends Thread {

        /**
         * Esecuzione del thread.
         */
        @Override
        public void run() {
            try {
                Thread.sleep(2000);
            } catch (InterruptedException ex) {
                JOptionPane.showMessageDialog(mas.getFrame(), "Errore nell'attesa", "Alert", JOptionPane.ERROR_MESSAGE);
            }
            engine.reStart();
            mas.startPage();
        }
    }
}
