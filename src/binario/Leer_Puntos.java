package binario;

import java.io.*;
public class Leer_Puntos {
    static void main(String[] args) {
        File f = new File("puntos.dat");
        Punto punto = null;
        try (ObjectInputStream in = new ObjectInputStream(new FileInputStream(f))) {
            while (true) {
                punto = (Punto) in.readObject();
                System.out.println(punto);
            }
        } catch (FileNotFoundException nffe) {
            System.out.println("Error de fichero");
        } catch (ClassNotFoundException cnfe) {
            System.out.println("Error de clase en el fichero");
        } catch (EOFException eofe) {
            System.out.println("Otro error");
        } catch (IOException ioe) {
            System.out.println("Error al leer el fichero total");
        }
    }
}
