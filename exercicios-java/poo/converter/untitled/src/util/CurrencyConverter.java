package util;

public class CurrencyConverter {

    public static final double IOF = 0.06;


    public static double calc(double dolarPrice, double amount) {
        return dolarPrice * amount;
    }

    public static double iofCalc(double dolarPrice, double amount){
        return calc(dolarPrice, amount) * IOF;

    }

    public static double result (double dolarPrice, double amount){
        return calc(dolarPrice, amount) + iofCalc(dolarPrice, amount);
    }

}

