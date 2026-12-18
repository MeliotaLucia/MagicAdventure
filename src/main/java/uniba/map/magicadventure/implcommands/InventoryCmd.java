package uniba.map.magicadventure.implcommands;

import uniba.map.magicadventure.types.Command;
import uniba.map.magicadventure.datastructures.Inventory;
import java.awt.Color;
import java.awt.Container;
import java.awt.Font;
import java.awt.event.ActionEvent;
import javax.swing.JButton;
import javax.swing.JPanel;
import javax.swing.JTextArea;
import static uniba.map.magicadventure.MagicAdventure.mas;
import static uniba.map.magicadventure.MagicAdventure.parser;

/**
 * Classe per la gestione del comando inventory.
 */
public class InventoryCmd extends Command {

    /**
     * Esecuzione del comando inventory.
     *
     * @param myInv
     */
    public static void action(Inventory myInv) {
        Container conInv = new Container();
        JPanel inventoryPage = mas.initPanel("src/main/resources/Images/inventory.jpg");
        JTextArea text = new JTextArea();
        JTextArea title = new JTextArea();
        Color color = new Color(222, 182, 133);
        text.setBackground(color);
        title.setBackground(color);
        text.setBounds(50, 100, 1000, 500);
        text.setText(myInv.toString());
        text.setFont(new Font("georgia", Font.PLAIN, 16));
        title.setBounds(50, 50, 1000, 50);
        title.setText("\t\t                  Inventory \n\n");
        title.setFont(new Font("georgia", Font.PLAIN, 24));
        title.setEditable(false);
        text.setEditable(false);
        JButton exit = new JButton("X");
        exit.setBounds(1000, 50, 50, 50);
        exit.setBackground(Color.red);
        exit.setForeground(Color.white);
        exit.addActionListener((ActionEvent e) -> {
            String[] out = {""};
            parser.output(out);
        });
        conInv.add(exit);
        conInv.add(title);
        conInv.add(text);
        conInv.add(inventoryPage);
        mas.getFrame().getContentPane().removeAll();
        mas.getFrame().setContentPane(conInv);
        mas.getFrame().setVisible(true);
    }
}
