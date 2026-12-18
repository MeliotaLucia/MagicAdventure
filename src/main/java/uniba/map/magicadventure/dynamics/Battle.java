package uniba.map.magicadventure.dynamics;

import java.util.Random;
import javax.swing.JOptionPane;
import java.awt.Container;
import java.sql.SQLException;

import uniba.map.magicadventure.characters.Actor;
import uniba.map.magicadventure.characters.Bat;
import uniba.map.magicadventure.characters.Snake;
import uniba.map.magicadventure.characters.Spider;

import static uniba.map.magicadventure.MagicAdventure.engine;
import static uniba.map.magicadventure.MagicAdventure.mas;
import static uniba.map.magicadventure.MagicAdventure.parser;

/**
 * Thread per la gestione dei combattimenti con i nemici comuni.
 */
public class Battle extends Thread {

    private final Actor hero = engine.getHero();
    private String e = engine.getThisRoom().getEnemy();
    private final Spider spider = new Spider(200);
    private final Snake snake = new Snake(250);
    private final Bat bat = new Bat(300);
    int nturnConfuso = 0;
    private final Container conBattle = new Container();

    /**
     * Costruttore vuoto di battle.
     */
    public Battle() {
    }

    /**
     * Costruttore di battle sapendo il nemico.
     *
     * @param e
     */
    public Battle(String e) {
        this.e = e;
    }

    /**
     * Esecuzione del thread.
     */
    @Override
    public void run() {
        engine.setAreWeBattle(true);
        try {
            Thread.sleep(6000);
        } catch (InterruptedException ex) {
            JOptionPane.showMessageDialog(mas.getFrame(), "Errore nell'attesa", "Alert", JOptionPane.ERROR_MESSAGE);
        }
        battlePanel();
        if (engine.getHero().getHP() > 0 && spider.getHP() > 0 && snake.getHP() > 0 && bat.getHP() > 0) {
            try {
                try {
                    Thread.sleep(6000);
                    
                } catch (InterruptedException ex) {
                    JOptionPane.showMessageDialog(mas.getFrame(), "Errore nell'attesa", "Alert", JOptionPane.ERROR_MESSAGE);
                }
                atkHero();
            } catch (SQLException ex) {
                JOptionPane.showMessageDialog(mas.getFrame(), "Errore nell'attesa", "Alert", JOptionPane.ERROR_MESSAGE);
            }
        }
        if (engine.getHero().getHP() <= 0) {
            mas.deadScene();
        } else if (spider.getHP() <= 0 || snake.getHP() <= 0 || bat.getHP() <= 0) {
            engine.setAreWeBattle(false);
            mas.setIsOther(false);
            mas.setOther(null);
            String[] out = {"Il " + traduzioneEnemy(e) + " è morto. Posso proseguire."};
            parser.output(out);
        }
        parser.setSp(null);
        parser.setSn(null);
        parser.setBa(null);
        hero.setSideAttacked(null);
    }

    /**
     * Metodo per la gestione grafica del combattimento.
     */
    public void battlePanel() {
        mas.setIsHero(false);
        mas.setIsOther(false);
        String[] out = {"Inizia il combattimento! Sarà meglio tenere a portata di mano il grimorio con gli incantesimi che conosco.\nMa devo fare attenzione: il nemico non aspetterà molto prima di riattacarmi!\n\nP.S. il comando per lanciare incantesimi è cast o lancia."};
        mas.setInputBar(conBattle, out, mas.setHero("src/main/resources/Images/hero.png"), mas.setOther(createPath()), 1, 0, false);
        mas.setIsHero(true);
        mas.setIsOther(true);
        mas.setOtherPath(createPath());
        conBattle.add(mas.getPanelCorrente());
        mas.getFrame().setContentPane(conBattle);
        mas.getFrame().setVisible(true);
    }

    /**
     * Metodo per la visualizzazione dell'immagine giusta in base al nemico
     * presente.
     *
     * @return
     */
    public String createPath() {
        return "src/main/resources/Images/" + traduzioneEnemy(e) + ".png";
    }

