package uniba.map.magicadventure.dynamics;

import java.sql.SQLException;
import uniba.map.magicadventure.characters.Actor;
import java.util.Random;
import javax.swing.JOptionPane;
import uniba.map.magicadventure.database.ConnectionDB;
import static uniba.map.magicadventure.MagicAdventure.engine;
import static uniba.map.magicadventure.MagicAdventure.mas;
import static uniba.map.magicadventure.MagicAdventure.parser;
import uniba.map.magicadventure.types.SpellATK;
import uniba.map.magicadventure.types.SpellDEF;

/**
 * Thread per la gestione del nemico finale.
 */
public class FinalBattle extends Thread {

    private final Actor villain = new Actor("Gaito", 1000, 1000);
    private boolean barrieraOscuraDone = false;
    private int evocazionePossible = 3;
    private final Actor hero = engine.getHero();
    private SpellDEF barriera = null;

    /**
     * Esecuzione del thread.
     */
    @Override
    public void run() {
        mas.setIsHero(true);
        mas.setIsOther(true);
        mas.setOtherPath("src/main/resources/Images/gaito.png");
        engine.setAreWeBattle(true);
        if (hero.getHP() > 0 && villain.getHP() > 0) {
            try {
                atkHero();
            } catch (SQLException ex) {
                JOptionPane.showMessageDialog(mas.getFrame(), "Errore nell'attesa", "Alert", JOptionPane.ERROR_MESSAGE);
            }
        }
        if (hero.getHP() <= 0) {
            parser.setGaito(null);
            mas.deadScene();
        } else if (villain.getHP() <= 0) {
            parser.setGaito(null);
            parser.setBarriera(null);
            engine.setAreWeBattle(false);
            engine.setFinalBattle(false);
            engine.setGoodEnd(true);
            try {
                Thread.sleep(2000);
            } catch (InterruptedException ex) {
                JOptionPane.showMessageDialog(mas.getFrame(), "Errore nell'attesa", "Alert", JOptionPane.ERROR_MESSAGE);
            }
            mas.finalScene(5, 0);
        }

    }

    /**
     * Metodo per la gestione del nemico affrontato e dell'attacco dell'eroe.
     *
     * @throws SQLException
     */
    public void atkHero() throws SQLException {
        if (hero.getHP() > 0 && villain.getHP() > 0) {
            if (barriera == null) {
                parser.setGaito(villain);
            } else {
                parser.setBarriera(barriera);
            }
            try {
                Thread.sleep(6000);
            } catch (InterruptedException ex) {
                JOptionPane.showMessageDialog(mas.getFrame(), "Errore nell'attesa", "Alert", JOptionPane.ERROR_MESSAGE);
            }
            atkGaito();
        }
    }

    /**
     * Metodo per la gestione dell'attacco del nemico.
     *
     * @throws SQLException
     */
    public void atkGaito() throws SQLException {
        mas.setOtherPath("src/main/resources/Images/gaito.png");
        mas.setIsOther(true);
        if (hero.getHP() > 0 && villain.getHP() > 0) {
            if (barriera == null) {
                if (!barrieraOscuraDone && evocazionePossible < 3) {
                    evocazionePossible = evocazionePossible + 1;
                    Random r = new Random();
                    int n = r.nextInt(2);
                    switch (n) {
                        case 0:
                            cast(ConnectionDB.selectSpellATK("taglio di tenebra"));
                            break;
                        case 1:
                            cast(ConnectionDB.selectSpellDEF("barriera oscura"));
                            break;
                    }
                }
                if (!barrieraOscuraDone && evocazionePossible >= 3) {
                    Random r = new Random();
                    int n = r.nextInt(3);
                    switch (n) {
                        case 0:
                            cast(ConnectionDB.selectSpellATK("taglio di tenebra"));
                            break;
                        case 1:
                            cast(ConnectionDB.selectSpellDEF("barriera oscura"));
                            break;
                        case 2:
                            evocazionePossible = 0;
                            String[] out = {"Gaito sta invocando un nemico... Devo stare attento!"};
                            parser.output(out);
                            Battle battle = new Battle(randomEnemy());
                            battle.start();
                            try {
                                battle.join();
                            } catch (InterruptedException ex) {
                                JOptionPane.showMessageDialog(mas.getFrame(), "Errore nella generazione del nemico", "Alert", JOptionPane.ERROR_MESSAGE);
                            }
                            break;

                    }
                }
                if (barrieraOscuraDone && evocazionePossible < 3) {
                    evocazionePossible = evocazionePossible + 1;
                    cast(ConnectionDB.selectSpellATK("taglio di tenebra"));
                }
                if (barrieraOscuraDone && evocazionePossible >= 3) {
                    Random r = new Random();
                    int n = r.nextInt(2);
                    switch (n) {
                        case 0:
                            cast(ConnectionDB.selectSpellATK("taglio di tenebra"));
                            break;
                        case 1:
                            evocazionePossible = 0;
                            String[] out = {"Gaito sta invocando un nemico... Devo stare attento!"};
                            parser.output(out);
                            Battle battle = new Battle(randomEnemy());
                            battle.start();
                            try {
                                battle.join();
                            } catch (InterruptedException ex) {
                                JOptionPane.showMessageDialog(mas.getFrame(), "Errore nella generazione del nemico", "Alert", JOptionPane.ERROR_MESSAGE);
                            }
                            break;
                    }
                }
            } else {
                if (barriera.getLife() <= 0) {
                    barriera = null;
                    parser.setBarriera(null);
                    String[] out = {"La barriera è stata distrutta! Ora possiamo combattere contro Gaito!"};
                    parser.output(out);
                    barrieraOscuraDone = true;
                }
            }
            atkHero();
        }
    }

    /**
     * Metodo per il lancio dell'incantesimo del nemico finale.
     *
     * @param s
     */
    public void cast(SpellATK s) {
        hero.loseHP(s);
        int hpnow;
        if (hero.getHP() <= 0) {
            hpnow = 0;
        } else {
            hpnow = hero.getHP();
        }
        String[] out = {"OUCH! I miei HP scendono a: " + hpnow};
        parser.output(out);
    }

    /**
     * Metodo per il lancio dell'icnantesimo di difesa barriera da parte di
     * Gaito.
     *
     * @param s
     */
    public void cast(SpellDEF s) {
        String[] out = {"Sta innalzando una barriera! Dovrò prima distruggerla per poter attaccare Gaito!"};
        parser.output(out);
        barriera = s;
    }

    /**
     * Metodo per randomizzare il nemico evocato dal nemico finale.
     *
     * @return
     */
    public String randomEnemy() {
        Random r = new Random();
        int n = r.nextInt(3);
        switch (n) {
            case 0:
                return "spider";
            case 1:
                return "snake";
            case 2:
                return "bat";
            default:
                return "spider";
        }
    }
}
