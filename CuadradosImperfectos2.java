package OPTATIVA.UD2;

import java.math.BigInteger;
import java.util.Scanner;

public class CuadradosImperfectos2 {
    public static void main(String[] args) {
        
        Scanner sc = new Scanner(System.in);
        BigInteger numbg;
        String entrada;
        String cadenaFin = "0149";

        while (sc.hasNext()) {
            entrada = sc.nextLine();
            numbg = new BigInteger(entrada);
            String numbgString = numbg.toString(16);
            
            String ultimaCifra = numbgString.charAt(numbgString.length()-1) + "";

            if (cadenaFin.contains(ultimaCifra))
                System.out.println("NO SE");
            else
                System.out.println("IMPERFECTO");                
        }
    }
}
