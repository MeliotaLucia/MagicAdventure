package uniba.map.magicadventure.database;

import uniba.map.magicadventure.types.SpellATK;
import uniba.map.magicadventure.types.Item;
import uniba.map.magicadventure.types.Room;
import uniba.map.magicadventure.types.SpellDEF;

import java.sql.Connection;
import java.sql.DriverManager;
import java.sql.ResultSet;
import java.sql.SQLException;
import java.sql.Statement;
import java.util.ArrayList;
import java.util.HashSet;
import java.util.List;
import java.util.Set;

/**
 * Classe per la gestione del database.
 */
public class ConnectionDB {

    private String jdbcURL = "jdbc:h2:~/DBMagicAdventure";
    private String username = "RaffaeleLucia";
    private String password = "Raffucia";
    public static Connection connection;

    /**
     * Costruttore di ConnectionDB, crea le tabelle e popola il database.
     *
     * @throws SQLException
     */
    public ConnectionDB() throws SQLException {
        try {
            connection = DriverManager.getConnection(jdbcURL, username, password);
        } catch (SQLException ex) {
            connection.close();
        }
        dropTables();
        createTables();
        populateDB();
    }

    /**
     * Metodo per cancellare le tabelle.
     *
     * @throws SQLException
     */
    public static void dropTables() throws SQLException {
        String sql = "Drop table if exists ITEMSINAROOM;";
        Statement statement = connection.createStatement();
        statement.executeUpdate(sql);
        statement.close();

        sql = "Drop table if exists ALIAS;";
        statement = connection.createStatement();
        statement.executeUpdate(sql);
        statement.close();

        sql = "Drop table if exists ITEM;";
        statement = connection.createStatement();
        statement.executeUpdate(sql);
        statement.close();

        sql = "Drop table if exists SPELLATK;";
        statement = connection.createStatement();
        statement.executeUpdate(sql);
        statement.close();

        sql = "Drop table if exists SPELLDEF;";
        statement = connection.createStatement();
        statement.executeUpdate(sql);
        statement.close();

        sql = "Drop table if exists ROOM;";
        statement = connection.createStatement();
        statement.executeUpdate(sql);
        statement.close();
    }

    /**
     * Metodo per la costruzione delle tabelle.
     *
     * @throws SQLException
     */
    public static void createTables() throws SQLException {
        String sql = "Create table if not exists ITEM (ID int primary key, "
                + "name varchar(50) NOT NULL, "
                + "description varchar(300) NOT NULL, "
                + "readable boolean NOT NULL,"
                + "drinkable boolean NOT NULL,"
                + "pickupable boolean NOT NULL,"
                + "read boolean NOT NULL,"
                + "drunk boolean NOT NULL);";
        Statement statement = connection.createStatement();
        statement.executeUpdate(sql);
        statement.close();

        sql = "Create table if not exists ALIAS (IDITEM int references ITEM(ID),"
                + " name varchar(50) NOT NULL);";
        statement = connection.createStatement();
        statement.executeUpdate(sql);
        statement.close();

        sql = "Create table if not exists SPELLATK (ID int primary key,"
                + "name varchar(50) NOT NULL,"
                + "description varchar(300) NOT NULL,"
                + "damageATK int NOT NULL);";
        statement = connection.createStatement();
        statement.executeUpdate(sql);
        statement.close();

        sql = "Create table if not exists SPELLDEF (ID int primary key,"
                + "name varchar(50) NOT NULL,"
                + "description varchar(300) NOT NULL,"
                + "hasDEFLife boolean NOT NULL,"
                + "lifeDEF int);";
        statement = connection.createStatement();
        statement.executeUpdate(sql);
        statement.close();

        sql = "Create table if not exists ROOM (ID int primary key,"
                + "name varchar(50) NOT NULL,"
                + "descriptionBeforeAttack varchar(300),"
                + "description varchar(300) NOT NULL,"
                + "descriptionLook varchar(700) NOT NULL,"
                + "north int,"
                + "south int,"
                + "west int,"
                + "east int,"
                + "enemy varchar(7));";
        statement = connection.createStatement();
        statement.executeUpdate(sql);
        statement.close();

        sql = "Create table if not exists ITEMSINAROOM (IDROOM int references ROOM(ID),"
                + "IDITEM int references ITEM(ID),"
                + "ID int primary key,"
                + "IDSPELL int,"
                + "pickedup boolean NOT NULL,"
                + "read boolean);";
        statement = connection.createStatement();
        statement.executeUpdate(sql);
        statement.close();
    }

