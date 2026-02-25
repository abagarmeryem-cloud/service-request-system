package com.example.ssrps.util;

import java.io.FileWriter;
import java.io.IOException;
import java.time.LocalDateTime;

public class FileLogUtil {
    private static final String FILE_PATH = "logs/processing.log";

    public static synchronized void write(String message){
        try(FileWriter write=new FileWriter(FILE_PATH, true)){
            write.write(LocalDateTime.now()+" - "+message+"/n");
        } catch (IOException e) {
            System.err.println("Erreur écriture fichier log");
        }
    }
}