    /**
     * Metodo per la gestione dell'attacco del ragno.
     */
    public void atkSpider() {
        if (engine.getHero().getHP() > 0 && spider.getHP() > 0 && snake.getHP() > 0 && bat.getHP() > 0) {
            Random r = new Random();
            int n = r.nextInt(2);
            switch (n) {
                case 0:
                    spider.normalAttack(hero);
                    String[] out = {"OUCH! Mi è stato inflitto un danno di " + spider.getTestata().getDamage() + ".\nMi restano " + hero.getHP() + "/" + hero.getHPMAX() + "."};
                    parser.output(out);
                    break;
                case 1:
                    if (hero.isSideAttacked() == null) {
                        if (hero.isSideaAttackableSpider()) {
                            spider.getSideATK().resetCountDMG();
                            spider.specialAttack(hero);
                            hero.setSideAttacked(spider.getSideATK());
                            String[] out2 = {"Il ragno mi ha intrappolato nelle sue ragnatele! Mi è stato inflitto un danno di " + spider.getRagnatelaATK().getDamage() + ".\nLiberati delle ragnatele utilizzando 'svincolo 1', ma potrebbero volerci più turni!"};
                            parser.output(out2);
                        } else {
                            String[] out2 = {"Il ragno ha cercato di intrappolarmi nelle sue ragnatele ma ho la protezione di Svincolo 2!"};
                            parser.output(out2);
                        }
                    } else {
                        String[] out2 = {"Il ragno ha cercato di intrappolarmi nelle sue ragnatele ma sono già intrappolato!"};
                        parser.output(out2);
                    }
                    break;
            }
            try {
                Thread.sleep(3000);
            } catch (InterruptedException ex) {
                JOptionPane.showMessageDialog(mas.getFrame(), "Errore nell'attesa", "Alert", JOptionPane.ERROR_MESSAGE);
            }
            if (hero.isSideAttacked() != null) {
                if (spider.getSideATK().getCountDMG() > 0) {
                    spider.sideAttack(hero);
                    String[] out3 = {"Le ragnatele mi stringono sempre di più! Mi è stato inflitto un danno di " + spider.getSideATK().getDamage() + ".\nMi restano " + hero.getHP() + "/" + hero.getHPMAX()};
                    parser.output(out3);
                } else {
                    hero.setSideAttacked(null);
                }
            }
        }
    }

    /**
     * Metodo della gestione dell'attacco del serpente.
     */
    public void atkSnake() {
        if (engine.getHero().getHP() > 0 && spider.getHP() > 0 && snake.getHP() > 0 && bat.getHP() > 0) {
            Random r = new Random();
            int n = r.nextInt(2);
            switch (n) {
                case 0:
                    snake.normalAttack(hero);
                    String[] out = {"OUCH! Mi è stato inflitto un danno di " + snake.getTestata().getDamage() + ".\nMi restano " + hero.getHP() + "/" + hero.getHPMAX()};
                    parser.output(out);
                    break;
                case 1:
                    if (hero.isSideAttacked() == null) {
                        if (hero.isSideaAttackableSnake()) {
                            snake.getSideATK().resetCountDMG();
                            snake.specialAttack(hero);
                            hero.setSideAttacked(snake.getSideATK());
                            String[] out2 = {"Il serpente mi ha avvelenato col suo morso! Mi è stato inflitto un danno di " + snake.getMorsoVelenosoATK().getDamage() + ".\nCurati dal veleno utilizzando 'antidoto 1', ma potrebbero volerci più turni!"};
                            parser.output(out2);
                        } else {
                            String[] out2 = {"Il serpente ha provato ad avvelenarmi col suo morso ma ho la protezione di Antidoto 2!"};
                            parser.output(out2);
                        }
                    } else {
                        String[] out2 = {"Il serpente ha provato ad avvelenarmi col suo morso ma sono già stato avvelenato!"};
                        parser.output(out2);
                    }
                    break;
            }
            try {
                Thread.sleep(3000);
            } catch (InterruptedException ex) {
                JOptionPane.showMessageDialog(mas.getFrame(), "Errore nell'attesa", "Alert", JOptionPane.ERROR_MESSAGE);
            }
            if (hero.isSideAttacked() != null) {
                if (snake.getSideATK().getCountDMG() > 0) {
                    snake.sideAttack(hero);
                    String[] out3 = {"Il veleno si diffonde sempre di più! Mi è stato inflitto un danno di " + snake.getSideATK().getDamage() + ".\nMi restano " + hero.getHP() + "/" + hero.getHPMAX()};
                    parser.output(out3);
                } else {
                    hero.setSideAttacked(null);
                }
            }
        }
    }

