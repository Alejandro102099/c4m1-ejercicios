import java.util.Scanner;

public class App {
    public static void main(String[] args) throws Exception {
        var input = new Scanner(System.in);
        var salir = false;

        do {// hacemos un menu
            System.out.print("""
                    .: Ejercicios del modulo 1:.
                    ============================
                    1. Verificar numero negativo
                    9. Venta de camisas

                    0. Salir

                    Elija una opcion: """);

            var opcion = input.nextInt();
            input.nextLine(); // limpiamos el buffer
            switch (opcion) {
                case 1:
                    verificarNumero01(input);
                    break;
                case 9:
                    ventaCamisas09(input);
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
            limpiarPantalla();

        } while (!salir);
        System.out.println("Hasta pronto!");
        input.close();
    }

    private static void ventaCamisas09(Scanner input) {
        /*
         * Un vendedor al por mayor de camisas ofrece diferentes precios de acuerdo a la
         * cantidad de unidades que le compren. La siguiente tabla muestra la
         * información:
         * 
         * Unidades Precio por unidad
         * [1 - 50] $50.000
         * (50 - 100] $45.000
         * (100 - 150] $40.000
         * (150 - 200] $35.000
         * > 200 $25.000
         * Escriba un programa que dado un número de camisas retorne el precio por
         * unidad.
         */

        //limpiarPantalla();
        //Leer del teclado el numero de camisas hasta que ingrese un numero "positivo 
        // mayor a 0"
        
        // si tiene condicion en el while y otra en el if, podemos decirle no evalue la condición al principio, 
        // sino al final
        /*var camisas = 0;
        while (camisas <= 0) {
            System.out.print("Por favor ingrese la cantidad de camisas: ");
            camisas = input.nextInt();
            input.nextLine();

            if(camisas <= 0){
                System.out.println("El numero de camisas debe ser mayor a cero.");
            } else{
                break;
  
            }
            
        }
        // Calcula el precio de la camisa
        var precio = 0;*/
        
        limpiarPantalla();
        //Leer del teclado el numero de camisas hasta que ingrese un numero "positivo 
        // mayor a 0"
        // en ese caso utilizamos el do-while para que evalue la condicion a la final
        var camisas = 0;
        do {
            System.out.print("Por favor ingrese la cantidad de camisas: ");
            camisas = input.nextInt();
            input.nextLine();
            // podemos simplificar 
            if (camisas > 0) {//para que no se repita es que esta condicion se cumple
                break;  // si la condicion de rompimiento la tengo aca
            }
            System.out.println("El numero de camisas debe ser mayor a cero.");
            System.out.println();
            // aqui podemos eliminar la linea de abajo, la dejo para repasar
            // sino rompo el ciclo mando el error ("El numero de camisas debe ser mayor a cero.)
            // y esto(el if) ya no lo necesito
            /*if(camisas <= 0){
                System.out.println("El numero de camisas debe ser mayor a cero.");
            } else{
                break;
            }*/
            
        } while (true); //entonces simplemente aqui no necesito una condicion (camisas <= 0), puedo 
        // decirle que siempre se repita con un true
        // la unica forma que no se repita es que esta condicion se cumple (camisas > 0) y simplemente 
        // rompemos (break;) el rompe el codigo

        // Calcula el precio de la camisa
        var precio = 0;
        if (camisas <= 50){   // true and true= true   borramos el camisas >= 1 y sigue cumpliendo
                                              //true and false = false  la función
            precio = 50_000;
            //System.out.println("El precio por unidad es 50.000");
        } else if(camisas <= 100){
            precio = 45_000;
        } else if(camisas <= 150){
            precio = 40_000;
        } else if(camisas <= 200){
            precio = 35_000;
        } else {  //aqui lo dejamos como un else  "else if (camisas > 200)"", no necesito la condicional aqui
            precio = 25_000;
        }
        System.out.printf("El precio por unidad es %,d%n", precio);

        // asi lo podemos simplificar mas, sin utilizar el if
        // para formatear es ctrl + k y luegos ctrl + f
        // se recomienda utilizar el que mas sepas leer, entiendas
        /* 
        precio = camisas <= 50 ? 50000
                : camisas <= 100 ? 45000
                        : camisas <= 150 ? 40000
                                : camisas <= 200 ? 35000
                                        : 25000;

        System.out.printf("El precio por unidad es %,d%n", precio);
        */
        /* 
        System.out.print("Por favor ingrese la cantidad de camisas: ");
        var camisas = input.nextInt();
        input.nextLine();
        if (camisas <= 0) {
            System.out.println("El numero de camisas debe ser positivo.");
           // System.out.print("Por favor ingrese la cantidad de camisas: ");
           // camisas = input.nextInt();
           // input.nextLine();
           ventaCamisas09(input);
        }
        if(camisas > 0) {
             int precio;
            if (camisas >= 1 && camisas <= 50){
            precio = 50_000;
            } else if(camisas > 50 && camisas <= 100){
            precio = 45_000;
            } else if(camisas > 100 && camisas <= 150){
            precio = 40_000;
            } else if(camisas > 150 && camisas <= 200){
            precio = 35_000;
            } else { 
            precio = 25_000;
            }
            System.out.printf("El precio por unidad es %,d%n", precio);

        }
        */

       //  int camisas;
       /* do {
            System.out.println("por favor ingresa la cantidad de camisas: ");
            camisas = input.nextInt();
            input.nextLine();

            if(camisas > 0){
                break;
            }
            System.out.println("El numero de camisas debe ser positivo.");
        } while(true);// esta es igual que la de arriba, la diferencia es que if(camisas > 0) aca colocamos el ciclo
        // y aqui en while (true) que no validara la condicion
        */
        
        /* 
        int precio;
        if (camisas >= 1 && camisas <= 50){
            precio = 50_000;
            System.out.println("El precio por unidad es 50.000");
        } else if(camisas > 50 && camisas <= 100){
            precio = 45_000;
        } else if(camisas > 100 && camisas <= 150){
            precio = 40_000;
        } else if(camisas > 150 && camisas <= 200){
            precio = 35_000;
        } else if (camisas > 200){ 
            precio = 25_000;
        }
        System.out.printf("El precio por unidad es %,d%n", precio); */
    } 
       
    private static void limpiarPantalla() {
        // for (int i = 0; i < 50; i++){ // aqui lo que hace es colocar 50 saltos de
        // linea
        System.out.println();
        // } //por el momento no lo vamos a utilizar
    }

    private static void verificarNumero01(Scanner input) {
        /*
         * Escriba un programa que permita ingresar un numero real e identifique si el
         * numero es negativo, positivo o cero.
         */
        limpiarPantalla();
        System.out.print("Por favor, ingrese el numero real a evaluar: ");
        var real = input.nextDouble();
        input.nextLine();

        // Es recomendable: 1.muchas condiciones, muchos casos anidados
        // if(real == 0) {
        // System.out.println("El numero es cero.");
        // } else if (real < 0){
        // System.out.println("El numero es negativo.");
        // } else {
        // System.out.println("El numero es positivo");
        // }
        // condicion ? valor true : valor false
        // utilizamos un operador ternario para este if(simplificarlo)
        System.out.println(
                real == 0 ? "El numero es cero." : real < 0 ? "El numero es negativo." : "El numero es positivo.");

    }
}
