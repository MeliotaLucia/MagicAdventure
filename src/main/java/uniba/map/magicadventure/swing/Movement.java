package uniba.map.magicadventure.swing;

import java.awt.Color;
import java.awt.Container;
import java.sql.SQLException;
import javax.swing.BorderFactory;
import javax.swing.JOptionPane;
import javax.swing.JPanel;
import javax.swing.JProgressBar;
import javax.swing.border.Border;
import static uniba.map.magicadventure.MagicAdventure.engine;
import static uniba.map.magicadventure.MagicAdventure.mas;

/**
 * Classe che contiene i thread di caricamento per il movimento fra le varie
 * stanze.
 */
public class Movement {

    JProgressBar bar = new JProgressBar();

    /**
     * Metodo per la gestione grafica del caricamento.
     */
    public void caricamentoPage() {
        try {
            Container conCarica = new Container();
            JPanel caricaPanel = mas.initPanel("src/main/resources/Images/loading.png");
            bar.setBounds(350, 550, 400, 25);
            bar.setStringPainted(true);
            conCarica.add(bar);
            conCarica.add(caricaPanel);
            mas.getFrame().getContentPane().removeAll();
            mas.getFrame().setContentPane(conCarica);
            mas.getFrame().setVisible(true);
            int i = 0;
            while (i <= 100) {
                bar.setValue(i);
                i = i + 5;
                Thread.sleep(100);
            }
        } catch (InterruptedException ex) {
            JOptionPane.showMessageDialog(mas.getFrame(), "Errore nell'attesa", "Alert", JOptionPane.ERROR_MESSAGE);
        }

    }

    /**
     * Thread caricamento per andare verso la sala grande dopo l'intruduzione.
     */
    public class CaricamentoInizio extends Thread {

        /**
         * Esecuzione del thread.
         */
        @Override
        public void run() {
            try {
                JProgressBar bar = new JProgressBar();
                bar.setBounds(130, 535, 840, 30);
                bar.setStringPainted(true);
                bar.setBackground(Color.black);
                Border border = BorderFactory.createLineBorder(Color.white);
                bar.setBorder(BorderFactory.createCompoundBorder(border, BorderFactory.createEmptyBorder(0, 0, 0, 0)));
                Container con = new Container();
                String[] trama = {"Eccomi arrivato alle porte del castello nel quale Gaito ha rinchiuso mia madre. Il posto è spettrale, ma non posso farmi fermare dalla \npaura ora. Il destino di mia madre e dell'intero regno è nelle mie mani.\nProprio mentre ritrovavo la forza, le porte del castello si sono aperte con un sordo scricchiolio.\nDevo smettere di tentennare, devo andare!"};
                con.add(bar);
                mas.setInputBar(con, trama, mas.setHero("src/main/resources/Images/hero.png"), null, 1, 0, false);
                con.add(mas.getPanelCorrente());
                mas.getFrame().setContentPane(con);
                mas.getFrame().setVisible(true);
                int i = 0;
                while (i <= 100) {
                    bar.setValue(i);
                    i = i + 3;
                    Thread.sleep(610);
                }
            } catch (InterruptedException ex) {
                JOptionPane.showMessageDialog(mas.getFrame(), "Errore nell'attesa", "Alert", JOptionPane.ERROR_MESSAGE);
            }
            caricamentoPage();
            try {
                mas.salagrandePage();
            } catch (SQLException ex) {
                JOptionPane.showMessageDialog(mas.getFrame(), "Errore nel caricamento", "Alert", JOptionPane.ERROR_MESSAGE);
            }
        }
    }

    /**
     * Thread per lo spostamento verso la voliera.
     */
    public class CaricamentoVoliera extends Thread {

        /**
         * Esecuzione del Thread.
         */
        @Override
        public void run() {
            caricamentoPage();
            try {
                mas.volieraPage();
            } catch (SQLException ex) {
                JOptionPane.showMessageDialog(mas.getFrame(), "Errore nel caricamento", "Alert", JOptionPane.ERROR_MESSAGE);
            }
        }
    }

    /**
     * Thred per lo spostamento verso la sala grande.
     */
    public class CaricamentoSalaGrande extends Thread {

        /**
         * Esecuzione del thread.
         */
        @Override
        public void run() {
            caricamentoPage();
            try {
                mas.salagrandePage();
            } catch (SQLException ex) {
                JOptionPane.showMessageDialog(mas.getFrame(), "Errore nel caricamento", "Alert", JOptionPane.ERROR_MESSAGE);
            }
        }
    }

