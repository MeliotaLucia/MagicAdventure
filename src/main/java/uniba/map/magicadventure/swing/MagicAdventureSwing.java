package uniba.map.magicadventure.swing;

import java.awt.Color;
import java.awt.Container;
import java.awt.Dimension;
import java.awt.Font;
import java.awt.Image;
import java.awt.Toolkit;
import java.awt.event.ActionEvent;
import java.io.File;
import java.io.FileNotFoundException;
import java.io.FileOutputStream;
import java.io.IOException;
import java.sql.SQLException;
import javax.swing.AbstractAction;
import javax.swing.Action;
import javax.swing.BorderFactory;
import javax.swing.ImageIcon;
import javax.swing.JButton;
import javax.swing.JComponent;
import javax.swing.JFrame;
import javax.swing.JLabel;
import javax.swing.JOptionPane;
import javax.swing.JPanel;
import javax.swing.JTextArea;
import javax.swing.JTextField;
import javax.swing.border.Border;
import javax.swing.KeyStroke;
import java.io.Serializable;
import java.lang.reflect.InvocationTargetException;
import java.lang.reflect.Method;
import javax.swing.SwingUtilities;
import javax.swing.event.DocumentEvent;
import javax.swing.event.DocumentListener;

import uniba.map.magicadventure.database.ConnectionDB;
import uniba.map.magicadventure.dynamics.FinalBattle;
import uniba.map.magicadventure.implcommands.EndCmd;
import uniba.map.magicadventure.implcommands.InventoryOfSpellCmd;
import uniba.map.magicadventure.implcommands.SaveCmd;
import uniba.map.magicadventure.implcommands.LoadCmd;
import uniba.map.magicadventure.serverclient.HelpServer;
import uniba.map.magicadventure.dynamics.Battle;
import uniba.map.magicadventure.types.Room;

import static uniba.map.magicadventure.MagicAdventure.engine;
import static uniba.map.magicadventure.MagicAdventure.parser;

/**
 * Classe per la gestione grafica del gioco.
 */
public class MagicAdventureSwing implements Serializable {

    private static final long serialVersionUID = 1L;
    private JFrame theGame = new JFrame();
    private JPanel panelCorrente = new JPanel(), inizioPage = new JPanel();
    private boolean isHero = false, isOther = false;
    private String otherPath = "";
    private transient String textInputLine = "";

    /**
     * Costruttore vuoto di MagicAdventureSwing.
     */
    public MagicAdventureSwing() {
    }

    /**
     * Metodo richiamato dal main per menu del gioco.
     */
    public void swingAction() {
        theGame = initFrame();
        Image icon = new ImageIcon("src/main/resources/Images/icon.png").getImage();
        theGame.setIconImage(icon);
        startPage();
    }

    /**
     * Metodo per la scena nel caso il giocatore perdesse.
     */
    public void deadScene() {
        Container conDeadEnd = new Container();
        setIsHero(false);
        setIsOther(false);
        String[] out = {"Non sono riuscito a salvare mia madre..."};
        setInputBar(conDeadEnd, out, setHeroCenter("src/main/resources/Images/hero.png"), null, 1, 0, false);
        setIsHero(true);
        conDeadEnd.add(getPanelCorrente());
        getFrame().setContentPane(conDeadEnd);
        getFrame().setVisible(true);
        new EndCmd().new returnStartPage().start();
    }

    /**
     * Metodo per la scena finale in caso di vittoria.
     *
     * @param cont
     * @param i
     */
    public void finalScene(int cont, int i) {
        Container conFinalEnd = new Container();
        setIsHero(false);
        setIsOther(false);
        String[] out = {"Nel momento in cui l'ho sconfitto, Gaito si è dissolto in una nube di oscurità, portata via dal vento.\nMi volto per seguirla con lo sguardo, e mi rendo conto che la gabbia che rinchiudeva mia madre si sta sgretolando.\n<<Mamma!>>", "<<Oh " + engine.getHero().getName() + ", sei stato eccezionale! Mi hai salvato, e grazie a te Gaito non sarà più una minaccia per il nostro regno!>>", "<<Oh mamma quanto sono contento di rivederti! E' grazie a te se ce l'ho fatta.\nSei stata tu a insegnarmi che la cosa più nobile che possiamo fare con il nostro dono è proteggere chi non è in grado di farlo da solo, e\nquesto mi ha dato la forza di continuare a combattere anche quando la situazione si faceva più difficile ed ero allo stremo delle forze.>>", "<<Sono orgogliosa di te figlio mio. Ora torniamo a casa, e raccontami della magica avventura che hai vissuto!>>", ""};
        setInputBar(conFinalEnd, out, setHero("src/main/resources/Images/hero.png"), setOther("src/main/resources/Images/flamme.png"), cont, i, false);
        setIsHero(true);
        setIsOther(true);
        conFinalEnd.add(getPanelCorrente());
        getFrame().setContentPane(conFinalEnd);
        getFrame().setVisible(true);
        if (cont == 1) {
            JPanel end = initPanel("src/main/resources/Images/theEnd.png");
            conFinalEnd.removeAll();
            conFinalEnd.add(end);
            getFrame().setContentPane(conFinalEnd);
            getFrame().setVisible(true);
            new EndCmd().new returnStartPage().start();
        }
    }

    /**
     * Metodo per la gestione del menu principale.
     */
    public void startPage() {
        Container conStart = new Container();
        JPanel startPage = initPanel("src/main/resources/Images/background.png");
        JButton newGame = startButton("NEW GAME");
        newGame.setBounds(125, 325, 230, 70);
        conStart.add(newGame);
        JButton loadGame = startButton("LOAD GAME");
        loadGame.setBounds(125, 425, 230, 70);
        loadGame.addActionListener((ActionEvent eve) -> {
            LoadCmd.action();
        });
        newGame.addActionListener((ActionEvent e) -> {
            File file = new File("src/main/resources/GameState.dat");
            if (file.length() > 0) {
                int conferma = JOptionPane.showConfirmDialog(theGame, "Hai già una partita salvata!\nVuoi sovrascrivere?", "Attention", 0, 3, null);
                if (conferma == 0) {
                    try {
                        FileOutputStream fos = new FileOutputStream(file, false);
                        fos.close();
                        engine.reStart();
                        chooseHeroName();
                    } catch (FileNotFoundException ex) {
                        JOptionPane.showMessageDialog(getFrame(), "Errore", "Alert", JOptionPane.ERROR_MESSAGE);
                    } catch (IOException ex) {
                        JOptionPane.showMessageDialog(getFrame(), "Errore", "Alert", JOptionPane.ERROR_MESSAGE);
                    }
                }
            } else {
                engine.reStart();
                chooseHeroName();
            }

        });
        conStart.add(loadGame);
        JButton exitGame = startButton("EXIT");
        exitGame.setBounds(125, 525, 230, 70);
        conStart.add(exitGame);
        exitGame.addActionListener((ActionEvent e) -> System.exit(0));
        conStart.add(startPage);
        theGame.setContentPane(conStart);
        panelCorrente = startPage;
        theGame.setVisible(true);
    }

