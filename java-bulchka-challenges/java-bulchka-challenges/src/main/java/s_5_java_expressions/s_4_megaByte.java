package s_5_java_expressions;

/**
 * **EXAMPLE INPUT/OUTPUT**
 *
 * printMegaBytesAndKiloBytes(2500); should print:
 * "2500 KB = 2 MB and 452 KB"
 *
 * printMegaBytesAndKiloBytes(-1024); should print:
 * "Invalid Value" because the parameter is less than 0.
 *
 * printMegaBytesAndKiloBytes(5000); should print:
 * "5000 KB = 4 MB and 904 KB"
 */
public class s_4_megaByte {

    // Converts a value in kilobytes into whole megabytes and leftover kilobytes.
    public static void printMegaBytesAndKiloBytes(int  kiloBytes){
        // Negative values are not valid inputs. This prints a warning; the method
        // then continues to calculate and print the conversion below.
        if(kiloBytes<0){
            System.out.println("Invalid Value");
        }

        // Integer division gives the number of complete 1024-KB megabytes.
        int megaBytes =kiloBytes/1024;

        // Modulo (%) gives the kilobytes left after taking out complete megabytes.
        int remainingKiloBytes =kiloBytes%1024;

        // Print the original amount and its converted parts (for example:
        // "2500 KB = 2 MB and 452 KB").
        System.out.println(kiloBytes +" KB = "+megaBytes +" MB and "+remainingKiloBytes+" KB");

    }
}
