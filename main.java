public class main {
    public static void main(String[] args) {
        java.util.Scanner scanner = new java.util.Scanner(System.in);
        System.out.print("Ingrese el primer lado del triángulo: ");
        int lado1 = scanner.nextInt();
        System.out.print("Ingrese el segundo lado del triángulo: ");
        int lado2 = scanner.nextInt();
        System.out.print("Ingrese el tercer lado del triángulo: ");
        int lado3 = scanner.nextInt();

        if (lado1 <= 0 || lado2 <= 0 || lado3 <= 0) {
            System.out.println("Los lados deben ser números positivos.");
        } else if (lado1 + lado2 > lado3 && lado1 + lado3 > lado2 && lado2 + lado3 > lado1) {
            if (lado1 == lado2 && lado2 == lado3) {
                System.out.println("El triángulo es equilátero.");
            } else if (lado1 == lado2 || lado1 == lado3 || lado2 == lado3) {
                System.out.println("El triángulo es isósceles.");
            } else {
                System.out.println("El triángulo es escaleno.");
            }
        } else {
            System.out.println("Las medidas no forman un triángulo válido.");
        }
        Triangulo=new Triangulos();
        scanner.close();
    }

}
