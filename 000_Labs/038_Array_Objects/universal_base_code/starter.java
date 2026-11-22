/*
 *	Author:  Cian Byrne
 *  Date: 11/20/26
*/

import pkg.*;
import java.util.*;

class starter {
	public static void main(String args[]) {
		Warrior[] warriors = new Warrior[100];
        Wizard[] wizards = new Wizard[100];
		int i=0;
        while (i<100) {
        warriors[i] = new Warrior("Gimli");
        wizards[i] = new Wizard("Gandolf");
            i =i+1;
        }
int warindex = 0;
int wizindex = 0;







while (warindex < warriors.length && wizindex < wizards.length) {
    wizards[wizindex].attack(warriors[warindex]);
    if (warriors[warindex].isDead()) {
    warindex++; }


            
    if (warindex < warriors.length && wizindex < wizards.length) {
        warriors[warindex].attack(wizards[wizindex]);
            if (wizards[wizindex].isDead()) {
                wizindex = wizindex+1;
    }}}

        
		
		
		if (wizindex < wizards.length) {
            int remwizz = wizards.length-wizindex;
            System.out.println("Wizards won with " + remwizz + " fighters left!");
        } else {
            int remwar = warriors.length - warindex;
            System.out.println("Warriors won with " + remwar + " fighters left!");
        }
    } }
