import java.util.Scanner;

public class Main {
    public static void main(String[] args) {
        /** programa 1
         * identificar si es un palindromo o no
         *
         * Luis Enrique Leyva Flores
         * **/
        Scanner scanner = new Scanner(System.in);

        System.out.println("Ingresa el texto para saber si es palindromo o no: ");
        String text = scanner.nextLine();

        text = text.toLowerCase().replace(" ","");
        String textInver = new StringBuilder(text).reverse().toString();

        if(text.equals(textInver)){
            System.out.println("El texto es un palindromo");
        }else{
            System.out.println("El texto no es un palindromo");
        }


    }
}