    /**
     * Thread per lo spostamento verso la cucina.
     */
    public class CaricamentoCucina extends Thread {

        /**
         * Esecuzione del thread.
         */
        @Override
        public void run() {
            caricamentoPage();
            try {
                mas.cucinaPage();
            } catch (SQLException ex) {
                JOptionPane.showMessageDialog(mas.getFrame(), "Errore nel caricamento", "Alert", JOptionPane.ERROR_MESSAGE);
            }
        }
    }

    /**
     * Thread per lo spostamento verso le segrete, dalla porta dell'indovinello.
     */
    public class CaricamentoSegretedaRiddle extends Thread {

        /**
         * Esecuzione del thread.
         */
        @Override
        public void run() {
            try {
                Thread.sleep(3000);
            } catch (InterruptedException ex) {
                JOptionPane.showMessageDialog(mas.getFrame(), "Errore nell'attesa", "Alert", JOptionPane.ERROR_MESSAGE);
            }
            caricamentoPage();
            try {
                mas.segretePage();
            } catch (SQLException ex) {
                JOptionPane.showMessageDialog(mas.getFrame(), "Errore nel caricamento", "Alert", JOptionPane.ERROR_MESSAGE);
            }
        }
    }

    /**
     * Thread per lo spostamento verso le segrete.
     */
    public class CaricamentoSegrete extends Thread {

        /**
         * Esecuzione del thread.
         */
        @Override
        public void run() {
            caricamentoPage();
            try {
                mas.segretePage();
            } catch (SQLException ex) {
                JOptionPane.showMessageDialog(mas.getFrame(), "Errore nel caricamento", "Alert", JOptionPane.ERROR_MESSAGE);
            }
        }
    }

    /**
     * Thread per lo spostamento verso l'armeria.
     */
    public class CaricamentoArmeria extends Thread {

        /**
         * Esecuzione del thread.
         */
        @Override
        public void run() {
            caricamentoPage();
            try {
                mas.armeriaPage();
            } catch (SQLException ex) {
                JOptionPane.showMessageDialog(mas.getFrame(), "Errore nel caricamento", "Alert", JOptionPane.ERROR_MESSAGE);
            }
        }
    }

    /**
     * Thread per lo spostamento verso le terme.
     */
    public class CaricamentoTerme extends Thread {

        /**
         * Esecuzione del thread.
         */
        @Override
        public void run() {
            caricamentoPage();
            try {
                mas.termePage();
            } catch (SQLException ex) {
                JOptionPane.showMessageDialog(mas.getFrame(), "Errore nel caricamento", "Alert", JOptionPane.ERROR_MESSAGE);
            }
        }
    }

    /**
     * Thread per lo spostamento verso la cella dei veleni.
     */
    public class CaricamentoCellaVeleni extends Thread {

        /**
         * Esecuzione del thread.
         */
        @Override
        public void run() {
            caricamentoPage();
            try {
                mas.celladeiveleniPage();
            } catch (SQLException ex) {
                JOptionPane.showMessageDialog(mas.getFrame(), "Errore nel caricamento", "Alert", JOptionPane.ERROR_MESSAGE);
            }
        }
    }

    /**
     * Thread per lo spostamento verso le stanze della servitu.
     */
    public class CaricamentoStanzeServitu extends Thread {

        /**
         * Esecuzione del thread.
         */
        @Override
        public void run() {
            caricamentoPage();
            try {
                mas.stanzedellaservituPage();
            } catch (SQLException ex) {
                JOptionPane.showMessageDialog(mas.getFrame(), "Errore nel caricamento", "Alert", JOptionPane.ERROR_MESSAGE);
            }
        }
    }

    /**
     * Thread per lo spostamento verso osservatorio.
     */
    public class CaricamentoOsservatorio extends Thread {

        /**
         * Esecuzione del thread.
         */
        @Override
        public void run() {
            caricamentoPage();
            try {
                mas.osservatorioPage();
            } catch (SQLException ex) {
                JOptionPane.showMessageDialog(mas.getFrame(), "Errore nell'attesa", "Alert", JOptionPane.ERROR_MESSAGE);
            }
        }
    }

    /**
     * Thread per lo spostamento verso la biblioteca.
     */
    public class CaricamentoBiblioteca extends Thread {

