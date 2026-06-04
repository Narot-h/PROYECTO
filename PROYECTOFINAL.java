package proyecto.pkgfinal;
import java.util.Scanner;
public class PROYECTOFINAL {
    public static void main(String[] args) {
    Scanner sc = new Scanner(System.in);
    
    String codigo[][] = new String[3][2];
    int c, fc = 0, fn = 1, c2;
    
    for (c = 0; c < codigo.length; c = c + 1) {
        System.out.println("Ingresa Codigo");
        codigo[c][fc] = sc.next();
        System.out.println("Ingresa Nombre");
        codigo[c][fn] = sc.next();
        sc.nextLine();
    }
    
    System.out.println("-------------------------[LISTA]-----------------------");
    System.out.println("             [CODIGO]                [ALUMNO]          ");
    for (c2 = 0; c2 < codigo.length; c2 = c2 + 1) {
        System.out.println("    " + codigo[c2][fc] + "  " + codigo[c2][fn] + "    ");
    }
    }
}