    /**
     * Metodo con reflection per invocare la stanza nel caricamento della
     * partita.
     *
     * @param room
     */
    public void updateLoadRoom(Room room) {
        String currentRoomMethod = room.getName().toLowerCase();
        currentRoomMethod = currentRoomMethod.replaceAll("\\s", "");
        currentRoomMethod = currentRoomMethod + "Page";
        try {
            System.out.println(currentRoomMethod);
            if(!currentRoomMethod.equals("saladeltronoPage")) {
            Method method = MagicAdventureSwing.this.getClass().getMethod(currentRoomMethod);
            method.invoke(MagicAdventureSwing.this);
            } else {
                Method method = MagicAdventureSwing.this.getClass().getMethod(currentRoomMethod, int.class, int.class, JLabel.class);
                method.invoke(MagicAdventureSwing.this, 7, 0, null);
            }
        } catch (IllegalAccessException | IllegalArgumentException | NoSuchMethodException | SecurityException | InvocationTargetException e) {
            JOptionPane.showMessageDialog(getFrame(), "Errore di caricamento partita", "Alert", JOptionPane.ERROR_MESSAGE);
        }
    }

    /**
     * Metodo per la scelta del nome del giocatore.
     */
    public void chooseHeroName() {
        isHero = false;
        isOther = false;
        Container conChoose = new Container();
        JPanel chooseName = initPanel("src/main/resources/Images/entranceBlur.png");

        String[] preName = {"Benvenuto in MagicAdventure! Come vuoi essere chiamato?"};
        setInputBar(conChoose, preName, setHeroCenter("src/main/resources/Images/hero.png"), null, 1, 0, true);
        isHero = true;
        conChoose.add(chooseName);
        theGame.setContentPane(conChoose);
        panelCorrente = chooseName;
        theGame.setVisible(true);
    }

    /**
     * Metodo per la gestione della scena iniziale del gioco.
     *
     * @param cont
     * @param i
     */
    public void inizioPage(int cont, int i) {
        isHero = false;
        isOther = false;
        Container conInizio = new Container();
        inizioPage = initPanel("src/main/resources/Images/entrance.png");
        String[] trama = {"C'era una volta un regno prospero e incantato, la cui pace è mantenuta grazie alla magia benevola di Flamme, una potente maga amata da tutti che proteggeva il popolo con la sua saggezza e i suoi incantesimi.\n"
            + "Flamme aveva un figlio, un giovane coraggioso e determinato, ma ancora inesperto nelle arti magiche. \n"
            + "Un giorno Gaito, uno stregone oscuro con un cuore di pietra e un desiderio insaziabile di potere, capì che era arrivato il momento di \nattuare il suo piano: usurpare il trono e far sprofondare il regno nell'oscurità. C'era solo un ostacolo sul suo cammino: Flamme.\n"
            + "Decide dunque di rapire la maga, privando il regno della sua più grande difesa.\n", "Tocca a me, " + engine.getHero().getName() + ", figlio di Flamme, salvarla e sconfiggere il diabolico Gaito. \nArmato solo di un antico bastone magico lasciatomi da mia madre e un cuore pieno di speranze, devo intraprendere questa \nmagica avventura.",
            "Eccomi arrivato alle porte del castello nel quale Gaito ha rinchiuso mia madre. Il posto è spettrale, ma non posso farmi fermare dalla \npaura ora. Il destino di mia madre e dell'intero regno è nelle mie mani.\nProprio mentre ritrovavo la forza, le porte del castello si sono aperte con un sordo scricchiolio.\nDevo smettere di tentennare, devo andare!"};
        setInputBar(conInizio, trama, setHero("src/main/resources/Images/hero.png"), null, cont, i, false);
        isHero = true;
        conInizio.add(inizioPage);
        theGame.setContentPane(conInizio);
        panelCorrente = inizioPage;
        if (cont == 1) {
            new Movement().new CaricamentoInizio().start();
        }
        theGame.setVisible(true);
    }

    /**
     * Metodo per la gestione della stanza sala grande.
     *
     * @throws SQLException
     */
    public void salagrandePage() throws SQLException {
        Container conSala = new Container();
        isHero = false;
        isOther = false;
        JPanel salagrandePage = initPanel("src/main/resources/Images/salaGrande.png");
        String phrase;
        Room salaGrandeStanza = ConnectionDB.selectRoom("Sala Grande");
        if (salaGrandeStanza.getEnemy() == null) {
            phrase = salaGrandeStanza.getDescription();
        } else {
            phrase = salaGrandeStanza.getDescriptionBeforeAttack();
        }
        String[] trama = {phrase};
        setInputBar(conSala, trama, setHero("src/main/resources/Images/hero.png"), null, 1, 0, true);
        isHero = true;
        conSala.add(salagrandePage);
        theGame.getContentPane().removeAll();
        theGame.setContentPane(conSala);
        engine.setThisRoom(salaGrandeStanza);
        panelCorrente = salagrandePage;
        theGame.setVisible(true);
        if (salaGrandeStanza.getEnemy() != null) {
            new Battle().start();
            ConnectionDB.setEnemyDefeated(salaGrandeStanza.getId());
        }
    }

    /**
     * Metodo della gestione della stanza voliera.
     *
     * @throws SQLException
     */
    public void volieraPage() throws SQLException {
        Container conVoliera = new Container();
        isHero = false;
        isOther = false;
        JPanel volieraPage = initPanel("src/main/resources/Images/voliera.png");
        String phrase;
        Room volieraStanza = ConnectionDB.selectRoom("Voliera");
        if (volieraStanza.getEnemy() == null) {
            phrase = volieraStanza.getDescription();
        } else {
            phrase = volieraStanza.getDescriptionBeforeAttack();
        }
        String[] trama = {phrase};
        setInputBar(conVoliera, trama, setHero("src/main/resources/Images/hero.png"), null, 1, 0, true);
        isHero = true;
        conVoliera.add(volieraPage);
        theGame.getContentPane().removeAll();
        theGame.setContentPane(conVoliera);
        engine.setThisRoom(volieraStanza);
        panelCorrente = volieraPage;
        theGame.setVisible(true);
        if (volieraStanza.getEnemy() != null) {
            new Battle().start();
            ConnectionDB.setEnemyDefeated(volieraStanza.getId());
        }
    }

