package uniba.map.magicadventure.parser;

import java.awt.Container;
import java.sql.ResultSet;
import java.sql.SQLException;
import java.sql.Statement;
import java.util.List;
import java.util.Scanner;
import javax.swing.JLabel;

import uniba.map.magicadventure.implcommands.*;
import uniba.map.magicadventure.types.Command;
import uniba.map.magicadventure.characters.*;
import uniba.map.magicadventure.database.ConnectionDB;
import uniba.map.magicadventure.swing.Movement;
import uniba.map.magicadventure.types.SpellDEF;

import static uniba.map.magicadventure.MagicAdventure.engine;
import static uniba.map.magicadventure.MagicAdventure.mas;

/**
 * Classe per la gestione dell'interpretazione del gioco.
 */
public class Parser {

    private Spider sp = null;
    private Snake sn = null;
    private Bat ba = null;
    private Actor gaito = null;
    private SpellDEF barriera = null;
    private String s = "";
    private String comando = "";
    private Scanner SCAN;
    private List<Command> commands = engine.getCommands();

    /**
     * Metodo per l'interpretazione del comando.
     *
     * @throws SQLException
     */
    public void wordsRecognizer() throws SQLException {
        comando = "";
        if (!s.equals("")) {
            SCAN = new Scanner(s);
            String string;
            SCAN.useDelimiter("['\\s]");
            SCAN.tokens();
            while (SCAN.hasNext()) {
                string = SCAN.next();
                string = string.toLowerCase();
                for (Command c : commands) {
                    if (string.equals(c.getName()) || c.getAlias().contains(string)) {
                        comando = c.getName() + " " + comando;
                        s = s.replace(string + " ", "");
                    }
                }
            }

            String sql = "SELECT * FROM ITEM, ALIAS where ALIAS.IDITEM=ITEM.ID;";
            Statement statement = ConnectionDB.connection.createStatement();
            ResultSet resultSet = statement.executeQuery(sql);
            while (resultSet.next()) {
                if (s.contains(resultSet.getString("ITEM.NAME")) || s.contains(resultSet.getString("ALIAS.NAME"))) {
                    comando = comando + resultSet.getString("ITEM.NAME") + " ";
                }
            }

            sql = "SELECT * FROM ROOM;";
            statement = ConnectionDB.connection.createStatement();
            resultSet = statement.executeQuery(sql);
            while (resultSet.next()) {
                if (s.contains(resultSet.getString("NAME"))) {
                    comando = comando + resultSet.getString("NAME") + " ";
                }
            }

            sql = "SELECT * FROM SPELLATK;";
            statement = ConnectionDB.connection.createStatement();
            resultSet = statement.executeQuery(sql);
            while (resultSet.next()) {
                if (s.contains(resultSet.getString("NAME"))) {
                    comando = comando + resultSet.getString("NAME") + " ";
                }
            }

            sql = "SELECT * FROM SPELLDEF;";
            statement = ConnectionDB.connection.createStatement();
            resultSet = statement.executeQuery(sql);
            while (resultSet.next()) {
                if (s.contains(resultSet.getString("NAME"))) {
                    comando = comando + resultSet.getString("NAME") + " ";
                }
            }
        }
    }

