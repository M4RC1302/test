package com.gaestebuch;

import io.javalin.Javalin;
import java.nio.file.Files;
import java.nio.file.Paths;
import java.nio.file.StandardOpenOption;
import java.util.List;

public class Main {
    public static void main(String[] args) {
        // Startet den Server
        Javalin app = Javalin.create().start(8080);
        String datei = "messages.txt";

        // Seite anzeigen
        app.get("/", ctx -> {
            String html = "<h1>Willkommen zum Gastbuch!</h1>";
            html += "<h2> Hinterlasse gerne eine Nachricht! </h2>";
            // Formular
            html += "<form action='/add' method='post'>";
            html += "<h2> Name:<br> <input type='text' name='p_name' required><br>";
           
            html += "<h2> Text:<br> <textarea name='p_msg' required></textarea><br>";

            html += "<br> <button type='submit'>Nachricht abschicken</button>";
            html += "</form><hr>";
            
            html += "<h2>Nachrichten:</h2>";

            try {
                List<String> zeilen = Files.readAllLines(Paths.get(datei));
                for (String z : zeilen) {
                    html += "<p>" + z + "</p>";
                }
            } catch (Exception e) {
                html += "Noch leer.";
            }

            ctx.html(html);
        });

        // Speichern
        app.post("/add", ctx -> {
            String n = ctx.formParam("p_name");
            String m = ctx.formParam("p_msg");
            
            String eintrag = "<b>" + n + "</b>: " + m + "<br>\n";

            try {
                Files.write(Paths.get(datei), eintrag.getBytes(), 
                            StandardOpenOption.CREATE, StandardOpenOption.APPEND);
            } catch (Exception e) {
                System.out.println("Fehler!");
            }

            ctx.redirect("/");
        });
    }
}