    /**
     * Metodo per il popolamento delle tabelle.
     *
     * @throws SQLException
     */
    public static void populateDB() throws SQLException {
        String sql = "SELECT * FROM SPELLATK;";
        Statement statement = connection.createStatement();
        ResultSet resultSet = statement.executeQuery(sql);
        if (!resultSet.next()) {
            sql = "INSERT INTO SPELLATK VALUES"
                    + "(1, 'impatto', 'Incantesimo di attacco che genera un potente raggio di energia', 30), "
                    + "(2, 'fiamma', 'Incantesimo di attacco che genera un potente raggio di fuoco', 50), "
                    + "(3, 'inondazione', 'Incantesimo di attacco che genera un potente getto d''acqua', 40), "
                    + "(4, 'brezza', 'Incantesimo di attacco che genera un potente getto d''aria', 40), "
                    + "(5, 'compressione', 'Incantesimo di attacco che innalza un blocco di terra sotto al nemico schiacciandolo contro il soffitto', 60), "
                    + "(6, 'sole splendente', 'Incantesimo di attacco che genera un potente raggio di luce', 150), "
                    + "(7, 'taglio di tenebra', 'Incantesimo di attacco che genera un raggio di oscurità', 100); ";
            statement = connection.createStatement();
            statement.execute(sql);
        }

        sql = "SELECT * FROM SPELLDEF;";
        statement = connection.createStatement();
        resultSet = statement.executeQuery(sql);
        if (!resultSet.next()) {
            sql = "INSERT INTO SPELLDEF VALUES"
                    + "(8, 'svincolo 1', 'Incantesimo di cura che rompe le ragnatele in cui si è avvolti. E'' neccessario lanciare l''incantesimo due volte per\nspezzare del tutto le ragnatele', 0, NULL), "
                    + "(9, 'antidoto 1', 'Incantesimo di cura che riduce il veleno che si ha in circolo. E'' necessario lanciare l''incantesimo due volte per\neliminare del tutto il veleno', 0, NULL), "
                    + "(10, 'svincolo 2', 'Incantesimo di protezione che impedisce di rimanere intrappolati dalle ragnatele', 0, NULL), "
                    + "(11, 'antidoto 2', 'Incantesimo di protezione che impedisce l''avvelenamento', 0, NULL), "
                    + "(12, 'barriera oscura', 'Incantesimo di protezione che genera uno scudo da 200 HP', 1, 200), "
                    + "(13, 'evocazione', 'Incantesimo di attacco che evoca un ragno, un serpente o un pipistrello', 0, NULL);";
            statement = connection.createStatement();
            statement.execute(sql);
        }

        sql = "SELECT * FROM ITEM;";
        statement = connection.createStatement();
        resultSet = statement.executeQuery(sql);
        if (!resultSet.next()) {
            sql = "INSERT INTO ITEM VALUES"
                    + "(1, 'pozione', 'Pozione che permette di recuperare la vita persa', 0, 1, 1, 0, 0), "
                    + "(2, 'elisir della forza', 'Pozione che permette di incrementare il valore massimo di HP del personaggio', 0, 1, 1, 0, 0), "
                    + "(3, 'incantesimo', 'Pagina strappata al grimorio di Flamme, contiene un incantesimo da imparare', 1, 0, 1, 0, 0), "
                    + "(4, 'chiave', 'Una chiave molto vecchia, non si sa cosa apre', 0, 0, 1, 0, 0);";
            statement = connection.createStatement();
            statement.execute(sql);
        }

        sql = "SELECT * FROM ALIAS;";
        statement = connection.createStatement();
        resultSet = statement.executeQuery(sql);
        if (!resultSet.next()) {
            sql = "INSERT INTO ALIAS VALUES"
                    + "(1, 'potion'),"
                    + "(1, 'medicina'),"
                    + "(1, 'bevanda'),"
                    + "(1, 'ampolla'),"
                    + "(1, 'bottiglia'),"
                    + "(1, 'infuso'),"
                    + "(1, 'filtro magico'),"
                    + "(2, 'siero'),"
                    + "(2, 'nettare'),"
                    + "(2, 'tonico'),"
                    + "(2, 'potenziamento'),"
                    + "(2, 'elisir'),"
                    + "(3, 'pagina'),"
                    + "(3, 'foglio'),"
                    + "(3, 'pergamena'),"
                    + "(3, 'pagina'),"
                    + "(4, 'key');";
            statement = connection.createStatement();
            statement.execute(sql);
        }

        sql = "SELECT * FROM ROOM;";
        statement = connection.createStatement();
        resultSet = statement.executeQuery(sql);
        if (!resultSet.next()) {
            sql = "INSERT INTO ROOM VALUES"
                    + "(1, 'Sala Grande', '<<Sei nella sala grande.>>\nÈ proprio immensa! Sembrano esserci degli avanzi sul tavolo… ma il castello non era disabitato? \nAspetta… ma quello è un ragno!!', "
                    + "'<<Sei nella sala grande.>>\nÈ proprio immensa! Sembrano esserci degli avanzi sul tavolo… ma il castello non era disabitato?', "
                    + "'Che stanza elegante! Le pareti sono tappezzate da bellissimi quadri, nell''angolo ci sono due divanetti  fra cui vi è un tavolino con sopra \nun servizio da tè antico.\n"
                    + "Al centro della stanza c''è un tavolo pieno di avanzi; fra le bevande sembra esserci un ampolla strana. Che potrà mai essere?\n"
                    + "Ci sono tre porte : a nord, a est e a sud.', 6, 0, 0, 2, 'spider'), "
                    + "(2, 'Voliera', NULL, "
                    + "'<<Sei nella voliera.>>\nChe atmosfera cupa e inquietante! Gli uccelli in gabbia e l''odore di erbe aromatiche appassite rendono la stanza desolata e oscura.',"
                    + "'La luce entra debolmente da piccole finestre con vetrate colorate. Ai lati della stanza ci sono gabbie di ferro decorate con motivi intricati. Dentro le gabbie, uccelli esotici dai colori vivaci cinguettano debolmente, "
                    + "il loro suono echeggia tristemente nella stanza.\nDavanti le gabbie ci sono lunghe mangiatoie con mangime per gli uccelli.\nL''aria è pesante e impregnata dell''odore di erbe aromatiche appassite appese alle travi del soffitto. \n"
                    + "Una delle gabbie ai lati è vuota: c''è un foglio, forse un incantesimo?\n"
                    + "Ci sono tre porte : a nord, a est e a ovest.', 5, 0, 1, 3, NULL), "
                    + "(3, 'Cucina', '<<Sei nella cucina.>>\nChe stanza calda e accogliente, e che buon profumino!\nAspetta... ma quello è un serpente!!', '<<Sei nella cucina.>>\nChe stanza calda e accogliente, e che buon profumino!', 'C''è un camino acceso che proietta strane ombre sulle pareti della stanza.\nSu un ampio piano da lavoro sulla destra della stanza c''è un calderone che bolle su una fiamma, dal quale arriva un delizioso profumino.\nLe pareti sono piene di bottiglie e contenitori vari, e vicino al camino ci sono delle botti e dei barili.\nSul tavolo centrale un''ampolla cattura la mia attenzione, chissà cosa conterrà...\nCi sono due porte: a nord e a ovest.', 4, 0, 2, 0, 'snake'), "
                    + "(4, 'Armeria', NULL, '<<Sei nella armeria.>>\nChe disordine in questa stanza! Si direbbe quasi che la battaglia sia avvenuta qui dentro...', 'Una serie di scaffali ospita una collezione impressionante di spade a armature che luccicano alla luce delle torce.\nAccanto a queste ci sono anche scudi e elmi, che completavano il corredo per la battaglia. Diversi fogli, sparsi nella stanza, ritraggono\nmappe e strategie militari, usati in chissà che grandiose battaglie!\nMa aspetta, questo foglio mi sembra familiare...\nCi sono due porte: a sud e a ovest.', 0, 3, 5, 0, NULL), "
                    + "(5, 'Segrete', '<<Sei nella segrete.>>\nLe prigioni del castello… Spero di non fare brutti incontri!\nAspetta... ma quello è un pipistrello!!', '<<Sei nella segrete.>>\nLe prigioni del castello… Spero di non fare brutti incontri!', 'La stanza è oscura, umida e fredda. Alcune fiaccole, fissate alle pareti, illuminano l''ambiente debolmente, rendendolo ancora più\ninquietante. La stanza è occupata da vecchie casse di legno ammucchiate in modo disordinato.\nC''è un forte odore di muffa e ferro arrugginito, e nell''ambiente c''è una forte eco che fa rimbombare ogni mio passo.\nLa luce della luna filtra dalle sbarre della cella di fronte a me, illuminando una chiave che luccica sul pavimento. Chissà cosa aprirà...\nCi sono due porte: a sud e a est.', 0, 2, 0, 4, 'bat'), "
                    + "(6, 'Terme', NULL, '<<Sei nella terme.>>\nLe piscine sono stupende. Che voglia di fare un tuffo!', 'Un''atmosfera di calma pervade la stanza. Ai lati della stanza maestosi archi retti da bellissime colonne.\nUn''apertura sul soffitto fa sì che la luce della luna illumini la piscina.\nL''atmosfera è fresca e umida, e un leggero odore di erbe medicinali e oli aleggia nell''aria.\nEsplorando la stanza mi avvicino a uno dei cesti di vimini lasciati sul pavimento, dentro c''è un foglio. Che ci farà mai dentro delle terme...\nCi sono due porte: a nord e a sud.', 7, 1, 0, 0, NULL), "
                    + "(7, 'Cella dei Veleni', NULL, '<<Sei nella cella dei veleni.>>\nQuante pozioni pericolose qui, che paura!', 'La stanza è illuminata da un lampadario che pende al centro del soffitto, le cui fiamme proiettano ovunque ombre terrificanti.\nL''aria è pregna di un odore pungente e misterioso. Ci sono degli scaffali pieni di bottiglie e vasi di varie forme e dimensioni dai contenuti sinistri e inquietanti.\nMi avvicino alla scrivania sotto la finestra e mi accorgo che tra le ampolle e gli appunti di chi lavorava qui c''è una pagina che non sembra contenere ricette per dei veleni...\nCi sono tre porte: a nord, a sud e a est.', 11, 6, 0, 8, NULL), "
                    + "(8, 'Stanze della servitu', NULL, '<<Sei nelle stanze della servitu.>>\nQuanti letti, chi regnava in questo castello doveva avere molti servitori!', 'La stanza, lunga e stretta, è illuminata dalla debole luce della luna che entra da una piccola finestra sul fondo della stanza.\nLe assi di legno del pavimento scricchiolano sotto i miei passi.\nSu entrambi i lati della stanza ci sono letti a castello in legno.\nOgni letto è rifatto con precisione, tranne uno in fondo. Sembra esserci un foglio fra le lenzuola sfatte...\nCi sono due porte: a ovest e a est.', 0, 0, 7, 9, NULL), "
                    + "(9, 'Osservatorio', '<<Sei nell''osservatorio.>>\nChe meraviglia quel telescopio! Vien voglia di perdersi tra le stelle!\nAspetta... ma quello è un ragno!!', '<<Sei nell''osservatorio.>>\nChe meraviglia quel telescopio! Vien voglia di perdersi tra le stelle!', 'La stanza è pervasa da un''atmosfera misteriosa e affascinante.\nLa luce soffusa illumina l''ambiente delicatamente, mettendo in mostra un grandioso telescopio puntato verso il cielo notturno attraverso\nuna cupola di vetro.\nPoggiate alle pareti laterali si trovano delle poltrone in velluto, accanto alle quali sono conservati antichi libri e strumenti astronomici.\nCi sono due porte: a nord e a ovest.', 10, 0, 8, 0, 'spider'), "
                    + "(10, 'Biblioteca', NULL, '<<Sei nella biblioteca.>>\nChe meraviglia! Potrei perdermi per ore di fronte a questi altissimi scaffali!', 'Questa stanza sembra uscita direttamente da una leggenda. Le pareti sono interamente ricoperte da altissimi scaffali colmi di libri.\nAlcuni dei libri e delle pergamene che ci sono sembrano essere qui da secoli. Alcuni lampadari e alcune candele proiettano una luce calda e tremolante sui tavoli presenti nella stanza.\nL''ambiente è come avvolto da un silenzio solenne, interrotto solamente dal crepitio delle candele e dal rumore dei miei passi sul\npavimento. Sulle scrivanie ci sono vecchi manoscritti aperti, come se qualcuno avesse lasciato un lavoro a metà.\nAccanto a uno di essi mi sembra di notare una strana pagina, dovrei vedere cos''è...\nCi sono due porte: a sud e a ovest.', 0, 9, 12, 0, NULL), "
                    + "(11, 'Serra', '<<Sei nella serra.>>\nQuante piante meravigliose. Chissà se ci sono anche delle rose! Sono i fiori preferiti di mamma...\nAspetta... ma quello è un serpente!!', '<<Sei nella serra.>>\nQuante piante meravigliose. Chissà se ci sono anche delle rose! Sono i fiori preferiti di mamma...', 'Sembra di essere in un''oasi rigogliosa e pacifica. Le pareti e il soffitto sono fatti di grandi vetrate che lasciano entrare la luce fioca\ndella luna. Una grande varietà di piante e fiori coloratissimi riempiono lo spazio.\nL''aria è fresca e profumata del mix di profumi creato dai fiori e dalle piante presenti nella stanza.\nAccanto a dei vasi pieni di rose c''è uno strano siero, chissà cosa contiene...\nCi sono due porte: a sud e a est.', 0, 7, 0, 12, 'snake'), "
                    + "(12, 'Magazzino delle Reliquie', '<<Sei nel magazzino delle reliquie.>>\nChe aria inquietante… quelle sono delle ossa?!\nAspetta... ma quello è un pipistrello!!', '<<Sei nel magazzino delle reliquie.>>\nChe aria inquietante… quelle sono delle ossa?!', 'Le pareti di pietra sono ricoperte di archi maestosi. Un antico lampadario al centro diffonde una luce soffusa in tutto l''ambiente.\nScaffali di legno sulle pareti contengono oggetti arcani e reliquie, tra cui teschi che mi osservano con le loro orbite vuote.\nAltri scaffali contengono libri polverosi e casse sigillate.\nAccanto a quei libri mi sembra di vedere una strana bottiglia…\nCi sono tre porte: a nord, a ovest e a est.', 13, 0, 11, 10, 'bat'), "
                    + "(13, 'Sala del Tesoro', NULL, '<<Sei nella sala del tesoro.>>\nWow, questa stanza è piena di monete d''oro e pietre preziose!', 'La stanza è illuminata da diverse lanterne fissate alle pareti, creando un''atmosfera calda e lussuosa.\nDi fronte c''è una grande porta in ferro battuto decorata con intricati motivi gotici.\nLa stanza è piena di scrigni e casse chiuse, sicuramente piene di bellissimi tesori.\nSulla sinistra, uno scrigno spalancato lascai fuoriuscire una cascata di monete e una pergamena ingiallita che giace\ncasualmente in mezzo ad esse. Accanto ci sono delle ampolle, e una di loro sembra contenere un prezioso elisir.\nForse dovrei controllare quella pagina e quell''elisir...\nCi sono due porte: a nord e a sud.', 14, 12, 0, 0, NULL), "
                    + "(14, 'Sala del Trono', '<<Sei nella sala del trono.>>\n ', '<<Sei nella sala del trono.>>\n ', ' ', 0, 13, 0, 0, 'Gaito'),"
                    + "(15, 'Sovrano Invisibile', NULL, 'Indovinello Sovrano Invisibile\nAccompagno ogni passo della vita, da quando si apre un nuovo giorno fino alla fine di ogni istante.\nSono il guardiano silenzioso del cambiamento, senza di me il mondo non avrebbe storia... Chi sono?', ' ', 0, 2, 0, 0, NULL),"
                    + "(16, 'Fardello Leggero', NULL, 'Indovinello Fardello Leggero\nSono leggero come una piuma, ma neanche la persona più forte può tenermi per più di quattro minuti. Chi sono?', ' ', 0, 0, 0, 4, NULL);";
            statement = connection.createStatement();
            statement.execute(sql);
        }

        sql = "SELECT * FROM ITEMSINAROOM;";
        statement = connection.createStatement();
        resultSet = statement.executeQuery(sql);
        if (!resultSet.next()) {
            sql = "INSERT INTO ITEMSINAROOM VALUES"
                    + "(1,1,1,NULL,0,NULL), "
                    + "(2,3,2,4,0,0), "
                    + "(3,1,3,NULL,0,NULL), "
                    + "(4,3,4,2,0,0),"
                    + "(10,3,5,5,0,0),"
                    + "(5,4,6,NULL,0,NULL),"
                    + "(5,2,7,NULL,0,NULL),"
                    + "(6,3,8,3,0,0),"
                    + "(7,3,9,11,0,0),"
                    + "(8,3,10,10,0,0),"
                    + "(11,2,11,NULL,0,NULL),"
                    + "(12,1,12,NULL,0,NULL),"
                    + "(13,2,13,NULL,0,NULL),"
                    + "(13,3,14,6,0,0);";
            statement = connection.createStatement();
            statement.execute(sql);
        }
    }