    /**
     * Metodo per l'esecuzione dei comandi scritti dall'utente.
     *
     * @throws SQLException
     * @throws InterruptedException
     */
    public void isAValidCommand() throws SQLException, InterruptedException {
        boolean flag = false;
        String regex = "['\\s]";
        if (!comando.equals("")) {
            String[] myArray = comando.split(regex);
            String oggetto = s.toLowerCase();
            for (Command c : commands) {
                if (myArray[0].equals(c.getName()) || c.getAlias().contains(myArray[0])) {
                    flag = true;
                    if (!engine.AreWeBattling()) {
                        switch (c.getType()) {
                            case END:
                                new EndCmd().action();
                                break;
                            case INVENTORY:
                                InventoryCmd.action(engine.getMyInv());
                                break;
                            case GRIMOIRE:
                                InventoryOfSpellCmd.action(engine.getMyInvOfSpell());
                                break;
                            case NORTH:
                                NorthCmd.action(engine.getThisRoom());
                                break;
                            case SOUTH:
                                SouthCmd.action(engine.getThisRoom());
                                break;
                            case WEST:
                                WestCmd.action(engine.getThisRoom());
                                break;
                            case EAST:
                                EastCmd.action(engine.getThisRoom());
                                break;
                            case LOOK:
                                if (oggetto.equals(engine.getThisRoom().getName().toLowerCase())) {
                                    LookCmd.action(engine.getThisRoom());
                                } else if (oggetto.equals("") || oggetto.equals(myArray[0]) || c.getAlias().contains(oggetto)) {
                                    System.out.println(oggetto);
                                    String[] out = {"Devo sapere quale stanza devo osservare!"};
                                    output(out);
                                } else {
                                    System.out.println(oggetto);
                                    String[] out = {"Non posso vedere oltre i muri! Non sono in quella stanza."};
                                    output(out);
                                }
                                break;
                            case PICK:
                                PickCmd.action(oggetto, engine.getThisRoom(), engine.getMyInv());
                                break;
                            case SHOWHP:
                                ShowHPCmd.action(engine.getHero());
                                break;
                            case DRINK:
                                DrinkCmd.action(oggetto, engine.getMyInv());
                                break;
                            case READ:
                                ReadCmd.action(oggetto, engine.getThisRoom(), engine.getMyInvOfSpell(), engine.getMyInv());
                                break;
                            case CAST:
                                String[] out = {"Non c'è alcun nemico a cui lanciare l'incantesimo."};
                                output(out);
                                break;
                            case SAVE:
                                SaveCmd.action(engine, mas);
                                break;
                            case HELP:
                                HelpCmd.action();
                                break;
                            case CURRENTROOM:
                                CurrentRoomCmd.action();
                                break;
                            case REREAD:
                                if (!engine.isItARiddle()) {
                                    String[] output = {"Posso rileggere il testo dell'indovinello solo se sono davanti alla porta dell'indovinello."};
                                    output(output);
                                } else {
                                    String[] output = {engine.getThisRoom().getDescription()};
                                    output(output);
                                }
                                break;
                            default:
                                String[] output = {"Non ho capito. Prova a riscriverlo!"};
                                output(output);
                                break;
                        }
                    } else {
                        switch (c.getType()) {
                            case CAST:
                                if (sp != null) {
                                    CastCmd.action(oggetto, engine.getMyInvOfSpell(), sp);
                                } else {
                                    if (sn != null) {
                                        CastCmd.action(oggetto, engine.getMyInvOfSpell(), sn);
                                    } else {
                                        if (ba != null) {
                                            CastCmd.action(oggetto, engine.getMyInvOfSpell(), ba);
                                        } else {
                                            if (barriera != null) {
                                                CastCmd.action(oggetto, engine.getMyInvOfSpell(), barriera);
                                            } else {
                                                if (gaito != null) {
                                                    CastCmd.action(oggetto, engine.getMyInvOfSpell(), gaito);
                                                }
                                            }
                                        }
                                    }
                                }
                                break;
                            default:
                                String[] out = {"Che stai facendo? Siamo nel bel mezzo di un combattimento! Lancia un incantesimo."};
                                output(out);
                                break;
                        }
                    }
                }
            }
        }
        if (!flag) {
            String[] out = {"Non ho capito. Prova a riscriverlo!"};
            output(out);
        }
    }

    /**
     * Getter della stringa scritta dall'utente
     *
     * @return
     */
    public String getS() {
        return s;
    }

    /**
     * Setter della stringa scritta dall'utente.
     *
     * @param s
     */
    public void setS(String s) {
        this.s = s;
    }

    /**
     * Getter del nemico ragno.
     *
     * @return
     */
    public Spider getSp() {
        return sp;
    }

    /**
     * Setter del nemico ragno.
     *
     * @param sp
     */
    public void setSp(Spider sp) {
        this.sp = sp;
    }

    /**
     * Getter del nemico serpente.
     *
     * @return
     */
    public Snake getSn() {
        return sn;
    }

    /**
     * Setter del nemico serpente.
     *
     * @param sn
     */
    public void setSn(Snake sn) {
        this.sn = sn;
    }

