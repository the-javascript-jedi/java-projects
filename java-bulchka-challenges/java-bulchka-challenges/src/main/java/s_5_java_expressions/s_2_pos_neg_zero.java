package s_5_java_expressions;

public class s_2_pos_neg_zero {
public void checkNumber(int number){
    if(number>0){
        System.out.println("positive");
    } else if (number<0) {
        System.out.println("negative");
    }else{
        System.out.println("zero");
    }
}

public static void main(String args[]){
    s_2_pos_neg_zero numberCheck=new s_2_pos_neg_zero();
    numberCheck.checkNumber(6);
    numberCheck.checkNumber(-6);
    numberCheck.checkNumber(0);
}
}
