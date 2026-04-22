import java.text.DecimalFormat;
import java.util.*;
import java.text.NumberFormat;
class Main
{
    public static void main(String[] args){
        Scanner input = new Scanner(System.in);
        double payment;
        payment = input.nextDouble();
        NumberFormat us = NumberFormat.getCurrencyInstance(Locale.US);
        String res=us.format(payment);
        System.out.println( "US: " + res);

        Locale india = new Locale("en", "IN");
        NumberFormat in = NumberFormat.getCurrencyInstance(india);
        String res3=in.format(payment);
        System.out.println( "India: " + res3);

        NumberFormat ch = NumberFormat.getCurrencyInstance(Locale.CHINA);
        String res1=ch.format(payment);
        System.out.println( "China: " + res1);

        NumberFormat fr = NumberFormat.getCurrencyInstance(Locale.FRANCE);
        String res2=fr.format(payment);
        System.out.println( "France: " + res2);







    }
}