    /**
     * Query per trovare un incantesimo d'attacco sapendo il nome.
     *
     * @param name
     * @return
     * @throws SQLException
     */
    public static SpellATK selectSpellATK(String name) throws SQLException {
        String sql = "SELECT * FROM SPELLATK where NAME='" + name + "';";
        Statement statement = connection.createStatement();
        ResultSet resultSet = statement.executeQuery(sql);
        SpellATK spellATK = null;
        if (resultSet.next()) {
            spellATK = new SpellATK(resultSet.getInt(resultSet.findColumn("ID")),
                    resultSet.getString(resultSet.findColumn("name")),
                    resultSet.getString(resultSet.findColumn("description")),
                    resultSet.getInt(resultSet.findColumn("damageATK")));
        }
        return spellATK;
    }

    /**
     * Query per trovare un incantesimo di difesa sapendo il nome.
     *
     * @param name
     * @return
     * @throws SQLException
     */
    public static SpellDEF selectSpellDEF(String name) throws SQLException {
        String sql = "SELECT * FROM SPELLDEF where NAME='" + name + "';";
        Statement statement = connection.createStatement();
        ResultSet resultSet = statement.executeQuery(sql);
        SpellDEF spellDEF = null;
        if (resultSet.next()) {
            spellDEF = new SpellDEF(resultSet.getInt(resultSet.findColumn("ID")),
                    resultSet.getString(resultSet.findColumn("name")),
                    resultSet.getString(resultSet.findColumn("description")),
                    resultSet.getBoolean(resultSet.findColumn("hasDEFLife")),
                    resultSet.getInt(resultSet.findColumn("lifeDEF")));
        }
        return spellDEF;
    }

