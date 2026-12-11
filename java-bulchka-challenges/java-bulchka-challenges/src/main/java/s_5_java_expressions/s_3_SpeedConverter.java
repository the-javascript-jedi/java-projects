package s_5_java_expressions;

/**
 * **EXAMPLE INPUT/OUTPUT**
 *
 * toMilesPerHour(95.75); returns 60.
 * toMilesPerHour(-10.0); returns -1 because the parameter is less than 0.
 *
 * printConversion(95.75); should print:
 * 95.75 km/h = 60 mi/h
 *
 * printConversion(-5); should print:
 * Invalid Value
 *
 * printConversion(0); should print:
 * 0.0 km/h = 0 mi/h
 */
public class s_3_SpeedConverter {
    public static long toMilesPerHour(double kilometersPerHour){
//multiply the number of kilometers by 0.621371
        if (kilometersPerHour < 0) {
            return -1;
        }
        return Math.round(kilometersPerHour / 1.609);

    }

    public static void printConversion(double kilometersPerHour){
        // "2.0km/h = 1 mi/h", but "2.0 km/h = 1 mi/h"
        long milesPerHour=toMilesPerHour(kilometersPerHour);
        if(kilometersPerHour==0){
            System.out.println("0.0 km/h = 0 mi/h");
        }
        else if(kilometersPerHour<0){
            System.out.println("Invalid Value");
        }else{

            System.out.println(kilometersPerHour +" km/h = " +milesPerHour+" mi/h");
        }
    }

    public static void main(String[] args) {
    System.out.println(toMilesPerHour(-10.0));   // expect -1
    System.out.println(toMilesPerHour(95.75));   // expect 60
    printConversion(95.75);                      // 95.75 km/h = 60 mi/h
    printConversion(-5);                         // Invalid Value
    printConversion(0);                          // 0.0 km/h = 0 mi/h
}

}