    /**
     * Metodo per la gestione della stanza cucina.
     *
     * @throws SQLException
     */
    public void cucinaPage() throws SQLException {
        Container conCucina = new Container();
        isHero = false;
        isOther = false;
        JPanel cucinaPage = initPanel("src/main/resources/Images/cucina.png");
        String phrase;
        Room cucinaStanza = ConnectionDB.selectRoom("Cucina");
        if (cucinaStanza.getEnemy() == null) {
            phrase = cucinaStanza.getDescription();
        } else {
            phrase = cucinaStanza.getDescriptionBeforeAttack();
        }
        String[] trama = {phrase};
        setInputBar(conCucina, trama, setHero("src/main/resources/Images/hero.png"), null, 1, 0, true);
        isHero = true;
        conCucina.add(cucinaPage);
        theGame.getContentPane().removeAll();
        theGame.setContentPane(conCucina);
        engine.setThisRoom(cucinaStanza);
        panelCorrente = cucinaPage;
        theGame.setVisible(true);
        if (cucinaStanza.getEnemy() != null) {
            new Battle().start();
            ConnectionDB.setEnemyDefeated(cucinaStanza.getId());
        }
    }

    /**
     * Metodo per la gestione della stanza armeria.
     *
     * @throws SQLException
     */
    public void armeriaPage() throws SQLException {
        Container conArmeria = new Container();
        isHero = false;
        isOther = false;
        JPanel armeriaPage = initPanel("src/main/resources/Images/armeria.png");
        String phrase;
        Room armeriaStanza = ConnectionDB.selectRoom("Armeria");
        if (armeriaStanza.getEnemy() == null) {
            phrase = armeriaStanza.getDescription();
        } else {
            phrase = armeriaStanza.getDescriptionBeforeAttack();
        }
        String[] trama = {phrase};
        setInputBar(conArmeria, trama, setHero("src/main/resources/Images/hero.png"), null, 1, 0, true);
        isHero = true;
        conArmeria.add(armeriaPage);
        theGame.setContentPane(conArmeria);
        engine.setThisRoom(armeriaStanza);
        panelCorrente = armeriaPage;
        theGame.setVisible(true);
        if (armeriaStanza.getEnemy() != null) {
            new Battle().start();
            ConnectionDB.setEnemyDefeated(armeriaStanza.getId());
        }
    }

    /**
     * Metodo per la gestione delle segrete.
     *
     * @throws SQLException
     */
    public void segretePage() throws SQLException {
        Container conSegrete = new Container();
        isHero = false;
        isOther = false;
        JPanel segretePage = initPanel("src/main/resources/Images/segrete.png");
        String phrase;
        Room segreteStanza = ConnectionDB.selectRoom("Segrete");
        if (segreteStanza.getEnemy() == null) {
            phrase = segreteStanza.getDescription();
        } else {
            phrase = segreteStanza.getDescriptionBeforeAttack();
        }
        String[] trama = {phrase};
        setInputBar(conSegrete, trama, setHero("src/main/resources/Images/hero.png"), null, 1, 0, true);
        isHero = true;
        conSegrete.add(segretePage);
        theGame.setContentPane(conSegrete);
        engine.setThisRoom(segreteStanza);
        panelCorrente = segretePage;
        theGame.setVisible(true);
        if (segreteStanza.getEnemy() != null) {
            new Battle().start();
            ConnectionDB.setEnemyDefeated(segreteStanza.getId());
        }
    }

    /**
     * Metodo per la gestione della stanza terme.
     *
     * @throws SQLException
     */
    public void termePage() throws SQLException {
        Container conTerme = new Container();
        isHero = false;
        isOther = false;
        JPanel termePage = initPanel("src/main/resources/Images/terme.png");
        String phrase;
        Room termeStanza = ConnectionDB.selectRoom("Terme");
        if (termeStanza.getEnemy() == null) {
            phrase = termeStanza.getDescription();
        } else {
            phrase = termeStanza.getDescriptionBeforeAttack();
        }
        String[] trama = {phrase};
        setInputBar(conTerme, trama, setHero("src/main/resources/Images/hero.png"), null, 1, 0, true);
        isHero = true;
        conTerme.add(termePage);
        theGame.setContentPane(conTerme);
        engine.setThisRoom(termeStanza);
        panelCorrente = termePage;
        theGame.setVisible(true);
        if (termeStanza.getEnemy() != null) {
            new Battle().start();
            ConnectionDB.setEnemyDefeated(termeStanza.getId());
        }
    }

    /**
     * Metodo della gestione della cella dei veleni
     *
     * @throws SQLException
     */
    public void celladeiveleniPage() throws SQLException {
        Container conCellaVeleni = new Container();
        isHero = false;
        isOther = false;
        JPanel cellaVeleniPage = initPanel("src/main/resources/Images/cellaVeleni.png");
        String phrase;
        Room cellaVeleniStanza = ConnectionDB.selectRoom("Cella dei Veleni");
        if (cellaVeleniStanza.getEnemy() == null) {
            phrase = cellaVeleniStanza.getDescription();
        } else {
            phrase = cellaVeleniStanza.getDescriptionBeforeAttack();
        }
        String[] trama = {phrase};
        setInputBar(conCellaVeleni, trama, setHero("src/main/resources/Images/hero.png"), null, 1, 0, true);
        isHero = true;
        conCellaVeleni.add(cellaVeleniPage);
        theGame.setContentPane(conCellaVeleni);
        engine.setThisRoom(cellaVeleniStanza);
        panelCorrente = cellaVeleniPage;
        theGame.setVisible(true);
        if (cellaVeleniStanza.getEnemy() != null) {
            new Battle().start();
            ConnectionDB.setEnemyDefeated(cellaVeleniStanza.getId());
        }
    }

    /**
     * Metodo per la gestione della stanza stanze della servitu
     *
     * @throws SQLException
     */
    public void stanzedellaservituPage() throws SQLException {
        Container conStanzeServitu = new Container();
        isHero = false;
        isOther = false;
        JPanel stanzeServituPage = initPanel("src/main/resources/Images/stanzeServitu.png");
        String phrase;
        Room stanzeServituStanza = ConnectionDB.selectRoom("Stanze della servitu");
        if (stanzeServituStanza.getEnemy() == null) {
            phrase = stanzeServituStanza.getDescription();
        } else {
            phrase = stanzeServituStanza.getDescriptionBeforeAttack();
        }
        String[] trama = {phrase};
        setInputBar(conStanzeServitu, trama, setHero("src/main/resources/Images/hero.png"), null, 1, 0, true);
        isHero = true;
        conStanzeServitu.add(stanzeServituPage);
        theGame.setContentPane(conStanzeServitu);
        engine.setThisRoom(stanzeServituStanza);
        panelCorrente = stanzeServituPage;
        theGame.setVisible(true);
        if (stanzeServituStanza.getEnemy() != null) {
            new Battle().start();
            ConnectionDB.setEnemyDefeated(stanzeServituStanza.getId());
        }
    }