    /**
     * Query per trovare l'incantesimo nella stanza.
     *
     * @param idItem
     * @param idRoom
     * @return
     * @throws SQLException
     */
    public static int selectSpellPage(int idItem, int idRoom) throws SQLException {
        String sql = "SELECT IDSPELL FROM ITEMSINAROOM where IDITEM=" + idItem + " AND IDROOM=" + idRoom + " AND IDSPELL IS NOT NULL AND READ=FALSE;";
        Statement statement = connection.createStatement();
        ResultSet resultSet = statement.executeQuery(sql);
        int idSpell = 0;
        if (resultSet.next()) {
            idSpell = resultSet.getInt(resultSet.findColumn("IDSPELL"));
        }
        return idSpell;
    }

    /**
     * Aggiornamento del valore read dopo che una pagina è stata letta.
     *
     * @param iditem
     * @param idroom
     * @throws SQLException
     */
    public static void setPageRead(int iditem, int idroom) throws SQLException {
        String sql = "UPDATE ITEMSINAROOM SET read=TRUE where IDITEM='" + iditem + "' AND IDROOM='" + idroom + "';";
        Statement statement = connection.createStatement();
        int result = statement.executeUpdate(sql);
    }

    /**
     * Query per trovare un incantesimo d'attacco sapendo il suo id.
     *
     * @param id
     * @return
     * @throws SQLException
     */
    public static SpellATK selectSpellATK(int id) throws SQLException {
        String sql = "SELECT * FROM SPELLATK where ID=" + id + ";";
        Statement statement = connection.createStatement();
        ResultSet resultSet = statement.executeQuery(sql);
        SpellATK spellATK = null;
        if (resultSet.next()) {
            spellATK = new SpellATK(resultSet.getInt(resultSet.findColumn("ID")),
                    resultSet.getString(resultSet.findColumn("name")),
                    resultSet.getString(resultSet.findColumn("description")),
                    resultSet.getInt(resultSet.findColumn("damageATK")));
        }
        return spellATK;
    }

