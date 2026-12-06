package s_5_java_expressions;

/**
 * **EXAMPLE INPUT/OUTPUT**
 *
 * shouldWakeUp(true, 1); should return:
 * true
 *
 * shouldWakeUp(false, 2); should return:
 * false because the dog is not barking.
 *
 * shouldWakeUp(true, 8); should return:
 * false because 8 is not before 8 or after 22.
 *
 * shouldWakeUp(true, -1); should return:
 * false because hourOfDay must be between 0 and 23.
 *
 * shouldWakeUp(true, 23); should return:
 * true
 */
public class s_5_barking_dog {
    public static boolean shouldWakeUp(boolean barking, int hourOfDay){
        if(barking&&(hourOfDay<0||hourOfDay>23))
        return false;
        else if(barking&&(hourOfDay<8||hourOfDay>22)){
                    return true;
                }

                else{
                    return false;
                }
    }
}
