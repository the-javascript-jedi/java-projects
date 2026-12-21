package s_5_java_expressions;

/**
 * **EXAMPLE INPUT/OUTPUT**
 *A leap year is a year that is divisible by 4 but not 100.

If it's divisible by 100, it has to be divisible by 400.
 * isLeapYear(1600); should return:
 * true
 *
 * isLeapYear(2017); should return:
 * false
 *
 * isLeapYear(2000); should return:
 * true
 *
 * isLeapYear(-1600); should return:
 * false
 */
public class s_6_leap_year {

    public static boolean isLeapYear(int year){
        if (year < 1 || year > 9999) {
            return false;
        }

        return year % 4 == 0 && (year % 100 != 0 || year % 400 == 0);
    }
}