    /**
     * Query per trovare un incantesimo di difesa sapendo il suo id.
     *
     * @param id
     * @return
     * @throws SQLException
     */
    public static SpellDEF selectSpellDEF(int id) throws SQLException {
        String sql = "SELECT * FROM SPELLDEF where ID=" + id + ";";
        Statement statement = connection.createStatement();
        ResultSet resultSet = statement.executeQuery(sql);
        SpellDEF spellDEF = null;
        if (resultSet.next()) {
            spellDEF = new SpellDEF(resultSet.getInt(resultSet.findColumn("ID")),
                    resultSet.getString(resultSet.findColumn("name")),
                    resultSet.getString(resultSet.findColumn("description")),
                    resultSet.getBoolean(resultSet.findColumn("hasDEFLife")),
                    resultSet.getInt(resultSet.findColumn("lifeDEF")));
        }
        return spellDEF;
    }

    /**
     * Query per trovare il nome di una stanza sapendo il suo id.
     *
     * @param id
     * @return
     * @throws SQLException
     */
    public static String selectRoomName(int id) throws SQLException {
        String nome = null;
        if (id != 0) {
            String sql = "SELECT * FROM ROOM where ID='" + id + "';";
            Statement statement = connection.createStatement();
            ResultSet resultSet = statement.executeQuery(sql);
            if (resultSet.next()) {
                nome = resultSet.getString(resultSet.findColumn("name"));
            }
        }
        return nome;
    }

