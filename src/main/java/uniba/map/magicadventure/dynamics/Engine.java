package uniba.map.magicadventure.dynamics;

import java.io.BufferedReader;
import java.io.IOException;
import java.io.InputStreamReader;
import java.io.PrintWriter;
import java.net.Socket;
import java.sql.SQLException;
import java.util.ArrayList;
import java.util.List;
import java.io.Serializable;
import javax.swing.JOptionPane;

import uniba.map.magicadventure.characters.Actor;
import uniba.map.magicadventure.database.ConnectionDB;
import uniba.map.magicadventure.types.Command;
import uniba.map.magicadventure.types.CommandType;
import uniba.map.magicadventure.datastructures.Inventory;
import uniba.map.magicadventure.datastructures.InventoryOfSpell;
import uniba.map.magicadventure.types.Room;
import uniba.map.magicadventure.types.SpellATK;
import uniba.map.magicadventure.types.SpellDEF;

import static uniba.map.magicadventure.MagicAdventure.mas;

/**
 * Classe per la gestione della meccanica del gioco.
 */
public class Engine implements Serializable {

    private static final long serialVersionUID = 1L;
    private Actor hero;
    private Room thisRoom;
    private Inventory myInv;
    private boolean areWeBattle = false;
    private boolean itsARiddle = false;
    private transient final List<Command> commands = setComandi();
    private boolean riddleOneSolved = false;
    private boolean riddleTwoSolved = false;
    private boolean salaTronoLocked = true;
    private boolean finalBattle = false;
    private boolean goodEnd = false;

    /**
     * Costruttore di Engine con inizializzazione dell'eroe, della stanza e
     * dell'inventario.
     */
    public Engine() {
        this.hero = new Actor("", 300, 300);
        this.thisRoom = new Room();
        this.myInv = new Inventory();
    }

    /**
     * Getter dell'eroe.
     *
     * @return
     */
    public Actor getHero() {
        return hero;
    }

    /**
     * Getter della stanza corrente.
     *
     * @return
     */
    public Room getThisRoom() {
        return thisRoom;
    }

    /**
     * Metodo per l'inizializzazione del grimorio dell'eroe con tre incantesimi.
     */
    public void setFirstSpells() {
        try {
            SpellATK impatto = ConnectionDB.selectSpellATK("impatto");
            hero.setIncantesimo(impatto);
            SpellDEF svincolo = ConnectionDB.selectSpellDEF("svincolo 1");
            hero.setIncantesimo(svincolo);
            SpellDEF antidoto = ConnectionDB.selectSpellDEF("antidoto 1");
            hero.setIncantesimo(antidoto);
        } catch (SQLException ex) {
            JOptionPane.showMessageDialog(mas.getFrame(), "Errore nell'inserimento dei tuoi incantesimi iniziali", "Alert", JOptionPane.ERROR_MESSAGE);
        }
    }

    /**
     * Getter del grimorio dell'eroe.
     *
     * @return
     */
    public InventoryOfSpell getMyInvOfSpell() {
        if (this.hero.getIncantesimi().isEmpty()) {
            setFirstSpells();
        }
        return this.hero.getIncantesimi();
    }

    /**
     * Getter dell'inventario dell'eroe.
     *
     * @return
     */
    public Inventory getMyInv() {
        return myInv;
    }

    /**
     * Getter per sapere se è in corso un combattimento.
     *
     * @return
     */
    public boolean AreWeBattling() {
        return areWeBattle;
    }

    /**
     * Setter per impostare se siamo è in corso un combattimento.
     *
     * @param areWeBattle
     */
    public void setAreWeBattle(boolean areWeBattle) {
        this.areWeBattle = areWeBattle;
    }

    /**
     * Setter per impostare la stanza attuale.
     *
     * @param thisRoom
     */
    public void setThisRoom(Room thisRoom) {
        this.thisRoom = thisRoom;
    }

    /**
     * Getter per sapere se è in corso la ricerca della soluzione
     * dell'indovinello.
     *
     * @return
     */
    public boolean isItARiddle() {
        return itsARiddle;
    }

