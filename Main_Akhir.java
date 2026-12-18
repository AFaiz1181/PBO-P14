/*
 * To change this license header, choose License Headers in Project Properties.
 * To change this template file, choose Tools | Templates
 * and open the template in the editor.
 */
package Modul;

import javax.swing.SwingUtilities;
import Modul.FormLaundry_Akhir;

public class Main_Akhir {

    public static void main(String[] args) {

        SwingUtilities.invokeLater(new Runnable() {

            public void run() { // @Override

                new FormLaundry_Akhir().setVisible(true);

            }

        });
    }
}