    /**
     * Query per trovare una stanza sapendo il nome.
     *
     * @param name
     * @return
     * @throws SQLException
     */
    public static Room selectRoom(String name) throws SQLException {
        Room room = null;
        String sql = "SELECT * FROM ROOM where NAME='" + name + "';";
        Statement statement = connection.createStatement();
        ResultSet resultSet = statement.executeQuery(sql);
        if (resultSet.next()) {
            room = new Room();
            room.setId(resultSet.getInt(resultSet.findColumn("ID")));
            room.setName(resultSet.getString(resultSet.findColumn("name")));
            room.setDescriptionBeforeAttack(resultSet.getString(resultSet.findColumn("descriptionBeforeAttack")));
            room.setDescription(resultSet.getString(resultSet.findColumn("description")));
            room.setDescriptionLook(resultSet.getString(resultSet.findColumn("descriptionLook")));
            room.setNorth(selectRoomName(resultSet.getInt(resultSet.findColumn("north"))));
            room.setSouth(selectRoomName(resultSet.getInt(resultSet.findColumn("south"))));
            room.setWest(selectRoomName(resultSet.getInt(resultSet.findColumn("west"))));
            room.setEast(selectRoomName(resultSet.getInt(resultSet.findColumn("east"))));
            room.setEnemy(resultSet.getString(resultSet.findColumn("enemy")));
        }
        if (room != null) {
            List<String> items = new ArrayList<>();
            sql = "SELECT ITEM.NAME as itemname FROM ITEMSINAROOM,ITEM, ROOM where ROOM.NAME='" + name + "' AND ITEMSINAROOM.IDROOM=ROOM.ID AND ITEMSINAROOM.IDITEM=ITEM.ID;";
            statement = connection.createStatement();
            resultSet = statement.executeQuery(sql);
            while (resultSet.next()) {
                items.add(resultSet.getString(resultSet.findColumn("itemname")));
            }
            room.setItems(items);
        }
        return room;
    }