    /**
     * Metodo per la gestione della stanza oosservatorio.
     *
     * @throws SQLException
     */
    public void osservatorioPage() throws SQLException {
        Container conOsservatorio = new Container();
        isHero = false;
        isOther = false;
        JPanel osservatorioPage = initPanel("src/main/resources/Images/osservatorio.png");
        String phrase;
        Room osservatorioStanza = ConnectionDB.selectRoom("Osservatorio");
        if (osservatorioStanza.getEnemy() == null) {
            phrase = osservatorioStanza.getDescription();
        } else {
            phrase = osservatorioStanza.getDescriptionBeforeAttack();
        }
        String[] trama = {phrase};
        setInputBar(conOsservatorio, trama, setHero("src/main/resources/Images/hero.png"), null, 1, 0, true);
        isHero = true;
        conOsservatorio.add(osservatorioPage);
        theGame.setContentPane(conOsservatorio);
        engine.setThisRoom(osservatorioStanza);
        panelCorrente = osservatorioPage;
        theGame.setVisible(true);
        if (osservatorioStanza.getEnemy() != null) {
            new Battle().start();
            ConnectionDB.setEnemyDefeated(osservatorioStanza.getId());
        }
    }

    /**
     * Metodo per la gestione della stanza biblioteca.
     *
     * @throws SQLException
     */
    public void bibliotecaPage() throws SQLException {
        Container conBiblioteca = new Container();
        isHero = false;
        isOther = false;
        JPanel bibliotecaPage = initPanel("src/main/resources/Images/biblioteca.png");
        String phrase;
        Room bibliotecaStanza = ConnectionDB.selectRoom("Biblioteca");
        if (bibliotecaStanza.getEnemy() == null) {
            phrase = bibliotecaStanza.getDescription();
        } else {
            phrase = bibliotecaStanza.getDescriptionBeforeAttack();
        }
        String[] trama = {phrase};
        setInputBar(conBiblioteca, trama, setHero("src/main/resources/Images/hero.png"), null, 1, 0, true);
        isHero = true;
        conBiblioteca.add(bibliotecaPage);
        theGame.setContentPane(conBiblioteca);
        engine.setThisRoom(bibliotecaStanza);
        panelCorrente = bibliotecaPage;
        theGame.setVisible(true);
        if (bibliotecaStanza.getEnemy() != null) {
            new Battle().start();
            ConnectionDB.setEnemyDefeated(bibliotecaStanza.getId());
        }
    }

    /**
     * Metodo per la gestione della stanza serra.
     *
     * @throws SQLException
     */
    public void serraPage() throws SQLException {
        Container conSerra = new Container();
        isHero = false;
        isOther = false;
        JPanel serraPage = initPanel("src/main/resources/Images/serra.png");
        String phrase;
        Room serraStanza = ConnectionDB.selectRoom("Serra");
        if (serraStanza.getEnemy() == null) {
            phrase = serraStanza.getDescription();
        } else {
            phrase = serraStanza.getDescriptionBeforeAttack();
        }
        String[] trama = {phrase};
        setInputBar(conSerra, trama, setHero("src/main/resources/Images/hero.png"), null, 1, 0, true);
        isHero = true;
        conSerra.add(serraPage);
        theGame.setContentPane(conSerra);
        engine.setThisRoom(serraStanza);
        panelCorrente = serraPage;
        theGame.setVisible(true);
        if (serraStanza.getEnemy() != null) {
            new Battle().start();
            ConnectionDB.setEnemyDefeated(serraStanza.getId());
        }
    }

    /**
     * Metodo per la gestione della stanza magazzino delle reliquie.
     *
     * @throws SQLException
     */
    public void magazzinodellereliquiePage() throws SQLException {
        Container conMagazzReliquie = new Container();
        isHero = false;
        isOther = false;
        JPanel magazzReliquiePage = initPanel("src/main/resources/Images/magazzReliquie.png");
        String phrase;
        Room magazzReliquieStanza = ConnectionDB.selectRoom("Magazzino delle Reliquie");
        if (magazzReliquieStanza.getEnemy() == null) {
            phrase = magazzReliquieStanza.getDescription();
        } else {
            phrase = magazzReliquieStanza.getDescriptionBeforeAttack();
        }
        String[] trama = {phrase};
        setInputBar(conMagazzReliquie, trama, setHero("src/main/resources/Images/hero.png"), null, 1, 0, true);
        isHero = true;
        conMagazzReliquie.add(magazzReliquiePage);
        theGame.setContentPane(conMagazzReliquie);
        engine.setThisRoom(magazzReliquieStanza);
        panelCorrente = magazzReliquiePage;
        theGame.setVisible(true);
        if (magazzReliquieStanza.getEnemy() != null) {
            new Battle().start();
            ConnectionDB.setEnemyDefeated(magazzReliquieStanza.getId());
        }
    }

    /**
     * Metodo per la gestione della stanza sala del tesoro.
     *
     * @throws SQLException
     */
    public void saladeltesoroPage() throws SQLException {
        Container conSalaTesoro = new Container();
        isHero = false;
        isOther = false;
        JPanel salaTesoroPage = initPanel("src/main/resources/Images/salaTesoro.png");
        String phrase;
        Room salaTesoroStanza = ConnectionDB.selectRoom("Sala del Tesoro");
        if (salaTesoroStanza.getEnemy() == null) {
            phrase = salaTesoroStanza.getDescription();
        } else {
            phrase = salaTesoroStanza.getDescriptionBeforeAttack();
        }
        String[] trama = {phrase};
        setInputBar(conSalaTesoro, trama, setHero("src/main/resources/Images/hero.png"), null, 1, 0, true);
        isHero = true;
        conSalaTesoro.add(salaTesoroPage);
        theGame.setContentPane(conSalaTesoro);
        engine.setThisRoom(salaTesoroStanza);
        panelCorrente = salaTesoroPage;
        theGame.setVisible(true);
        if (salaTesoroStanza.getEnemy() != null) {
            new Battle().start();
            ConnectionDB.setEnemyDefeated(salaTesoroStanza.getId());
        }
    }

