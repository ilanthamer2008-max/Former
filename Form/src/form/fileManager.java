/*
 * Click nbfs://nbhost/SystemFileSystem/Templates/Licenses/license-default.txt to change this license
 * Click nbfs://nbhost/SystemFileSystem/Templates/Classes/Class.java to edit this template
 */
package form;

import java.io.FileInputStream;
import java.io.FileOutputStream;
import java.io.IOException;
import java.io.ObjectInputStream;
import java.io.ObjectOutputStream;
import java.util.ArrayList;

/**
 *
 * @author ilafe01
 */
public class fileManager {

        public void saveToFile(ArrayList<Form> list) {
// Här Connectar både koderna som jag skrivit i mina andra projekt
            try {
                FileOutputStream fileOut = new FileOutputStream("savedKontaktLista.ser");
                {
                    ObjectOutputStream out = new ObjectOutputStream(fileOut);
                    out.writeObject(list);
                    out.flush();
                    out.close();
                    fileOut.close();
                }
            } catch (IOException ex) {
                System.out.println("PAP");
            }
        }

        public ArrayList<Form> readFromFile() {
            ArrayList<Form> list= new ArrayList<>();
            try {

                FileInputStream fileIn = new FileInputStream("savedKontaktLista.ser");

                ObjectInputStream oin = new ObjectInputStream(fileIn);
                list = (ArrayList<Form>) oin.readObject();
                oin.close();

            } catch (IOException ie) {
                System.out.println("APA");
            } catch (ClassNotFoundException ex) {
                System.out.println("APA2");
            }

            return list;

        }
    }



