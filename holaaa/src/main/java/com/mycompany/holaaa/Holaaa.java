package com.mycompany.holaaa;

import java.io.File;
import java.io.IOException;
import java.io.RandomAccessFile;

public class Holaaa {
    public static void main(String[] args) {
        File archivo = new File("holaaa/cine_granada/Miércoles/sesiones.txt");

        
        archivo.getParentFile().mkdirs();

        try (RandomAccessFile raf = new RandomAccessFile(archivo, "rws")) {
            raf.writeBytes("Titanic (1998): 17:00 - 20:15\n");

            
            raf.seek("Titanic (".length());
            raf.writeBytes("1997");

            raf.seek(0); 

            String linea;
            while ((linea = raf.readLine()) != null) {
                System.out.println(linea);
            }
        } catch (IOException e) {
            e.printStackTrace();
        }
    }
}