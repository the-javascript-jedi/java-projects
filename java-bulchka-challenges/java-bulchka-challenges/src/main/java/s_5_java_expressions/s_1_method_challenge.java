package s_5_java_expressions;

/**
 * **EXAMPLE INPUT/OUTPUT**
 *
 * calculateHighScorePosition(1500); returns 1.
 * displayHighScorePosition("Tim", 1); prints:
 * Tim managed to get into position 1 on the high score list
 *
 * calculateHighScorePosition(125); returns 3.
 * displayHighScorePosition("Jim", 3); prints:
 * Jim managed to get into position 3 on the high score list
 */
public class s_1_method_challenge {    // Method 1: prints a message and returns nothing ("void").
    // Parameters: the player's name and their position on the high score list.
    // It's not "static", so you need an object to call it (see main below).
    public void displayHighScorePosition(String playerName, int playerPosition){
        // "+" joins strings and values together, like a template literal in JS:
        // `${playerName} managed to get into position ${playerPosition} on the high score list`
        System.out.println(playerName +" managed to get into position " +playerPosition+" on the high score list");
    }

    // Method 2: takes a score and returns a position from 1 to 4.
    // "Integer" is the return type, so every path must return a number.
    public int calculateHighScorePosition(int playerScore){

        // Checks run top to bottom and the first true one wins.
        if(playerScore>=1000){
          return 1;   // 1000 or more -> position 1
        // BUG: "playerScore<100" should be "playerScore<1000".
        // A score can't be >=500 and <100 at the same time, so this branch never runs.
        } else if (playerScore>=500&&playerScore<100) {
            return 2;   // meant to be 500 to 999 -> position 2
        }else if (playerScore>=100&&playerScore<500) {
            return 3;   // 100 to 499 -> position 3
        }else {
            return 4;   // anything else (below 100) -> position 4
        }
        }


        // Entry point: Java starts running your program here.
        // "static" means it belongs to the class, so it can run without an object.
        public static void main(String[] args) {
            // Create an object of this class so we can call its non-static methods.
            // JS equivalent: const challenge = new s_1_method_challenge();
            s_1_method_challenge challenge=new s_1_method_challenge();

            // Get Tim's position from his score, store it, then pass it to the display method.
            // (Despite the name, person1Score holds a position, not a score.)
            int person1Score=challenge.calculateHighScorePosition(1500);
            challenge.displayHighScorePosition("Tim",person1Score);

            int person2Score=challenge.calculateHighScorePosition(125);
            challenge.displayHighScorePosition("Jim",person2Score);
        }
    }



