/*
 * To change this license header, choose License Headers in Project Properties.
 * To change this template file, choose Tools | Templates
 * and open the template in the editor.
 */
package gamesaverage;
import java.util.Scanner;
import javax.swing.*;
/**
 *
 * @author Contributor
 */
public class GamesAverage {

    /**
     * @param args the command line arguments
     */
    public static void main(String[] args) {
        // TODO code application logic here
        String name, sname ;
        int score , avgscore =0;
        int x = Integer.parseInt(JOptionPane.showInputDialog("How many players do you have?"));
        
        for (int i = 0; i <= x; i++) {
            Scanner scans = new Scanner(JOptionPane.showInputDialog("Enter players name, surname and score : ")).useDelimiter(" ");
            name = scans.next();
            sname = scans.next();
            score = scans.nextInt();
            scans.close();
            avgscore = avgscore + score;
            System.out.println(name + " " +sname +"\t" +score + "\n");
            
        }
        System.out.println("The avrage score is :" + avgscore/x);
        
      
    }
    
}
