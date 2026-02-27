import java.util.Scanner;
import java.util.Random;

public class ProyectoModularizacion {

    public static void main(String[] args) {
        menuPrincipal();
    }
// Metodo para mostrar el menu principal

    public static void mostrarMenu() {
        System.out.println("===== Bienvenido a mi Proyecto Modularizacion =====");
        System.out.println("1. Calculadora");
        System.out.println("2. Validacion de contraseña");
        System.out.println("3. Numeros primos");
        System.out.println("4. Suma de numeros pares");
        System.out.println("5. Conversion de temperatura");
        System.out.println("6. Contador de vocales");
        System.out.println("7. Calculo de factorial");
        System.out.println("8. Juego de adivinanza");
        System.out.println("9. Paso por referencia");
        System.out.println("10. Tabla de multiplicar");
        System.out.println("11. Salir");
    }

    // Metodo para que el menu principal se repita
    public static void menuPrincipal() {
        Scanner sc = new Scanner(System.in);
        int opcion;

        do {
            mostrarMenu();
            System.out.print("Elige una opcion: ");
            opcion = sc.nextInt();

            switch(opcion) {
                case 1:
                    calculadora();
                   break;
                case 2:
                    validarContraseña();
                    break;
                case 3:
                    numeroprimo();
                    break;
                case 4:
                    sumaPares();
                    break;
                case 5:
                    conversionTemperatura();
                    break;
                case 6:
                    contadorVocales();
                    break;
                case 7:
                    calcularFactorial();
                    break;
                case 8:
                   juegoAdivinanza();
                    break;
                case 9:
                    intercambioNumeros();
                    break;
                case 10:
                    tablaMultiplicar();
                    break;
                case 11:
                    System.out.println("Saliendo del programa.. Hasta luego");
                    break;
                default:
                    System.out.println("Opcion invalida");
            }

            System.out.println(); // línea en blanco para separar iteraciones

        } while(opcion != 11);
    }
    // metodo para calculadora
    public static void calculadora() {
        Scanner sc = new Scanner(System.in);

        System.out.println("=Calculadora Basica=");

        System.out.println("Ingresa el primer numero");
        double num1 = sc.nextDouble();

        System.out.println("Ingrese el segundo numero");
        double num2 = sc.nextDouble();

        System.out.println("Elige la operacion que quieres realizar");
        System.out.println("1.suma");
        System.out.println("2.resta");
        System.out.println("3,multiplicacion");
        System.out.println("4.division");

        int opcionOperacion = sc.nextInt();

        switch(opcionOperacion){
            case 1:
                System.out.println("La suma es:" + ( num1 + num2));
                break;
            case 2:
                System.out.println("La resta es:" + ( num1 - num2));
                break;
            case 3:
                System.out.println("La multiplicacion es:" + ( num1 * num2));
                break;
                case 4:
                System.out.println("La division es:" + ( num1 / num2));
                break;
            default:
                System.out.println("Opcion invalida");



       }
    }
    //metodo para validar contrase;a
    public static void validarContraseña() {
    Scanner sc = new Scanner(System.in);
    String contraseña;

    System.out.println("===Validacion de contraseña");

    do {
        System.out.print("Ingresa tu contraseña:");
        contraseña = sc.nextLine();
    } while(!contraseña.equals("1234"));
    System.out.println("Acceso concedido");
    }
    public static void numeroprimo() {
        Scanner sc = new Scanner(System.in);
        System.out.println("==Numeros primos==");

        System.out.println("Ingresa un numero:");
        int numero = sc.nextInt();

        if(esPrimo(numero)) System.out.println("Es primo");
        else System.out.println("No es primo");

    }
    public static boolean esPrimo(int n) {
        for(int i = 2; i < n; i++ ) {
            if( n % i == 0) return false;
        }
        return n >1;
    }
    public static void sumaPares()  {
        Scanner sc = new Scanner(System.in);
        int numero;
        int suma = 0;

        System.out.println("==Suma de numeros Pares==");

        System.out.println("Ingresa un numero: ");
        numero = sc.nextInt();

        while(numero !=0) {
          if(numero % 2 == 0) suma += numero;
          System.out.println("Ingresa 0 para terminar");
          numero = sc.nextInt();
        }
        System.out.println("La suma de los numeros pares es:" + suma);
    }
    public static void conversionTemperatura(){
        Scanner sc = new Scanner(System.in);
        int opcion;
        double temp;

        System.out.println("==Conversion de temperatura==");
        System.out.println("1.celsius a fahrenheit");
        System.out.println("2.fahrenheit a celsius");
        System.out.println("Elige una opcion");

        try {
            opcion = sc.nextInt();

            System.out.print("Ingresa la temperatura: ");
            temp = sc.nextDouble();

            if(opcion == 1) {
                System.out.println(temp + "°C = " + celsiusAFahrenheit(temp) + "°F");
            } else if(opcion == 2) {
                System.out.println(temp + "°F = " + fahrenheitACelsius(temp) + "°C");
            } else {
                System.out.println("Opcion invalida ");
            }

        } catch(Exception e) {
            System.out.println("Entrada invalida, por favor ingresa numeros.");
            sc.nextLine();
        }
    }

// creamos 2 metodo uno por cada conversion
    public static double celsiusAFahrenheit(double c) {
        return c * 1.8 + 32;
    }

