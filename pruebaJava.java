package Java;
import java.util.Scanner;

public class pruebaJava{
    public static void main(String[] args) {
         // Crear un objeto Scanner para leer la entrada del usuario
    int numero;
    int suma = 0;
Scanner scaner = new Scanner(System.in);
System.out.println("Ingrese un número entero: ");
while (true) {
    numero = scaner.nextInt();
    if (numero < 0) {
        break;
    }
    suma += numero;
System.out.println("La suma actual es: " + suma);

}

    }
}