    /**
     * Metodo per la gestione della stanza sala del trono.
     *
     * @param cont
     * @param i
     * @param other
     * @throws SQLException
     */
    public void saladeltronoPage(int cont, int i, JLabel other) throws SQLException {
        Container conSalaTrono = new Container();
        isHero = false;
        isOther = false;
        JPanel salaTronoPage = initPanel("src/main/resources/Images/salaTrono.png");
        Room salaTronoStanza = ConnectionDB.selectRoom("Sala del Trono");
        String[] trama = {"Sono nella sala del trono, non vedo altre porte qui oltre quella da cui sono entrato. L'atmosfera è cupa e pesante, come se stesse per\nsuccedere qualcosa. Giro per la stanza quando noto qualcosa accanto al trono che non vedevo dal punto in cui ero prima.\nSembra una specie di gabbia magica, al cui interno c'è…\n<<Mamma?!>>", "<<Figlio mio, ce l'hai fatta! Gaito vuole conquistare il regno e non si fermerà davanti a nulla. Ha inibito i miei poteri con un arcano\nsortilegio messo su questa gabbia, ma per fortuna sono riuscita a eluderlo quanto bastava per darti una mano.>>", "<<Grazie mamma, ho ricevuto il tuo aiuto, e mi è stato prezioso. Ma ora dimmi, come posso liberarti?>>", "<<Semplice, non puoi>>", "La voce che ha pronunciato queste parole sembrava carica di sorpresa e compiacimento.\n<<Gaito. Libera immediatamente mia madre!>>", "<<Perché dovrei? Sono a un passo dall'ottenere tutto ciò che ho sempre voluto. Il regno sarà nelle mie mani e tutti mi adoreranno\ncome un dio. L'unica cosa che mi resta da fare è assicurarmi che nessuno di voi due possa continuare a intralciarmi.>>", "<<Muori, figlio di Flamme!>>"};
        setInputBar(conSalaTrono, trama, setHero("src/main/resources/Images/hero.png"), other, cont, i, false);
        isHero = true;
        conSalaTrono.add(salaTronoPage);
        theGame.setContentPane(conSalaTrono);
        engine.setThisRoom(salaTronoStanza);
        panelCorrente = salaTronoPage;
        theGame.setVisible(true);
        if (cont == 1) {
            new FinalBattle().start();
        }
    }

    /**
     * Metodo per la gestione della stanza porta dell'indovinello "sovrano
     * invisibile".
     *
     * @throws SQLException
     */
    public void sovranoinvisibilePage() throws SQLException {
        Container conDoorRiddleOne = new Container();
        isHero = false;
        isOther = false;
        JPanel doorRiddleOnePage = initPanel("src/main/resources/Images/doorRiddle.png");
        Room sovranoInvisibile = ConnectionDB.selectRoom("Sovrano Invisibile");
        String[] trama = {"C'è una pergamena sulla porta... C'è scritto : \n<<" + sovranoInvisibile.getDescription() + ">>.\nPer aprire questa porta devo risolvere l'indovinello. Nel caso avessi bisogno di una mano so che mia madre potrà sentirmi ed aiutarmi.\nPS. Se ho bisogno di rileggere il testo posso sempre usare il comando rileggi."};
        engine.setItsARiddle(true);
        setInputBar(conDoorRiddleOne, trama, setHero("src/main/resources/Images/hero.png"), null, 1, 0, true);
        isHero = true;
        conDoorRiddleOne.add(doorRiddleOnePage);
        theGame.setContentPane(conDoorRiddleOne);
        engine.setThisRoom(sovranoInvisibile);
        panelCorrente = doorRiddleOnePage;
        theGame.setVisible(true);
    }

    /**
     * Metodo per la gestione della stanza porta dell'indovinello "fardello
     * leggero".
     *
     * @throws SQLException
     */
    public void fardelloleggeroPage() throws SQLException {
        Container conDoorRiddleTwo = new Container();
        isHero = false;
        isOther = false;
        JPanel doorRiddleTwoPage = initPanel("src/main/resources/Images/doorRiddle.png");
        Room fardelloLeggero = ConnectionDB.selectRoom("Fardello Leggero");
        String[] trama = {"C'è una pergamena sulla porta... C'è scritto : \n<<" + fardelloLeggero.getDescription() + ">>.\nPer aprire questa porta devo risolvere l'indovinello. Nel caso avessi bisogno di una mano so che mia madre potrà sentirmi ed aiutarmi.\nPS. Se ho bisogno di rileggere il testo posso sempre usare il comando rileggi."};
        engine.setItsARiddle(true);
        setInputBar(conDoorRiddleTwo, trama, setHero("src/main/resources/Images/hero.png"), null, 1, 0, true);
        isHero = true;
        conDoorRiddleTwo.add(doorRiddleTwoPage);
        theGame.setContentPane(conDoorRiddleTwo);
        engine.setThisRoom(fardelloLeggero);
        panelCorrente = doorRiddleTwoPage;
        theGame.setVisible(true);
    }

    /**
     * Metodo per la costruzione del frame del gioco.
     *
     * @return
     */
    public JFrame initFrame() {
        JFrame frame = new JFrame();
        frame.setDefaultCloseOperation(JFrame.EXIT_ON_CLOSE);
        frame.setSize(1120, 680);
        frame.setResizable(false);
        frame.setLayout(null);
        Dimension dimension = Toolkit.getDefaultToolkit().getScreenSize();
        int x = (int) ((dimension.getWidth() - frame.getWidth()) / 2);
        int y = (int) ((dimension.getHeight() - frame.getHeight()) / 2);
        frame.setLocation(x, y);
        return frame;
    }

    /**
     * Metodo per la costruzione di ogni panel.
     *
     * @param path
     * @return
     */
    public JPanel initPanel(String path) {
        JPanel panel = new JPanel();
        panel.setBounds(0, 0, 1120, 680);
        panel.setLayout(null);
        panel.add(setBackground(path));
        return panel;
    }

    /**
     * Metodo per la costruzione del background per i panel.
     *
     * @param path
     * @return
     */
    public JLabel setBackground(String path) {
        JLabel background = new JLabel();
        ImageIcon bgicon = new ImageIcon(path);
        Image bgimg = bgicon.getImage();
        Image bgresized = bgimg.getScaledInstance(1120, 680, java.awt.Image.SCALE_SMOOTH);
        bgicon = new ImageIcon(bgresized);
        background.setIcon(bgicon);
        background.setBounds(0, 0, 1120, 680);
        return background;
    }

    /**
     * Metodo per la costruzione dell'immagine dell'eroe lateralmente.
     *
     * @param path
     * @return
     */
    public JLabel setHero(String path) {
        JLabel hero = new JLabel();
        ImageIcon heroicon = new ImageIcon(path);
        Image heroimg = heroicon.getImage();
        Image heroresized = heroimg.getScaledInstance(250, 350, java.awt.Image.SCALE_SMOOTH);
        heroicon = new ImageIcon(heroresized);
        hero.setIcon(heroicon);
        hero.setBounds(60, 25, 250, 350);
        return hero;
    }

    /**
     * Metodo per la costruzione dell'immagine dell'eroe centrato.
     *
     * @param path
     * @return
     */
    public JLabel setHeroCenter(String path) {
        JLabel herocenter = new JLabel();
        ImageIcon heroicon = new ImageIcon(path);
        Image heroimg = heroicon.getImage();
        Image heroresized = heroimg.getScaledInstance(275, 375, java.awt.Image.SCALE_SMOOTH);
        heroicon = new ImageIcon(heroresized);
        herocenter.setIcon(heroicon);
        herocenter.setBounds(400, 0, 275, 375);
        return herocenter;
    }