    public static double fahrenheitACelsius(double f) {
        return (f - 32) / 1.8;
    }
    public static void contadorVocales() {
        Scanner sc = new Scanner(System.in);
        System.out.print("Ingresa una frase: ");
        String frase = sc.nextLine();

        int totalVocales = contarVocales(frase);

        System.out.println("La frase tiene " + totalVocales + " vocales.");
    }


    public static int contarVocales(String texto) {
        int contador = 0;
        texto = texto.toLowerCase();
// esta funcion se encarga de contar las vocales
        for(int i = 0; i < texto.length(); i++) {
            char c = texto.charAt(i);
            if(c == 'a' || c == 'e' || c == 'i' || c == 'o' || c == 'u') {
                contador++;
            }
        }

        return contador;
    }
public static void calcularFactorial() {
        Scanner sc = new Scanner(System.in);
    int numero;

    System.out.print("Ingresa un numero entero positivo: ");
    numero = sc.nextInt();

    if(numero < 0) {
        System.out.println("Numero invalido , debe ser positivo.");
    } else {
        System.out.println("El factorial de " + numero + " es: " + factorial(numero));
    }
}
//funcion que calcula el numero factorial
    public static long factorial(int n) {
        long resultado = 1;

        for(int i = 1; i <= n; i++) {
            resultado *= i;
        }

        return resultado;
    }
    public static void juegoAdivinanza() {
        Scanner sc = new Scanner(System.in);
        Random rand = new Random();

        int numeroSecreto = rand.nextInt(100) + 1; // genera entre 1 y 100
        int intento;

        System.out.println("=== Juego de adivinanza ===");

        do {
            System.out.print("Adivina el numero (1-100): ");
            intento = sc.nextInt();

            if(intento < numeroSecreto) {
                System.out.println("El numero es mayor ");
            } else if(intento > numeroSecreto) {
                System.out.println("El numero es menor ");
            }

        } while(intento != numeroSecreto);

        System.out.println("Felicidades Adivinaste el numero ");
    }
    public static void intercambioNumeros() {
        Scanner sc = new Scanner(System.in);
        int[] numeros = new int[2];

        System.out.print("Ingresa el primer numero: ");
        numeros[0] = sc.nextInt();

        System.out.print("Ingresa el segundo numero: ");
        numeros[1] = sc.nextInt();

        System.out.println("Antes del intercambio: " + numeros[0] + " , " + numeros[1]);

        // Llamamos a la función que intercambia
        intercambio(numeros);

        System.out.println("Despues del intercambio: " + numeros[0] + " , " + numeros[1]);
    }


    public static void intercambio(int[] arr) {
        int temp = arr[0];
        arr[0] = arr[1];
        arr[1] = temp;
    }
    public static void tablaMultiplicar() {
        Scanner sc = new Scanner(System.in);

        System.out.print("Ingresa un numero para mostrar su tabla: ");
        int numero = sc.nextInt();

        System.out.println("=== Tabla de multiplicar del " + numero + " ===");

        for(int i = 1; i <= 10; i++) {
            System.out.println(numero + " x " + i + " = " + (numero * i));
        }
    }
    }





