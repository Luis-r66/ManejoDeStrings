import java.util.Scanner;

public class ManejoStrings {
    public static void main(String[] args){
        //Crear dos cadenas
        String cadena1 = ("Cadena ejemplo");
        String cadena2 = ("CADENA DE PRUEBA");

        //imprimir las cadenas
        System.out.println("Cadena 1: " + cadena1);
        System.out.println("Cadena 2: " + cadena2);

        //Imprimir caracter en posición 6
        System.out.println("Caracter en la posición 6: " + cadena1.charAt(6));

        //Obtener longitud de las cadenas
        System.out.println("Longitud de la cadena 1: " + cadena1.length());
        System.out.println("Longitud de la cadena 2: " + cadena2.length());

        //Primer ocurrencia de cadena 'e' en cadena1
        System.out.println("Primera ocurrencia de 'e' en cadena1: " + cadena1.indexOf('e'));

        //Ultima ocurrencia de cadena 'e' en cadena2
        System.out.println("Última ocurrencia de 'e' en cadena2: " + cadena2.indexOf('E'));

        //Convertir a mayúsculas y minúsculas
        System.out.println("Cadena1 en mayúsculas: " + cadena1.toUpperCase());
        System.out.println("Cadena2 en minúsculas: " + cadena2.toLowerCase());

        //Comparaciones
        System.out.println("¿Cadena es igual a cadena2? " + cadena1.equals(cadena2));
        System.out.println("¿Cadena1 es igual a cadena2, ignorando MAY/MIN? " + cadena1.equalsIgnoreCase(cadena2));

        //Concatenar
        System.out.println("Concatenación " + cadena1.concat(" " + cadena2));

        //Contiene subcadena
        System.out.println("¿Cadena1 contiente 'esta'? " + cadena1.contains("esta"));

        //Subcadena de cadena1(0-6)
        System.out.println("Subcadena de cadena1 (0-6): " + cadena1.substring(0, 6));

        //Reemplazo de caracteres
        System.out.println("Cadena1 reemplazando 'a' por 'i': " + cadena1.replace('a', 'i'));

        //Comparación de objetos con el mismo contenido
        String s1 = "El lenguaje java";
        String s2 = new String("El lenguaje java");

        System.out.println("Comparación con == : " + (s1 == s2)); //falso
        System.out.println("Comparación con equals: " + s1.equals(s2)); //verdadero

        //Ingreso de palabra por consola e invertir
        Scanner sc = new Scanner(System.in);
        System.out.println("Ingrese una palabra: ");
        String palabra = sc.nextLine();
        String invertida = new StringBuilder(palabra).reverse().toString();
        System.out.println("Palabra ingresada: " + palabra);
        System.out.println("Palabra invertida: " + invertida);

        //Ingreso de frase, eliminar espacios e invertir
        System.out.println("Ingrese una frase: ");
        String frase = sc.nextLine();
        String sinEspacios = frase.replace(" ", "");
        String fraseInvertida = new StringBuilder(sinEspacios).reverse().toString();
        System.out.println("Frase sin espacios: " + sinEspacios);
        System.out.println("Frase invertida: " + fraseInvertida);

        //Contar vocales en una frase
        System.out.println("Ingrese una frase para contar vocales: ");
        String fraseVocales = sc.nextLine().toLowerCase();
        int contador = 0;
        for (int i = 0; i < fraseVocales.length(); i++){
            char c = fraseVocales.charAt(i);
            if ("aeiou".indexOf(c) != -1){
                contador++;
            }
        }
        System.out.println("Número de vocales: " + contador);

        sc.close();
    }
}
