/*
 * To change this license header, choose License Headers in Project Properties.
 * To change this template file, choose Tools | Templates
 * and open the template in the editor.
 */
package gamesaveragequestion2;
import java.io.File;
import java.io.FileNotFoundException;
import java.util.Scanner;
import javax.swing.*;
/**
 *
 * @author Contributor
 */
public class GamesAveragequestion2 {

    /**
     * @param args the command line arguments
     */
    public static void main(String[] args) throws FileNotFoundException {
        // TODO code application logic here
            String name, sname, line = "" ;
        int score , avgscore , count;
        count = 0;
        avgscore =0;
        score = 0;
        
        Scanner scn = new Scanner(new File ("PlayerInfo.txt"));
        
        while (scn.hasNext()){
            count++;
            line = scn.nextLine();
            Scanner scline = new Scanner(line).useDelimiter("#");
            name = scline.next();
            sname = scline.next();
            score = scline.nextInt();
            scline.close();
            
            avgscore = avgscore + score;
            System.out.println(name +" "+sname+"\t"+score+"\n");    
        }
        
        scn.close();
        System.out.println("The average score is :" + avgscore/count);
        
        String s1="Beginners";
s1= s1.concat("Book").concat(".").concat("com");
        System.out.println(s1);  
        
        
    }
    
}