        /**
         * Esecuzione del thread.
         */
        @Override
        public void run() {
            caricamentoPage();
            try {
                mas.bibliotecaPage();
            } catch (SQLException ex) {
                JOptionPane.showMessageDialog(mas.getFrame(), "Errore nell'attesa", "Alert", JOptionPane.ERROR_MESSAGE);
            }
        }
    }

    /**
     * Thread di spostamento verso la serra.
     */
    public class CaricamentoSerra extends Thread {

        /**
         * Esecuzione del thread.
         */
        @Override
        public void run() {
            caricamentoPage();
            try {
                mas.serraPage();
            } catch (SQLException ex) {
                JOptionPane.showMessageDialog(mas.getFrame(), "Errore nell'attesa", "Alert", JOptionPane.ERROR_MESSAGE);
            }
        }
    }

    /**
     * Thread di psostamento verso il magazzimo delle reliquie.
     */
    public class CaricamentoMagazzReliquie extends Thread {

        /**
         * Esecuzione del thread.
         */
        @Override
        public void run() {
            caricamentoPage();
            try {
                mas.magazzinodellereliquiePage();
            } catch (SQLException ex) {
                JOptionPane.showMessageDialog(mas.getFrame(), "Errore nell'attesa", "Alert", JOptionPane.ERROR_MESSAGE);
            }
        }
    }

    /**
     * Thread per lo spostamento verso la sala del tesoro quando la porta era
     * chiusa.
     */
    public class CaricamentoSalaTesoroChiusa extends Thread {

        /**
         * Esecuzione del thread.
         */
        @Override
        public void run() {
            try {
                Thread.sleep(6750);
            } catch (InterruptedException ex) {
                JOptionPane.showMessageDialog(mas.getFrame(), "Errore nell'attesa", "Alert", JOptionPane.ERROR_MESSAGE);
            }
            caricamentoPage();
            try {
                mas.saladeltesoroPage();
            } catch (SQLException ex) {
                JOptionPane.showMessageDialog(mas.getFrame(), "Errore di caricamento", "Alert", JOptionPane.ERROR_MESSAGE);
            }
        }
    }

    /**
     * Thread di spostamento verso la sala del tesoro, con la porta aperta.
     */
    public class CaricamentoSalaTesoroAperta extends Thread {

        /**
         * Esecuzione del thread.
         */
        @Override
        public void run() {
            caricamentoPage();
            try {
                mas.saladeltesoroPage();
            } catch (SQLException ex) {
                JOptionPane.showMessageDialog(mas.getFrame(), "Errore nell'attesa", "Alert", JOptionPane.ERROR_MESSAGE);
            }
        }
    }

    /**
     * Thread di spostamento verso sala del trono.
     */
    public class CaricamentoSalaTrono extends Thread {

        /**
         * Esecuzione del thread.
         */
        @Override
        public void run() {
            caricamentoPage();
            try {
                engine.setFinalBattle(true);
                mas.saladeltronoPage(7, 0, null);
            } catch (SQLException ex) {
                JOptionPane.showMessageDialog(mas.getFrame(), "Errore nel caricamento", "Alert", JOptionPane.ERROR_MESSAGE);
            }
        }
    }

    /**
     * Thread di spostamento verso la prima porta dell'indovinello.
     */
    public class CaricamentoFirstRiddle extends Thread {

        /**
         * Esecuzione del thread.
         */
        @Override
        public void run() {
            caricamentoPage();
            try {
                mas.sovranoinvisibilePage();
            } catch (SQLException ex) {
                JOptionPane.showMessageDialog(mas.getFrame(), "Errore nel caricamento", "Alert", JOptionPane.ERROR_MESSAGE);
            }
        }
    }

    /**
     * Thread di spostamento verso la seconda porta dell'indovinello.
     */
    public class CaricamentoSecondRiddle extends Thread {

        /**
         * Esecuzione del thread.
         */
        @Override
        public void run() {
            caricamentoPage();
            try {
                mas.fardelloleggeroPage();
            } catch (SQLException ex) {
                JOptionPane.showMessageDialog(mas.getFrame(), "Errore nel caricamento", "Alert", JOptionPane.ERROR_MESSAGE);
            }
        }
    }

    /**
     * Thread per ritornare al punto salvato dopo il load.
     */
    public class CaricamentoLoad extends Thread {

        /**
         * Esecuzione del thread.
         */
        @Override
        public void run() {
            caricamentoPage();
            mas.updateLoadRoom(engine.getThisRoom());
        }
    }
}