    /**
     * Metodo per la costruzione dell'immagine degli altri personaggi.
     *
     * @param path
     * @return
     */
    public JLabel setOther(String path) {
        JLabel other = new JLabel();
        ImageIcon othericon = new ImageIcon(path);
        Image otherimg = othericon.getImage();
        Image otherresized = otherimg.getScaledInstance(200, 280, java.awt.Image.SCALE_SMOOTH);
        othericon = new ImageIcon(otherresized);
        other.setIcon(othericon);
        other.setBounds(850, 95, 200, 280);
        return other;
    }

    /**
     * Metodo per la configurazione standard di ogni panel.
     *
     * @param con
     * @param text
     * @param heroimg
     * @param otherimg
     * @param cont
     * @param i
     * @param writeable
     */
    public void setInputBar(Container con, String[] text, JLabel heroimg, JLabel otherimg, int cont, int i, boolean writeable) {
        JTextArea dialog = new JTextArea();
        JTextArea inputLine = new JTextArea();

        if (heroimg != null) {
            con.add(heroimg);
        }

        if (otherimg != null) {
            con.add(otherimg);
        }

        JButton clearDialog = new JButton("HIDE");
        clearDialog.setBounds(975, 475, 75, 50);
        clearDialog.setBackground(Color.black);
        clearDialog.setForeground(Color.white);
        Border border = BorderFactory.createLineBorder(Color.white);
        clearDialog.setBorder(BorderFactory.createCompoundBorder(border, BorderFactory.createEmptyBorder(10, 10, 10, 10)));
        clearDialog.setFocusable(false);
        clearDialog.setVisible(true);
        con.add(clearDialog);

        dialog.setBounds(50, 375, 1000, 150);
        dialog.setBackground(Color.black);
        dialog.setForeground(Color.white);
        dialog.setFont(new Font("verdana", Font.PLAIN, 14));
        dialog.setEditable(false);
        dialog.setLineWrap(true);
        dialog.getCaret().setVisible(false);
        border = BorderFactory.createLineBorder(Color.white);
        dialog.setBorder(BorderFactory.createCompoundBorder(border, BorderFactory.createEmptyBorder(10, 10, 10, 10)));
        dialog.setText(text[i]);
        dialog.setVisible(true);
        con.add(dialog);

        JButton clearInput = new JButton("CLEAR");
        clearInput.setBounds(50, 535, 75, 30);
        clearInput.setBackground(Color.white);
        clearInput.setForeground(Color.black);
        border = BorderFactory.createLineBorder(Color.black);
        clearInput.setBorder(BorderFactory.createCompoundBorder(border, BorderFactory.createEmptyBorder(10, 10, 10, 10)));
        clearInput.setFocusable(false);
        clearInput.setVisible(true);
        clearInput.addActionListener((ActionEvent e) -> inputLine.setText(""));
        con.add(clearInput);

        JTextField promptStyle = new JTextField(">");
        promptStyle.setBounds(130, 535, 25, 30);
        promptStyle.setBackground(Color.black);
        promptStyle.setForeground(Color.white);
        promptStyle.setFont(new Font("verdana", Font.PLAIN, 12));
        promptStyle.setEnabled(false);
        promptStyle.getCaret().setVisible(false);
        border = BorderFactory.createLineBorder(Color.white);
        promptStyle.setBorder(BorderFactory.createCompoundBorder(border, BorderFactory.createEmptyBorder(0, 5, 0, 0)));
        promptStyle.setVisible(true);
        con.add(promptStyle);

        inputLine.setBounds(130, 535, 840, 30);
        inputLine.setBackground(Color.black);
        inputLine.setForeground(Color.white);
        inputLine.setFont(new Font("verdana", Font.PLAIN, 12));
        border = BorderFactory.createLineBorder(Color.white);
        inputLine.setBorder(BorderFactory.createCompoundBorder(border, BorderFactory.createEmptyBorder(5, 30, 0, 0)));
        inputLine.getInputMap().put(KeyStroke.getKeyStroke("ctrl C"), "none");
        inputLine.getInputMap().put(KeyStroke.getKeyStroke("ctrl X"), "none");
        inputLine.getInputMap().put(KeyStroke.getKeyStroke("ctrl V"), "none");
        inputLine.setComponentPopupMenu(null);
        con.add(inputLine);
        inputLine.getDocument().addDocumentListener(new DocumentListener() {
            @Override
            public void insertUpdate(DocumentEvent e) {
                textInputLine = inputLine.getText();
            }

            @Override
            public void removeUpdate(DocumentEvent e) {
                textInputLine = inputLine.getText();
            }

            @Override
            public void changedUpdate(DocumentEvent e) {
                textInputLine = inputLine.getText();
            }
        });
        if (engine.AreWeBattling()) {
            inputLine.setText(textInputLine);
        }

        JButton exeInput = new JButton("EXE");
        exeInput.setBounds(975, 535, 75, 30);
        exeInput.setBackground(Color.white);
        exeInput.setForeground(Color.black);
        border = BorderFactory.createLineBorder(Color.black);
        exeInput.setBorder(BorderFactory.createCompoundBorder(border, BorderFactory.createEmptyBorder(10, 10, 10, 10)));
        exeInput.setFocusable(false);
        exeInput.setVisible(true);
        Action exeAction = new AbstractAction() {
            @Override
            public void actionPerformed(ActionEvent exe) {
                textInputLine = "";
                try {
                    if (!engine.getHero().getName().equals("")) {
                        if (!engine.isItARiddle()) {
                            parser.setS(inputLine.getText());
                            parser.wordsRecognizer();
                            try {
                                parser.isAValidCommand();
                            } catch (InterruptedException ex) {
                                JOptionPane.showMessageDialog(getFrame(), "Errore nell'inserimento comando", "Alert", JOptionPane.ERROR_MESSAGE);
                            }
                            parser.setS("");
                            dialog.setVisible(true);
                            if (heroimg != null) {
                                heroimg.setVisible(true);
                            }
                            if (otherimg != null) {
                                otherimg.setVisible(true);
                            }
                            clearDialog.setVisible(true);
                        } else {
                            if (engine.getThisRoom().getName().equals("Sovrano Invisibile")) {
                                String in = inputLine.getText().toLowerCase();
                                if (in.contains("tempo")) {
                                    engine.setRiddleOneSolved(true);
                                    engine.setItsARiddle(false);
                                    String[] output = {"La porta si è aperta magicamente! Possiamo proseguire adesso."};
                                    parser.output(output);
                                    new Movement().new CaricamentoSegretedaRiddle().start();
                                } else if (in.equals("sud") || (in.contains("south")) || in.equals("vai a sud") || in.equals("vai sud")) {
                                    engine.setItsARiddle(false);
                                    parser.setS(inputLine.getText());
                                    parser.wordsRecognizer();
                                    try {
                                        parser.isAValidCommand();
                                    } catch (InterruptedException ex) {
                                        JOptionPane.showMessageDialog(getFrame(), "Errore nell'inserimento del comando", "Alert", JOptionPane.ERROR_MESSAGE);
                                    }
                                    parser.setS("");
                                } else if ((in.contains("rileggi")) || (in.contains("reread")) || (in.contains("ricorda")) || (in.contains("testo"))) {
                                    parser.setS(inputLine.getText());
                                    parser.wordsRecognizer();
                                    try {
                                        parser.isAValidCommand();
                                    } catch (InterruptedException ex) {
                                        JOptionPane.showMessageDialog(getFrame(), "Errore nell'inserimento del comando", "Alert", JOptionPane.ERROR_MESSAGE);
                                    }
                                    parser.setS("");
                                } else {
                                    String[] output = {"La porta non si apre... La risposta non è questa quindi..."};
                                    parser.output(output);
                                }
                            } else if (engine.getThisRoom().getName().equals("Fardello Leggero")) {
                                String in = inputLine.getText().toLowerCase();
                                if (in.contains("respiro")) {
                                    engine.setRiddleTwoSolved(true);
                                    engine.setItsARiddle(false);
                                    String[] output = {"La porta si è aperta magicamente! Possiamo proseguire adesso."};
                                    parser.output(output);
                                    new Movement().new CaricamentoSegretedaRiddle().start();
                                } else if ((in.contains("rileggi")) || (in.contains("reread")) || (in.contains("ricorda")) || (in.contains("testo"))) {
                                    parser.setS(inputLine.getText());
                                    parser.wordsRecognizer();
                                    try {
                                        parser.isAValidCommand();
                                    } catch (InterruptedException ex) {
                                        JOptionPane.showMessageDialog(getFrame(), "Errore nell'inserimento del comando", "Alert", JOptionPane.ERROR_MESSAGE);
                                    }
                                    parser.setS("");
                                } else if (in.equals("est") || (in.contains("east")) || in.equals("vai a est") || in.equals("vai est")) {
                                    engine.setItsARiddle(false);
                                    parser.setS(inputLine.getText());
                                    parser.wordsRecognizer();
                                    try {
                                        parser.isAValidCommand();
                                    } catch (InterruptedException ex) {
                                        JOptionPane.showMessageDialog(getFrame(), "Errore nell'inserimento del comando", "Alert", JOptionPane.ERROR_MESSAGE);
                                    }
                                    parser.setS("");
                                } else {
                                    String[] output = {"La porta non si apre... La risposta non è questa quindi..."};
                                    parser.output(output);
                                }
                            }
                        }
                    } else {
                        if (!inputLine.getText().isBlank() || !inputLine.getText().isEmpty()) {
                            engine.getHero().setName(inputLine.getText());
                            clearDialog.setText(">>");
                            dialog.setText(inputLine.getText() + ", è proprio un bel nome!\nQualora ne avessi bisogno usa il comando help/aiuto/-h per visualizzare i comandi.\nE adesso diamo inizio alla nostra magica avventura!");
                            clearInput.setEnabled(false);
                            promptStyle.setVisible(true);
                            inputLine.setEnabled(false);
                            exeInput.setEnabled(false);
                            dialog.setVisible(true);
                            SwingUtilities.invokeLater(() -> {
                                clearDialog.setText(">>");
                                clearDialog.setVisible(true);
                                clearDialog.revalidate();
                                clearDialog.repaint();
                            });
                            if (heroimg != null) {
                                heroimg.setVisible(true);
                            }
                            clearDialog.addActionListener((ActionEvent ev) -> inizioPage(3, 0));
                        } else {
                            dialog.setText("Non puoi chiamarti  . Inserisci un nome valido!");
                            dialog.setVisible(true);
                            if (heroimg != null) {
                                heroimg.setVisible(true);
                            }
                            if (otherimg != null) {
                                otherimg.setVisible(true);
                            }
                        }
                    }
                    inputLine.setText("");
                } catch (SQLException ex) {
                    JOptionPane.showMessageDialog(getFrame(), "Errore nel ritrovamento della stanza", "Alert", JOptionPane.ERROR_MESSAGE);
                }
            }
        };
        exeInput.addActionListener(exeAction);
        inputLine.getInputMap(JComponent.WHEN_FOCUSED).put(KeyStroke.getKeyStroke("ENTER"), "exe");
        inputLine.getActionMap().put("exe", exeAction);

        if (engine.isGoodEnd()) {
            if (cont == 1) {
                clearDialog.addActionListener((ActionEvent e) -> {
                    dialog.setVisible(false);
                    clearDialog.setVisible(false);
                    if (heroimg != null) {
                        heroimg.setVisible(false);
                    }
                    if (otherimg != null) {
                        otherimg.setVisible(false);
                    }
                });
            } else if (cont > 1) {
                int cond = cont - 1;
                int icre = i + 1;
                clearDialog.addActionListener((ActionEvent eve) -> finalScene(cond, icre));
            }
            if (cont > 1) {
                clearDialog.setText(">>");
            }
        }

        if (engine.isFinalBattle()) {
            if (cont == 1) {
                clearDialog.addActionListener((ActionEvent e) -> {
                    dialog.setVisible(false);
                    clearDialog.setVisible(false);
                    if (heroimg != null) {
                        heroimg.setVisible(false);
                    }
                    if (otherimg != null) {
                        otherimg.setVisible(false);
                    }
                });
                engine.setAreWeBattle(true);
            } else if (cont > 1) {
                int cond = cont - 1;
                int icre = i + 1;
                clearDialog.addActionListener((ActionEvent eve) -> {
                    switch (i) {
                        case 0:
                            try {
                                isOther = true;
                                otherPath = "src/main/resources/Images/flamme.png";
                                saladeltronoPage(cond, icre, setOther(otherPath));
                            } catch (SQLException ex) {
                                JOptionPane.showMessageDialog(getFrame(), "Errore nel ritrovamento della stanza", "Alert", JOptionPane.ERROR_MESSAGE);
                            }
                            break;
                        case 1:
                            try {
                                isOther = true;
                                otherPath = "src/main/resources/Images/flamme.png";
                                saladeltronoPage(cond, icre, setOther(otherPath));
                            } catch (SQLException ex) {
                                JOptionPane.showMessageDialog(getFrame(), "Errore nel ritrovamento della stanza", "Alert", JOptionPane.ERROR_MESSAGE);
                            }
                            break;
                        default:
                            try {
                                isOther = true;
                                otherPath = "src/main/resources/Images/gaito.png";
                                saladeltronoPage(cond, icre, setOther(otherPath));
                            } catch (SQLException ex) {
                                JOptionPane.showMessageDialog(getFrame(), "Errore nel ritrovamento della stanza", "Alert", JOptionPane.ERROR_MESSAGE);
                            }
                            break;
                    }
                });
            }
            if (cont > 1) {
                clearDialog.setText(">>");
            }
        } else if (!engine.isGoodEnd()) {
            if (cont == 1) {
                clearDialog.addActionListener((ActionEvent e) -> {
                    dialog.setVisible(false);
                    clearDialog.setVisible(false);
                    if (heroimg != null) {
                        heroimg.setVisible(false);
                    }
                    if (otherimg != null) {
                        otherimg.setVisible(false);
                    }
                });
            } else if (cont > 1) {
                int cond = cont - 1;
                int icre = i + 1;
                clearDialog.addActionListener((ActionEvent eve) -> inizioPage(cond, icre));
            }
            if (cont > 1) {
                clearDialog.setText(">>");
                clearDialog.setVisible(true);
            }
        }

        if (!writeable) {
            clearInput.setEnabled(false);
            promptStyle.setVisible(true);
            inputLine.setEnabled(false);
            exeInput.setEnabled(false);
        }

        if (engine.AreWeBattling()) {
            clearDialog.setText("GRIMOIRE");
            clearDialog.setBounds(960, 475, 90, 50);
            clearDialog.setVisible(true);
            clearDialog.addActionListener((ActionEvent eve) -> InventoryOfSpellCmd.action(engine.getMyInvOfSpell()));
        }

        if (engine.isItARiddle()) {
            clearDialog.setText("AIUTO FLAMME");
            clearDialog.setBounds(880, 475, 170, 50);
            clearDialog.setVisible(true);
            clearDialog.addActionListener((ActionEvent eve) -> {
                try {
                    new HelpServer().start();
                    String result = engine.requestHelp(engine.getThisRoom().getName());
                    String[] output = {result};
                    parser.output(output);
                } catch (Exception event1) {
                    JOptionPane.showMessageDialog(getFrame(), "Errore nel server", "Alert", JOptionPane.ERROR_MESSAGE);
                }
            });
        }
        con.add(exeInput);

        JButton saveButton = setButtonIcon("src/main/resources/Images/saveButton.png", 1030, 30);
        saveButton.addActionListener((ActionEvent e) -> {
            if (!engine.getHero().getName().equals("") && panelCorrente != inizioPage) {
                if (!engine.isGoodEnd()) {
                    if (!engine.AreWeBattling()) {
                        SaveCmd.action(engine, MagicAdventureSwing.this);
                    } else {
                        JOptionPane.showMessageDialog(theGame, "Non puoi salvare. Stiamo combattendo!", "Alert", JOptionPane.ERROR_MESSAGE);
                    }
                } else {
                    JOptionPane.showMessageDialog(theGame, "Non c'è bisogno di salvare ora. Hai sconfitto Gaito!", "Alert", JOptionPane.ERROR_MESSAGE);
                }
            } else {
                JOptionPane.showMessageDialog(theGame, "Finisci l'introduzione per poter salvare!", "Alert", JOptionPane.ERROR_MESSAGE);
            }
        });
        con.add(saveButton);

        JButton exitButton = setButtonIcon("src/main/resources/Images/exitButton.png", 1065, 33);
        exitButton.addActionListener((ActionEvent e) -> {
            if (!engine.getHero().getName().equals("") && panelCorrente != inizioPage) {
                if (!engine.isGoodEnd()) {
                    if (!engine.AreWeBattling()) {
                        int conferma = JOptionPane.showConfirmDialog(theGame, "Vuoi salvare prima di uscire?", "SAVE", 0, 3, null);
                        if (conferma == 0) {
                            SaveCmd.action(engine, MagicAdventureSwing.this);
                        }
                        new EndCmd().new returnStartPage().start();
                    } else {
                        JOptionPane.showMessageDialog(theGame, "Non puoi abbandonare. Stiamo combattendo!", "Alert", JOptionPane.ERROR_MESSAGE);
                    }
                } else {
                    JOptionPane.showMessageDialog(theGame, "Non c'è bisogno di uscire ora. Hai sconfitto Gaito!", "Alert", JOptionPane.ERROR_MESSAGE);
                }
            } else {
                JOptionPane.showMessageDialog(theGame, "Finisci l'introduzione per poter uscire!", "Alert", JOptionPane.ERROR_MESSAGE);
            }
        });
        con.add(exitButton);
    }