    /**
     * Aggiornamento del valore enemy dopo che un nemico in una stanza è sttao
     * battuto.
     *
     * @param idroom
     * @throws SQLException
     */
    public static void setEnemyDefeated(int idroom) throws SQLException {
        String sql = "UPDATE ROOM SET enemy=null where ID='" + idroom + "';";
        Statement statement = connection.createStatement();
        int result = statement.executeUpdate(sql);
    }

    /**
     * Aggiornamento del valore pickdup dopo che un oggetto è stato preso.
     *
     * @param iditem
     * @param idroom
     * @throws SQLException
     */
    public static void setItemPickedUp(int iditem, int idroom) throws SQLException {
        String sql = "UPDATE ITEMSINAROOM SET pickedup=TRUE where IDITEM='" + iditem + "' AND IDROOM='" + idroom + "';";
        Statement statement = connection.createStatement();
        int result = statement.executeUpdate(sql);
    }

    /**
     * Query per sapere se un oggetto è stato preso.
     *
     * @param iditem
     * @param idroom
     * @return
     * @throws SQLException
     */
    public static boolean isPickedUp(int iditem, int idroom) throws SQLException {
        String sql = "SELECT * FROM ITEMSINAROOM where IDITEM='" + iditem + "' AND IDROOM='" + idroom + "';";
        Statement statement = connection.createStatement();
        ResultSet resultSet = statement.executeQuery(sql);
        if (resultSet.next()) {
            return resultSet.getBoolean(resultSet.findColumn("pickedup"));
        } else {
            return false;
        }
    }

    /**
     * Query per trovare un oggetto sapendo il nome.
     *
     * @param name
     * @return
     * @throws SQLException
     */
    public static Item selectItem(String name) throws SQLException {
        Item item = null;
        String sql = "SELECT * FROM ITEM where NAME='" + name + "' UNION SELECT ITEM.* FROM ALIAS,ITEM WHERE ALIAS.NAME='" + name + "' AND ALIAS.IDITEM=ITEM.ID;";
        Statement statement = connection.createStatement();
        ResultSet resultSet = statement.executeQuery(sql);
        if (resultSet.next()) {
            item = new Item();
            item.setId(resultSet.getInt(resultSet.findColumn("ID")));
            item.setName(resultSet.getString(resultSet.findColumn("name")));
            item.setDescription(resultSet.getString(resultSet.findColumn("description")));
            item.setReadable(resultSet.getBoolean(resultSet.findColumn("readable")));
            item.setDrinkable(resultSet.getBoolean(resultSet.findColumn("drinkable")));
            item.setPickupable(resultSet.getBoolean(resultSet.findColumn("pickupable")));
            item.setRead(resultSet.getBoolean(resultSet.findColumn("read")));
            item.setDrunk(resultSet.getBoolean(resultSet.findColumn("drunk")));
        }
        if (item != null) {
            Set<String> alias = new HashSet<>();
            sql = "SELECT ALIAS.NAME as name FROM ALIAS,ITEM where ITEM.NAME='" + name + "' AND ALIAS.IDITEM=ITEM.ID;";
            statement = connection.createStatement();
            resultSet = statement.executeQuery(sql);
            while (resultSet.next()) {
                alias.add(resultSet.getString(resultSet.findColumn("name")));
            }
            item.setAlias(alias);
        }
        return item;
    }

    /**
     * Query per salvare tutti gli oggetti in tutte le stanze.
     *
     * @return
     * @throws SQLException
     */
    public static List<ItemsinaRoom> selectItemsinaRoom() throws SQLException {
        List<ItemsinaRoom> items = new ArrayList<>();
        ItemsinaRoom item;
        String sql = "SELECT * FROM ITEMSINAROOM;";
        Statement statement = connection.createStatement();
        ResultSet resultSet = statement.executeQuery(sql);
        while (resultSet.next()) {
            item = new ItemsinaRoom();
            item.setIdRoom(resultSet.getInt(resultSet.findColumn("IDROOM")));
            item.setIdItem(resultSet.getInt(resultSet.findColumn("IDITEM")));
            item.setId(resultSet.getInt(resultSet.findColumn("ID")));
            item.setIdSpell(resultSet.getInt(resultSet.findColumn("IDSPELL")));
            item.setPickedUp(resultSet.getBoolean(resultSet.findColumn("PICKEDUP")));
            item.setRead(resultSet.getBoolean(resultSet.findColumn("READ")));
            items.add(item);
        }
        return items;
    }

