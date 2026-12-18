package uniba.map.magicadventure.implcommands;

import java.sql.SQLException;
import uniba.map.magicadventure.characters.Actor;
import uniba.map.magicadventure.characters.Bat;
import uniba.map.magicadventure.characters.Snake;
import uniba.map.magicadventure.characters.Spider;
import uniba.map.magicadventure.database.ConnectionDB;
import uniba.map.magicadventure.types.Command;
import uniba.map.magicadventure.datastructures.InventoryOfSpell;
import uniba.map.magicadventure.types.SpellATK;
import uniba.map.magicadventure.types.SpellDEF;
import static uniba.map.magicadventure.MagicAdventure.engine;
import static uniba.map.magicadventure.MagicAdventure.parser;

/**
 * Classe per la gestione del comando cast.
 */
public class CastCmd extends Command {

    /**
     * Gestione incantesimi contro il ragno.
     *
     * @param name
     * @param myInv
     * @param s
     * @throws SQLException
     */
    public static void action(String name, InventoryOfSpell myInv, Spider s) throws SQLException {
        SpellDEF sDEF = ConnectionDB.selectSpellDEF(name);
        SpellATK sATK = ConnectionDB.selectSpellATK(name);

        if (sATK == null && sDEF == null) {
            String[] out = {"Posso lanciare solo incantesimi..."};
            parser.output(out);
        } else {
            if (sATK == null) {
                attaccoDEF(sDEF);
            } else {
                attaccoATK(s, sATK);
            }
        }
    }

    /**
     * Gestione incantesimi contro il serpente.
     *
     * @param name
     * @param myInv
     * @param s
     * @throws SQLException
     */
    public static void action(String name, InventoryOfSpell myInv, Snake s) throws SQLException {
        SpellATK sATK = ConnectionDB.selectSpellATK(name);
        SpellDEF sDEF = ConnectionDB.selectSpellDEF(name);
        if (sATK == null && sDEF == null) {
            String[] out = {"Posso lanciare solo incantesimi..."};
            parser.output(out);
        } else {
            if (sATK == null) {
                attaccoDEF(sDEF);
            } else {
                attaccoATK(s, sATK);
            }
        }
    }

    /**
     * Gestione incantesimi contro il pipistrello.
     *
     * @param name
     * @param myInv
     * @param b
     * @throws SQLException
     */
    public static void action(String name, InventoryOfSpell myInv, Bat b) throws SQLException {
        SpellATK sATK = ConnectionDB.selectSpellATK(name);
        SpellDEF sDEF = ConnectionDB.selectSpellDEF(name);
        if (sATK == null && sDEF == null) {
            String[] out = {"Posso lanciare solo incantesimi..."};
            parser.output(out);
        } else {
            if (sATK == null) {
                attaccoDEF(sDEF);
            } else {
                attaccoATK(b, sATK);
            }
        }
    }

    /**
     * Gestione incantesimi contro il nemico finale.
     *
     * @param name
     * @param myInv
     * @param gaito
     * @throws SQLException
     */
    public static void action(String name, InventoryOfSpell myInv, Actor gaito) throws SQLException {
        SpellATK sATK = ConnectionDB.selectSpellATK(name);
        SpellDEF sDEF = ConnectionDB.selectSpellDEF(name);
        if (sATK == null && sDEF == null) {
            String[] out = {"Posso lanciare solo incantesimi..."};
            parser.output(out);
        } else {
            if (sATK == null) {
                attaccoDEF(sDEF);
            } else {
                attaccoATK(gaito, sATK);
            }
        }
    }

    /**
     * Gestione incantesimi contro la barriera del nemico finale.
     *
     * @param name
     * @param myInv
     * @param barriera
     * @throws SQLException
     */
    public static void action(String name, InventoryOfSpell myInv, SpellDEF barriera) throws SQLException {
        SpellATK sATK = ConnectionDB.selectSpellATK(name);
        SpellDEF sDEF = ConnectionDB.selectSpellDEF(name);
        if (sATK == null && sDEF == null) {
            String[] out = {"Posso lanciare solo incantesimi..."};
            parser.output(out);
        } else {
            if (sATK == null) {
                String[] out = {"Devi usare un incantesimo di attacco per distruggere la barriera!"};
                parser.output(out);
            } else {
                if (barriera.HasALife()) {
                    int hpBarriera;
                    barriera.setLife(barriera.getLife() - sATK.getDamage());
                    if (barriera.getLife() < 0) {
                        hpBarriera = 0;
                    } else {
                        hpBarriera = barriera.getLife();
                    }
                    String[] out = {"La barriera si sta disintegrando! Le restano solo " + hpBarriera + " punti vita!"};
                    parser.output(out);
                }
            }
        }
    }

    /**
     * Lancio dell'incantesimo contro il ragno.
     *
     * @param s
     * @param sATK
     */
    public static void attaccoATK(Spider s, SpellATK sATK) {
        engine.getHero().cast(s, sATK);
    }

    /**
     * Lancio dell'incantesimo contro il serpente.
     *
     * @param s
     * @param sATK
     */
    public static void attaccoATK(Snake s, SpellATK sATK) {
        engine.getHero().cast(s, sATK);
    }

    /**
     * Lancio dell'incantesimo contro il pipistrello.
     *
     * @param b
     * @param sATK
     */
    public static void attaccoATK(Bat b, SpellATK sATK) {
        engine.getHero().cast(b, sATK);
    }

    /**
     * Lancio dell'incantesimo contro il nemico finale.
     *
     * @param gaito
     * @param sATK
     */
    public static void attaccoATK(Actor gaito, SpellATK sATK) {
        engine.getHero().cast(gaito, sATK);
    }

    /**
     * Lancio dell'incantesimo di difesa.
     *
     * @param sDEF
     */
    public static void attaccoDEF(SpellDEF sDEF) {
        engine.getHero().cast(sDEF);
    }
}
