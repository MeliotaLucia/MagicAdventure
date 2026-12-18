package uniba.map.magicadventure.serverclient;

import java.io.*;
import java.net.*;

import static uniba.map.magicadventure.MagicAdventure.engine;
import static uniba.map.magicadventure.MagicAdventure.parser;

/**
 * Server per la gestione degli aiuti degli indovinelli.
 */
public class HelpServer extends Thread {

    private static final int PORT = 12345;

    /**
     * Esecuzione del thread.
     */
    @Override
    public void run() {
        String[] outString = {"Stai invocando Flamme..."};
        parser.output(outString);
        if (engine.isItARiddle()) {
            try (ServerSocket serverSocket = new ServerSocket(PORT)) {
                try (Socket clientSocket = serverSocket.accept()) {
                    BufferedReader in = new BufferedReader(new InputStreamReader(clientSocket.getInputStream()));
                    PrintWriter out = new PrintWriter(clientSocket.getOutputStream(), true);

                    String request = in.readLine();
                    String[] outString1 = {"Flamme ti ha ascoltato..."};
                    parser.output(outString1);

                    String help = getHelpForRiddle(request);
                    out.println(help);
                } catch (IOException e) {
                    String[] outString1 = {"Flamme non è riuscita a sentirti..."};
                    parser.output(outString1);
                }
            } catch (IOException e) {
                String[] outString1 = {"Flamme non sta ascoltando..."};
                parser.output(outString1);
            }
        }
    }

    /**
     * Metodo per ricavare l'aiuto richiesto.
     */
    private static String getHelpForRiddle(String riddle) {
        String riddleAnsw;
        switch (riddle) {
            case "Sovrano Invisibile":
                riddleAnsw = "Mi sembra di sentire la voce flebile di mia madre...\n<<È ciò che misuriamo con orologi e calendari, ciò che passa mentre viviamo e che definisce il prima e il dopo.>>";
                break;
            case "Fardello Leggero":
                riddleAnsw = "Mi sembra di sentire la voce flebile di mia madre...\n<<È qualcosa che tutti facciamo naturalmente ogni giorno, ma se smettiamo troppo a lungo di farlo, possiamo rischiare la vita.>>";
                break;
            default:
                riddleAnsw = "Flamme non può aiutarti";
                break;
        }
        return riddleAnsw;
    }
}
