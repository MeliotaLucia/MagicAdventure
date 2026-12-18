package uniba.map.magicadventure.implcommands;

import uniba.map.magicadventure.characters.Actor;
import static uniba.map.magicadventure.MagicAdventure.parser;

/**
 * Classe per la gestione del comando showHP.
 */
public class ShowHPCmd {

    /**
     * Esecuzione del comando showHP.
     *
     * @param hero
     */
    public static void action(Actor hero) {
        String[] out = {"I miei HP attuali sono:\n" + hero.getHP() + "/" + hero.getHPMAX()};
        parser.output(out);
    }
}