    /**
     * Metodo per la costruzione dei pulsanti iniziali nel menu.
     *
     * @param text
     * @return
     */
    public JButton startButton(String text) {
        JButton button = new JButton(text);
        button.setBackground(Color.WHITE);
        button.setForeground(Color.ORANGE);
        button.setFocusable(false);
        return button;
    }

    /**
     * Metodo per la costruzione dei pulsanti laterali di uscita e salvataggio.
     *
     * @param path
     * @param offset
     * @param dimension
     * @return
     */
    public JButton setButtonIcon(String path, int offset, int dimension) {
        JButton button = new JButton();
        ImageIcon icon = new ImageIcon(path);
        Image img = icon.getImage();
        Image imgresized = img.getScaledInstance(dimension, dimension, java.awt.Image.SCALE_SMOOTH);
        icon = new ImageIcon(imgresized);
        button.setIcon(icon);
        button.setBounds(offset, 600, dimension, dimension);
        button.setFocusable(false);
        button.setBackground(Color.WHITE);
        button.setBorder(null);
        button.setContentAreaFilled(false);
        return button;
    }

    /**
     * Getter del frame del gioco.
     *
     * @return
     */
    public JFrame getFrame() {
        return this.theGame;
    }

    /**
     * Setter del frame del gioco.
     *
     * @param theGame
     */
    public void setTheGame(JFrame theGame) {
        this.theGame = theGame;
    }

