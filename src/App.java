import java.util.Scanner;

public class App {
    public static void main(String[] args) throws Exception {
       var input = new Scanner(System.in);
       var salir = false;

        do{//hacemos un menu
            System.out.print(""" 
                   .: Ejercicios del modulo 1:.
                   ============================
                   1. Verificar numero negativo

                   0. Salir

                   Elija una opcion: """);

            var opcion = input.nextInt();
            input.nextLine(); //limpiamos el buffer
            switch (opcion) {
                case 1:
                    verificarNumero01(input);  
                    break;
                case 0:
                    salir = true;
                    break;
            
                default:
                    System.out.println("opcion incorrecta");
                    break;
            }
            System.out.println("\nPresiona ENTER para continuar");
            input.nextLine();
            System.out.println();

        } while (!salir);
       System.out.println("Hasta pronto!");
       input.close();
    }

    private static void verificarNumero01(Scanner input) {
        /*
        * Escriba un programa que permita ingresar un numero real e identifique si el 
        * numero es negativo, positivo o cero.
        */
        System.out.print("Por favor, ingrese el numero real a evaluar: ");
        var real = input.nextDouble();
        input.nextLine();

        if(real == 0) {
            System.out.println("El numero es cero.");
        } else if (real < 0){
            System.out.println("El numero es negativo.");
        } else {
            System.out.println("El numero es positivo");
        }

    }
}