    /**
     * Query per salvare tutte le stanze.
     *
     * @return
     * @throws SQLException
     */
    public static List<Room> selectRoomAll() throws SQLException {
        List<Room> rooms = new ArrayList<>();
        Room room;
        String sql = "SELECT * FROM ROOM;";
        Statement statement = connection.createStatement();
        ResultSet resultSet = statement.executeQuery(sql);
        while (resultSet.next()) {
            room = new Room();
            room.setId(resultSet.getInt(resultSet.findColumn("ID")));
            room.setName(resultSet.getString(resultSet.findColumn("name")));
            room.setDescriptionBeforeAttack(resultSet.getString(resultSet.findColumn("descriptionBeforeAttack")));
            room.setDescription(resultSet.getString(resultSet.findColumn("description")));
            room.setDescriptionLook(resultSet.getString(resultSet.findColumn("descriptionLook")));
            room.setNorth(resultSet.getString(resultSet.findColumn("north")));
            room.setSouth(resultSet.getString(resultSet.findColumn("south")));
            room.setWest(resultSet.getString(resultSet.findColumn("west")));
            room.setEast(resultSet.getString(resultSet.findColumn("east")));
            room.setEnemy(resultSet.getString(resultSet.findColumn("enemy")));
            List<String> items = new ArrayList<>();
            sql = "SELECT ITEM.NAME as itemname FROM ITEMSINAROOM,ITEM, ROOM where ROOM.NAME='" + room.getName() + "' AND ITEMSINAROOM.IDROOM=ROOM.ID AND ITEMSINAROOM.IDITEM=ITEM.ID;";
            Statement statementItem = connection.createStatement();
            ResultSet resultSetItem = statementItem.executeQuery(sql);
            while (resultSetItem.next()) {
                items.add(resultSetItem.getString(resultSetItem.findColumn("itemname")));
            }
            statementItem.close();
            resultSetItem.close();
            room.setItems(items);
            rooms.add(room);
        }
        return rooms;
    }

    /**
     * Caricamento del database con valori aggiornati alla partita salvata.
     *
     * @param item
     * @param room
     * @throws SQLException
     */
    public static void loadDB(List<ItemsinaRoom> item, List<Room> room) throws SQLException {
        String sql = "Delete from ITEMSINAROOM;";
        Statement statement = connection.createStatement();
        statement.executeUpdate(sql);
        sql = "Delete from ROOM;";
        statement = connection.createStatement();
        statement.executeUpdate(sql);
        for (Room r : room) {
            sql = isNullOrNotDescription(r.getDescriptionBeforeAttack(), r.getEnemy(), r);
            statement = connection.createStatement();
            statement.executeUpdate(sql);
        }
        for (ItemsinaRoom i : item) {
            sql = "Insert into ITEMSINAROOM values (" + i.getIdRoom() + "," + i.getIdItem() + "," + i.getId() + "," + i.getIdSpell() + "," + i.isPickedUp() + "," + i.isRead() + ");";
            statement = connection.createStatement();
            statement.executeUpdate(sql);
        }
    }

    /**
     * Query per inserire NULL dove il nemico non è presente.
     *
     * @param d
     * @param e
     * @param r
     * @return
     */
    public static String isNullOrNotDescription(String d, String e, Room r) {
        if (d == null && e == null) {
            return "Insert into ROOM values (" + r.getId() + ",'" + r.getName() + "',NULL,'" + r.getDescription().replaceAll("'", "''") + "','" + r.getDescriptionLook().replaceAll("'", "''") + "'," + r.getNorth() + "," + r.getSouth() + "," + r.getWest() + "," + r.getEast() + ",NULL);";
        } else if (d == null) {
            return "Insert into ROOM values (" + r.getId() + ",'" + r.getName() + "',NULL,'" + r.getDescription().replaceAll("'", "''") + "','" + r.getDescriptionLook().replaceAll("'", "''") + "'," + r.getNorth() + "," + r.getSouth() + "," + r.getWest() + "," + r.getEast() + ",'" + r.getEnemy() + "');";
        } else if (e == null) {
            return "Insert into ROOM values (" + r.getId() + ",'" + r.getName() + "','" + r.getDescriptionBeforeAttack().replaceAll("'", "''") + "','" + r.getDescription().replaceAll("'", "''") + "','" + r.getDescriptionLook().replaceAll("'", "''") + "'," + r.getNorth() + "," + r.getSouth() + "," + r.getWest() + "," + r.getEast() + ",NULL);";
        } else {
            return "Insert into ROOM values (" + r.getId() + ",'" + r.getName() + "','" + r.getDescriptionBeforeAttack().replaceAll("'", "''") + "','" + r.getDescription().replaceAll("'", "''") + "','" + r.getDescriptionLook().replaceAll("'", "''") + "'," + r.getNorth() + "," + r.getSouth() + "," + r.getWest() + "," + r.getEast() + ",'" + r.getEnemy() + "');";
        }
    }

    /**
     * Chiusura della connesione.
     *
     * @throws SQLException
     */
    public void closeConnection() throws SQLException {
        connection.close();
    }
}