    /**
     * Getter del panel corrente.
     *
     * @return
     */
    public JPanel getPanelCorrente() {
        return panelCorrente;
    }

    /**
     * Setter del panel corrente.
     *
     * @param panelCorrente
     */
    public void setPanelCorrente(JPanel panelCorrente) {
        this.panelCorrente = panelCorrente;
    }

    /**
     * Getter per sapere se è presente l'eroe nella scena.
     *
     * @return
     */
    public boolean IsHero() {
        return isHero;
    }

    /**
     * Setter per impostare se è presente l'eroe nella scena.
     *
     * @param isHero
     */
    public void setIsHero(boolean isHero) {
        this.isHero = isHero;
    }

    /**
     * Getter per sapere se è presente l'altro personaggio nella scena.
     *
     * @return
     */
    public boolean IsOther() {
        return isOther;
    }

    /**
     * Setter per impostare se è presente l'altro personaggio nella scena.
     *
     * @param isOther
     */
    public void setIsOther(boolean isOther) {
        this.isOther = isOther;
    }

    /**
     * Getter per sapere il path dell'immagine del personaggio secondario.
     *
     * @return
     */
    public String getOtherPath() {
        return otherPath;
    }

    /**
     * Setter per impostare il path dell'immagine del personaggio secondario.
     *
     * @param otherPath
     */
    public void setOtherPath(String otherPath) {
        this.otherPath = otherPath;
    }
}
