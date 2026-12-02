/*
 *	Author: Cian Byrne
 *  Date: 11/22/26
 * 	Collaborator(s): 
*/

import java.util.*;
import pkg.*;

class starter {
	public static void main(String args[]) {
        Scanner sc = new Scanner(System.in);
        System.out.println("Please enter a difficulty level: 1, 2, or 3");
        int diff = sc.nextInt();
        sc.nextLine();

        /* 
            Basics of the game:
            - Given a set of words, the player must memorize the colors
            - After a 5 second delay, the player must type in each color one at a time on separate lines
            - At any point, if they type in an incorrect color, the game ends. The game will print out the correct colors.
            - If they get them all right, the game will continue and add one more word to the series.
            - The series changes every round.
        // */

        // //  Given the Colors class, use the following method calls to help this program.
        // Colors.print("Test 1");         // This prints out the value given without a new line   
        // Colors.println("Test 2");       // This prints out the value given then a new line
        // Colors.print("Test 3", "BRIGHT_Red");       // 2 String parameters: Value, Color of text
        // Colors.println("Test 4", "BRIGHT_Red");     // 2 String parameters: Value, Color of text WITH a new line after
        // Colors.print("Test 5", "BRIGHT_Red", "BG_Blue");         // 3 String parameters: Value, Color of text, Color of background
        // Colors.println("Test 6", "BRIGHT_Red", "BG_Blue");       // 3 String parameters: Value, Color of text, Color of background WITH a new line after
        // // Notice: for the colors, you must concatenate "BRIGHT_" or "BG_" to the input parameter to get the bright or background versions of the colors.

        // Feel free to comment out the test code above when you start your assignment

        if(diff == 1){
            int round = 1;
            boolean playing = true;

            
            
while (playing) {
    String[] words= new String[round];
    System.out.println("--------------------------------");
    for (int i = 0; i<round; i++) {
        words[i] = getColorWord();
        System.out.println(words[i]+" ");
    }



            System.out.println();
            System.out.println("--------------------------------");

                System.out.println("Memorize the phrase above!");
                System.out.print("You have : ");
                delay(5);

                for (int i= 0; i<24; i++) {
                    System.out.println();
                }

                System.out.println("Please enter the words that you saw on separate lines!");
                String[] guesses = new String[round];
                for (int i=0; i<round; i++) {
                    guesses[i] = sc.nextLine();
                }

                boolean lost = false;
                int i = 0;
                while (!lost && i<round) {
                    if (!guesses[i].equalsIgnoreCase(words[i])) {
                        lost=true;
                    } i++;
                }

                if (lost) {
                    System.out.println("You got it wrong! Try again!");
                    System.out.print("WORDS ");
                    printArray(words);
                    playing=false;
                } 
                
                else {
                    System.out.println("You got it! Onto the next level!");
                    round =round + 1;
                }}}
        
        
        



        
        
        
        
        
        
        else if(diff == 2){
            int round= 1;
            boolean playing=true;

            while (playing) {
                String[] words = new String[round];
                String[] textcolors = new String[round];



                System.out.println("--------------------------------");
                for (int i = 0; i<round; i++) {
                    words[i] = getColorWord();
                    textcolors[i]= getColorWord();
                    Colors.println(words[i]+" ", textcolors[i]);
}




        System.out.println();
        System.out.println("--------------------------------");

            
            System.out.println("Memorize the phrase above!");
            System.out.print("You have : ");
            
            delay(5);

                
                for (int i = 0; i<24; i++) {
                    System.out.println();
                }
                int mode = (int)(Math.random()*2);
                String[] target;
                String label;
                
                
                if (mode == 0) {
                    target = words;
                    label = "WORDS";
                } 
                else {
                    target=textcolors;
                    label="TEXT COLORS";
                }


                System.out.println("Please enter the " + label + " that you saw on separate lines!");
                String[] guesses = new String[round];
                for (int i = 0; i<round; i++) {
                    guesses[i] = sc.nextLine();
                } boolean lost = false;
            int i = 0;
            while (!lost && i<round) {
                if (!guesses[i].equalsIgnoreCase(target[i])) {
                    lost = true;
                }
                i++;}



                if (lost) {
                    System.out.println("You got it wrong! Try again!");
                    System.out.print("WORDS ");
                    printArray(words);
                    System.out.print("TEXT COLORS ");
                    printArray(textcolors);
                    playing = false;
                } 
                
                else {
                    System.out.println("You got it! Onto the next level!");
                    round++;
                }}}
        
        
        
        


        
        else if(diff == 3){
          int round = 1;
            boolean playing=true;

            while (playing) {
                String[] words = new String[round];
                String[] textcolors = new String[round];
                String[] bgColors = new String[round];

                
                
                
                System.out.println("--------------------------------");
                for (int i = 0; i<round; i++) {
                    words[i] = getColorWord();
                    textcolors[i] = getColorWord();
                    bgColors[i] = getColorWord();
                    while (bgColors[i].equalsIgnoreCase(textcolors[i])) {
                        bgColors[i] = getColorWord();
                    }
                    Colors.println(words[i]+ " ", textcolors[i], "BG_"+bgColors[i].toUpperCase());
                }




                System.out.println();
                System.out.println("--------------------------------");

                System.out.println("Memorize the phrase above!");
                System.out.print("You have : ");
                delay(5);

                for (int i = 0; i<24; i++) {
                    System.out.println();
    }

                int mode = (int)(Math.random()*3);
                String[] target;
                String label;
                if (mode == 0) {
                    target = words;
                    label = "WORDS";
                } else if (mode == 1) {
                    target = textcolors;
                    label = "TEXT COLORS";
            } else {
                    target = bgColors;
                    label = "BG COLORS";
                }

                System.out.println("Please enter the " + label + " that you saw on separate lines!");
                String[] guesses = new String[round];
                for (int i = 0; i<round; i++) {
                    guesses[i] = sc.nextLine();
                }

        boolean lost = false;
        int i = 0;
        while (!lost && i<round) {
        if (!guesses[i].equalsIgnoreCase(target[i])) {
            lost = true;
    }
        i++;
        }

                if (lost) {
                    System.out.println("You got it wrong! Try again!");
                    System.out.print("WORDS ");
                    printArray(words);
                    
                    System.out.print("TEXT COLORS ");
                    printArray(textcolors);
                    
                    System.out.print("BG COLORS ");
                    printArray(bgColors);
                    playing = false;
                } 
                
                
                else {
                    System.out.println("You got it! Onto the next level!");
                    round++;
                }
            }  
        }
        
        
        
        else {
            System.out.println("Wrong number, try again.");
        }
    }

    // This method should take in a String array as a parameter and print out each element in the array.
    public static void printArray(String[] arr){
        for(int i = 0; i < arr.length; i++){
            System.out.print(arr[i] + " ");
        }
        System.out.println();
	}


    // This method can be called to return a random color. This syntax is the correct syntax for the Colors class. 
    public static String getColorWord(){
        int rand = (int)(Math.random()*5);
        switch (rand){
            case 0: return "Purple";
            case 1: return "Red";
            case 2: return "Green";
            case 3: return "Yellow";
            case 4: return "Blue";
            default: return "White";
        }
    }

    // This method can be called to delay for a certain number of seconds.
    // The parameter count represents the number of seconds to delay.
    public static void delay(int count){
        for (int i = 0; i < count; i++) {
			System.out.print(count-i);
			try{
				Thread.sleep(1000);
			}
			catch(InterruptedException e){
				e.printStackTrace();
			}
        }
    }
}