    /**
     * Setter per impostare se è in corso la ricerca della soluzione
     * dell'indovinello.
     *
     * @param itsARiddle
     */
    public void setItsARiddle(boolean itsARiddle) {
        this.itsARiddle = itsARiddle;
    }

    /**
     * Getter per sapere se il primo indovinello è stato risolto.
     *
     * @return
     */
    public boolean isRiddleOneSolved() {
        return riddleOneSolved;
    }

    /**
     * Setter per impostare che il primo indovinello è stato risolto
     *
     * @param riddleOneSolved
     */
    public void setRiddleOneSolved(boolean riddleOneSolved) {
        this.riddleOneSolved = riddleOneSolved;
    }

    /**
     * Getter per sapere se il secondo indovinello è stato risolto.
     *
     * @return
     */
    public boolean isRiddleTwoSolved() {
        return riddleTwoSolved;
    }

    /**
     * Setter per sapere se il secondo indovinello è stato risolto.
     *
     * @param riddleTwoSolved
     */
    public void setRiddleTwoSolved(boolean riddleTwoSolved) {
        this.riddleTwoSolved = riddleTwoSolved;
    }

    /**
     * Getter per sapere se la sala del trono è chiusa.
     *
     * @return
     */
    public boolean isSalaTronoLocked() {
        return salaTronoLocked;
    }

    /**
     * Setter per impostare se la sala del trono è chiusa.
     *
     * @param salaTronoLocked
     */
    public void setSalaTronoLocked(boolean salaTronoLocked) {
        this.salaTronoLocked = salaTronoLocked;
    }

    /**
     * Getter per sapere se è in corso la battaglia finale.
     *
     * @return
     */
    public boolean isFinalBattle() {
        return finalBattle;
    }

    /**
     * Setter per impostare se è in corso la battaglia finale.
     *
     * @param finalBattle
     */
    public void setFinalBattle(boolean finalBattle) {
        this.finalBattle = finalBattle;
    }

    /**
     * Getter per sapere se è stato confitto il nemico principale.
     *
     * @return
     */
    public boolean isGoodEnd() {
        return goodEnd;
    }

    /**
     * Setter per impostare se il nemico principale è stato sconfitto.
     *
     * @param goodEnd
     */
    public void setGoodEnd(boolean goodEnd) {
        this.goodEnd = goodEnd;
    }

