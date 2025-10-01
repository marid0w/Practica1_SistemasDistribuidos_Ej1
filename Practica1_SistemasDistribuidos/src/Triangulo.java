import java.util.Scanner;
import java.lang.Math;

public class Triangulo {
    private float lado1, lado2, lado3;
    private Scanner scanner;
    private String tipo;
    private float perimetro;
    private float sp;
    private float area;

    // Metodo estatico para trabajar con triangulos
    public static void triangulo(){
        Scanner scanner = new Scanner(System.in);
        // Solicita la medida del lado 1
        System.out.print("Introduzca la medida del lado 1: ");
        float lado1 = scanner.nextFloat();

        // Solicita la medida del lado 2
        System.out.print("Introduzca la medida del lado 2: ");
        float lado2 = scanner.nextFloat();

        // Solicita la medida del lado 3 (base)
        System.out.print("Introduzca la medida del lado 3 (base del triangulo): ");
        float lado3 = scanner.nextFloat();
        System.out.println("=====================================================================");

        // Verifica si se puede construir el triangulo con esas medidas
        if ((lado1 + lado2) <= lado3){
            System.out.println("\nNo es posible construir un triangulo con estas medidas.");
        }else{
            System.out.println("\nEs posible construir un triangulo con estas medidas.");
            // Determina el tipo de triangulo
            if((lado1 == lado2) && (lado1 == lado3)){
                System.out.println("Es un triangulo equilátero.");
            } else if ((lado1 == lado2) && (lado1 != lado3)) {
                System.out.println("Es un triangulo isosceles.");
            } else {
                System.out.println("Es un triangulo escaleno.");
            }
            // Calcula el perimetro
            float perimetro = lado1 + lado2 + lado3;
            System.out.println("El perimetro del triangulo es " + perimetro);

            // Calcula el semiperímetro
            float sp = perimetro/2;
            // Calcula el area usando la formula de Heron
            float area = (float) Math.sqrt(sp * (sp - lado1) * (sp - lado2) * (sp - lado3));
            System.out.println("El area del triangulo es " + area);
        }
    }
}
