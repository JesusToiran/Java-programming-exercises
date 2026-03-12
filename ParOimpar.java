
package jtoiran.paroimpar;
import java.util.Scanner;
/**
 *Este programa solicita al usuario un numero por consola 
 *y determina si es par o impar utilizando el operador de módulo.
 * @author Jesus Toirán
 */
public class ParOimpar {

    public static void main(String[] args) {
        Scanner scan=new Scanner(System.in);
        System.out.println("Introduzca un numero: ");
        int a=scan.nextInt();
        if (a%2==0){
            System.out.println("El numero es par ");
        }else{
            System.out.println("El numero es impar");
        }
        scan.close();
    }
}
