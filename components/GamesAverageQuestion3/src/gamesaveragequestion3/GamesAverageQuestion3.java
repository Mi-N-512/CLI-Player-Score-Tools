/*
 * To change this license header, choose License Headers in Project Properties.
 * To change this template file, choose Tools | Templates
 * and open the template in the editor.
 */
package gamesaveragequestion3;

import java.io.File;
import java.io.FileWriter;
import java.io.IOException;
import java.util.Scanner;
import javax.swing.JOptionPane;

/**
 *
 * @author Contributor
 */
public class GamesAverageQuestion3 {

    /**
     * @param args the command line arguments
     */
    public static void main(String[] args) throws IOException {
        // TODO code application logic here
           String name, sname ;
        int score , avgscore =0;
        int x = Integer.parseInt(JOptionPane.showInputDialog("How many players do you have?"));
        String fullname= "";
        
        
        for (int i = 0; i <= x; i++) {
            Scanner scans = new Scanner(JOptionPane.showInputDialog("Enter players name, surname and score : ")).useDelimiter(" ");
            name = scans.next();
            sname = scans.next();
            score = scans.nextInt();
            scans.close();
            avgscore = avgscore + score;
            System.out.println(name + " " +sname +"\t" +score + "\n");
            fullname= name + "#" +sname +"#" +score;
        }
        System.out.println("The avrage score is :" + avgscore/x);
     
        
        Scanner scan = new Scanner(fullname);
       // String pname= JOptionPane.showInputDialog("Enter the full detials and use # to space out information. ");
       
            while(scan.hasNextLine()){
                fullname = fullname.concat(scan.nextLine()+"\n");
        }
         FileWriter fw = new FileWriter("PlayerInfo.txt"); 
            fw.write(fullname);
            fw.close();
    }
    
}
