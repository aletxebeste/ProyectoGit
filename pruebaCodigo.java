import java.util.Scanner;

public class pruebaCodigo{
    public static void main(String[] args) {
        Scanner sc = new Scanner(System.in);
        System.out.println("------------¡Bienvenido a tu calculadora personal!------------");
        System.out.println("Introduce dos números: ");
        int num1 = sc.nextInt();
        int num2 = sc.nextInt();
        System.out.println("--------------------------------------------------------------");
        System.out.println("Que operacion deseas que realice?: ");
        System.out.println("1.Sumar");
        System.out.println("2.Restar");
        System.out.println("3.Multiplicar");
        System.out.println("4.Dividir");
        System.out.println("5.Raiz cuadrada");
        System.out.println("6.Potencia al cuadrado");
        System.out.println("--------------------------------------------------------------");

        int opcion = sc.nextInt();
        while(opcion>=1&&opcion<=6){
            if(opcion==1){
            System.out.println("La suma de los dos números facilitados es de: "+(num1+num2));
            }
            else if(opcion==2){
                System.out.println("La resta de los dos números facilitados es de: "+(num1-num2));
            }
            else if(opcion==3){
                System.out.println("La multiplicación de los dos números facilitados es de: "+(num1*num2));
            }
            else if(opcion==4){
                System.out.println("La división de los dos números facilitados es de: "+(num1/num2));
            }
            else if(opcion==5){
                double num1Decimal= num1;
                double num2Decimal=num2;
                double raiz1=Math.sqrt(num1Decimal);
                double raiz2=Math.sqrt(num2Decimal);
                System.out.println("La raiz cuadrada del primer número facilitado es de: "+raiz1);
                System.out.println("La raiz cuadrada del primer número facilitado es de: "+raiz2);

            }
            else if(opcion==6){
                double potencia1=Math.pow(num1, 2);
                double potencia2=Math.pow(num2, 2);
                System.out.println("La potencia al cuadrado del primer número facilitado es de: "+potencia1);
                System.out.println("La potencia al cuadrado del segundo número facilitado es de: "+potencia2);

            }
            else{
                System.out.println("Intrioduce una opcion valida");
            }
            break;
        }
        sc.close();
    }
}