    /**
     * Getter del nemico pipistrello.
     *
     * @return
     */
    public Bat getBa() {
        return ba;
    }

    /**
     * Setter del nemico pipistrello.
     *
     * @param ba
     */
    public void setBa(Bat ba) {
        this.ba = ba;
    }

    /**
     * Getter del nemico finale.
     *
     * @return
     */
    public Actor getGaito() {
        return gaito;
    }

    /**
     * Setter del nemico finale.
     *
     * @param gaito
     */
    public void setGaito(Actor gaito) {
        this.gaito = gaito;
    }

    /**
     * Getter dell'incantesimo di difesa effettuata dal nemico finale.
     *
     * @return
     */
    public SpellDEF getBarriera() {
        return barriera;
    }

    /**
     * Setter dell'incantesimo di difesa effettuata dal nemico finale.
     *
     * @param barriera
     */
    public void setBarriera(SpellDEF barriera) {
        this.barriera = barriera;
    }

    /**
     * Getter dei comandi possibili.
     */
    public void setComandi() {
        this.commands = engine.getCommands();
    }

    /**
     * Metodo per la scrittura di messaggu nella textarea, potendo poi inserire
     * comandi.
     *
     * @param text
     */
    public void output(String[] text) {
        Container con = new Container();
        JLabel hero;
        JLabel other;
        if (mas.IsHero()) {
            hero = mas.setHero("src/main/resources/Images/hero.png");
        } else {
            hero = null;
        }
        if (mas.IsOther()) {
            other = mas.setOther(mas.getOtherPath());
        } else {
            other = null;
        }
        mas.setInputBar(con, text, hero, other, 1, 0, true);

        con.add(mas.getPanelCorrente());
        mas.getFrame().setContentPane(con);
        mas.getFrame().setVisible(true);
    }

    /**
     * Metodo per la scrittura di messaggu nella textarea, non potendo poi
     * inserire comandi.
     *
     * @param text
     */
    public void outputUnWriteble(String[] text) {
        Container con = new Container();
        JLabel hero;
        JLabel other;
        if (mas.IsHero()) {
            hero = mas.setHero("src/main/resources/Images/hero.png");
        } else {
            hero = null;
        }
        if (mas.IsOther()) {
            other = mas.setOther(mas.getOtherPath());
        } else {
            other = null;
        }
        mas.setInputBar(con, text, hero, other, 1, 0, false);

        con.add(mas.getPanelCorrente());
        mas.getFrame().setContentPane(con);
        mas.getFrame().setVisible(true);
    }

    /**
     * Metodo per l'indirizzamento delle stanze.
     *
     * @param name
     */
    public void direction(String name) {
        switch (name) {
            case "sala grande":
                new Movement().new CaricamentoSalaGrande().start();
                break;
            case "voliera":
                new Movement().new CaricamentoVoliera().start();
                break;
            case "cucina":
                new Movement().new CaricamentoCucina().start();
                break;
            case "segrete":
                new Movement().new CaricamentoSegrete().start();
                break;
            case "terme":
                new Movement().new CaricamentoTerme().start();
                break;
            case "armeria":
                new Movement().new CaricamentoArmeria().start();
                break;
            case "cella dei veleni":
                new Movement().new CaricamentoCellaVeleni().start();
                break;
            case "stanze della servitu":
                new Movement().new CaricamentoStanzeServitu().start();
                break;
            case "osservatorio":
                new Movement().new CaricamentoOsservatorio().start();
                break;
            case "biblioteca":
                new Movement().new CaricamentoBiblioteca().start();
                break;
            case "serra":
                new Movement().new CaricamentoSerra().start();
                break;
            case "magazzino delle reliquie":
                new Movement().new CaricamentoMagazzReliquie().start();
                break;
            case "sala del tesoro":
                new Movement().new CaricamentoSalaTesoroAperta().start();
                break;
            case "sala del trono":
                new Movement().new CaricamentoSalaTrono().start();
                break;
            default:
                String[] out = {"Non c'è nessuna porta lì, non puoi attraversare i muri!"};
                output(out);
                break;
        }
    }
}