    /**
     * Setter per impostare i comandi possibili nel gioco e i loro alias.
     *
     * @return
     */
    public List<Command> setComandi() {
        List<Command> commandstemp = new ArrayList<>();

        Command end = new Command(CommandType.END, "end");
        String[] endAlias = {"muori", "basta", "rinuncio", "abbandona", "abbandono", "esci", "fine"};
        end.setAlias(endAlias);
        commandstemp.add(end);

        Command inventory = new Command(CommandType.INVENTORY, "inventory");
        String[] inventoryAlias = {"inventario", "repertorio", "borsa"};
        inventory.setAlias(inventoryAlias);
        commandstemp.add(inventory);

        Command inventoryOfSpells = new Command(CommandType.GRIMOIRE, "grimoire");
        String[] inventoryOfSpellsAlias = {"inventario degli incantesimi", "grimorio", "incantesimi"};
        inventoryOfSpells.setAlias(inventoryOfSpellsAlias);
        commandstemp.add(inventoryOfSpells);

        Command north = new Command(CommandType.NORTH, "north");
        String[] northAlias = {"nord"};
        north.setAlias(northAlias);
        commandstemp.add(north);

        Command south = new Command(CommandType.SOUTH, "south");
        String[] southAlias = {"sud"};
        south.setAlias(southAlias);
        commandstemp.add(south);

        Command west = new Command(CommandType.WEST, "west");
        String[] westAlias = {"ovest"};
        west.setAlias(westAlias);
        commandstemp.add(west);

        Command east = new Command(CommandType.EAST, "east");
        String[] eastAlias = {"est"};
        east.setAlias(eastAlias);
        commandstemp.add(east);

        Command lookAt = new Command(CommandType.LOOK, "look");
        String[] lookAtAlias = {"osserva", "scruta", "guarda", "vedi", "esamina"};
        lookAt.setAlias(lookAtAlias);
        commandstemp.add(lookAt);

        Command pickUp = new Command(CommandType.PICK, "pick");
        String[] pickUpAlias = {"prendi", "raccogli", "afferra", "agguanta"};
        pickUp.setAlias(pickUpAlias);
        commandstemp.add(pickUp);

        Command showhp = new Command(CommandType.SHOWHP, "hp");
        String[] showhpAlias = {"vita"};
        showhp.setAlias(showhpAlias);
        commandstemp.add(showhp);

        Command cast = new Command(CommandType.CAST, "cast");
        String[] castAlias = {"lancia", "esegui", "effetua"};
        cast.setAlias(castAlias);
        commandstemp.add(cast);

        Command drink = new Command(CommandType.DRINK, "drink");
        String[] drinkAlias = {"bevi", "ingurgita", "scola"};
        drink.setAlias(drinkAlias);
        commandstemp.add(drink);

        Command read = new Command(CommandType.READ, "read");
        String[] readAlias = {"leggi", "impara", "interpreta", "memorizza", "studia"};
        read.setAlias(readAlias);
        commandstemp.add(read);

        Command save = new Command(CommandType.SAVE, "save");
        String[] saveAlias = {"salva"};
        save.setAlias(saveAlias);
        commandstemp.add(save);

        Command load = new Command(CommandType.LOAD, "load");
        String[] loadAlias = {"carica"};
        load.setAlias(loadAlias);
        commandstemp.add(load);

        Command help = new Command(CommandType.HELP, "help");
        String[] helpAlias = {"aiuto", "-h"};
        help.setAlias(helpAlias);
        commandstemp.add(help);

        Command currentRoom = new Command(CommandType.CURRENTROOM, "stanza");
        String[] currentRoomAlias = {"room", "luogo", "ambiente", "camera", "dove"};
        currentRoom.setAlias(currentRoomAlias);
        commandstemp.add(currentRoom);

        Command reread = new Command(CommandType.REREAD, "reread");
        String[] rereadAlias = {"rileggi", "ricorda", "testo"};
        reread.setAlias(rereadAlias);
        commandstemp.add(reread);

        return commandstemp;
    }

    /**
     * Getter per sapere la lista di comandi.
     *
     * @return
     */
    public List<Command> getCommands() {
        return commands;
    }

    /**
     * Metodo per resettare tutto l'engine.
     */
    public void reStart() {
        this.hero = new Actor("", 300, 300);
        this.thisRoom = new Room();
        this.myInv = new Inventory();
        areWeBattle = false;
        itsARiddle = false;
        List<Command> commands = setComandi();
        riddleOneSolved = false;
        riddleTwoSolved = false;
        salaTronoLocked = true;
        finalBattle = false;
        goodEnd = false;
        try {
            ConnectionDB.dropTables();
            ConnectionDB.createTables();
            ConnectionDB.populateDB();
        } catch (SQLException ex) {
            JOptionPane.showMessageDialog(mas.getFrame(), "Errore nuova partita", "Alert", JOptionPane.ERROR_MESSAGE);
        }
    }

    /**
     * Client per prendere gli aiuti dati dal server.
     *
     * @param riddle
     * @return
     */
    public String requestHelp(String riddle) {
        String help = "";
        try (Socket socket = new Socket("localhost", 12345)) {
            BufferedReader in = new BufferedReader(new InputStreamReader(socket.getInputStream()));
            PrintWriter out = new PrintWriter(socket.getOutputStream(), true);

            out.println(riddle);
            while ((riddle = in.readLine()) != null) {
                help = help + riddle + "\n";
            }

        } catch (IOException e) {
            help = "Flamme non può sentirci";
        } finally {
            return help;
        }
    }
}
