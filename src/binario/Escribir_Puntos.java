package binario;

import java.io.*;
import java.util.Scanner;

public class Escribir_Puntos {
    public static void main(String[] args) {

        Punto p1=new Punto(3,4);
        Punto p2=new Punto(5,6);
        Punto p3=new Punto(7,8);
        File f=new File("puntos.dat");

        try(ObjectOutputStream out = new ObjectOutputStream(new FileOutputStream(f))){
            out.writeObject(p1);
            out.writeObject(p2);
            out.writeObject(p3);
        }catch (FileNotFoundException fnfe){
            System.out.println("Error en el fichero");
        }catch (IOException ioe){
            System.out.println("Otro error");
        }
    }
}
