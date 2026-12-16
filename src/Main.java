import java.util.Scanner;


public class Main {

    public static void main (String[] args) {
        Scanner sc = new Scanner(System.in);
        System.out.print("Ingrese anio: ");
        int año = sc.nextInt();
        if (año % 4 == 0 ){
            if( (año % 100 == 0 && año % 400 == 0) || (año % 100 != 0)) {
                System.out.println("Anio bisiesto.");
            }
            else {
                System.out.println("Anio no bisiesto.");
            }

        }
        else {
            System.out.println("Annio no bisiesto.");

        }
    }
}