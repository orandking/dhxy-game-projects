package org.come.init;

public class Main {
    public static void main(String[] args) {
        boolean sign = false;
        for (String arg : args) {
            if (arg.equals("-index"))sign = true;
        }
        if (sign){
            try {
                com.main.Main.duokai(args);
            } catch (Exception e) {
                e.printStackTrace();
            }
            return;
        }
    }
}