    /**
     * Metodo gestione per l'attacco del pipistrello.
     */
    public void atkBat() {
        if (engine.getHero().getHP() > 0 && spider.getHP() > 0 && snake.getHP() > 0 && bat.getHP() > 0) {
            Random r = new Random();
            int n = r.nextInt(2);
            switch (n) {
                case 0:
                    bat.normalAttack(hero);
                    String[] out = {"OUCH! Mi è stato inflitto un danno di " + bat.getTestata().getDamage() + ".\nMi restano " + hero.getHP() + "/" + hero.getHPMAX()};
                    if (hero.isSideAttacked() != null) {
                        mas.setInputBar(conBattle, out, mas.setHero("src/main/resources/Images/hero.png"), mas.setOther(createPath()), 1, 0, false);
                    } else {
                        parser.output(out);
                    }
                    break;
                case 1:
                    if (hero.isSideAttacked() == null) {
                        bat.getSideATK().resetCountDMG();
                        bat.specialAttack(hero);
                        hero.setSideAttacked(bat.getSideATK());
                        Random confuso = new Random();
                        nturnConfuso = confuso.nextInt(4) - 1;
                        String[] out2 = {"Il pipistrello mi ha stordito col suo ruggito! Mi è stato inflitto un danno di " + bat.getSideATK().getDamage() + ".\nIl suono del suo ruggito è assordante! Potrei restare confuso per un po'."};
                        parser.outputUnWriteble(out2);
                    } else {
                        String[] out2 = {"Il pipistrello ha provato a stordirmi ma sono già confuso!"};
                        parser.outputUnWriteble(out2);
                    }
                    break;
            }
            try {
                Thread.sleep(3000);
            } catch (InterruptedException ex) {
                JOptionPane.showMessageDialog(mas.getFrame(), "Errore nell'attesa", "Alert", JOptionPane.ERROR_MESSAGE);
            }
            if (hero.isSideAttacked() != null) {
                if (bat.getSideATK().getCountDMG() > nturnConfuso) {
                    bat.sideAttack(hero);
                    bat.getSideATK().setcountDMG();
                    String[] out3 = {"Sono confuso, non riesco ad attaccare! Mi è stato inoltre inflitto un danno di " + bat.getSideATK().getDamage() + "\nMi serviranno ancora " + (Math.abs(bat.getSideATK().getCountDMG() - nturnConfuso) + 1) + " turni!"};
                    parser.outputUnWriteble(out3);
                } else {
                    hero.setSideAttacked(null);
                    String[] out3 = {"Mi sono ripreso, posso ritornare a combattere!"};
                    parser.output(out3);
                }
            }

        }

    }

    /**
     * Metodo per la verifica del nemico presente e attacco dell'eroe.
     *
     * @throws SQLException
     */
    public void atkHero() throws SQLException {
        if (engine.getHero().getHP() > 0 && spider.getHP() > 0 && snake.getHP() > 0 && bat.getHP() > 0) {
            e = e.toLowerCase();
            switch (e) {
                case "spider":
                    parser.setSp(this.spider);
                    break;
                case "snake":
                    parser.setSn(this.snake);
                    break;
                case "bat":
                    parser.setBa(this.bat);
                    break;
            }
            atkEnemy();
        }

    }

    /**
     * Metodo per la gestione dell'attacco del nemico.
     *
     * @throws SQLException
     */
    public void atkEnemy() throws SQLException {
        if (engine.getHero().getHP() > 0 && spider.getHP() > 0 && snake.getHP() > 0 && bat.getHP() > 0) {
            e = e.toLowerCase();
            try {
                Thread.sleep(6000);
            } catch (InterruptedException ex) {
                JOptionPane.showMessageDialog(mas.getFrame(), "Errore nell'attesa", "Alert", JOptionPane.ERROR_MESSAGE);
            }
            switch (e) {
                case "spider":
                    atkSpider();
                    break;

                case "snake":
                    atkSnake();
                    break;

                case "bat":
                    atkBat();
                    break;
            }
            atkHero();
        }
    }

    /**
     * Metodo per la traduzione del nemico dall'inglese all'italiano.
     *
     * @param e
     * @return
     */
    public String traduzioneEnemy(String e) {
        switch (e) {
            case "spider":
                e = "ragno";
                break;
            case "snake":
                e = "serpente";
                break;
            case "bat":
                e = "pipistrello";
                break;
        }
        return e;
    }
}
