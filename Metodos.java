import java.util.Scanner;
import java.util.Stack;

public class Metodos {

    public int ValidarEntero(Scanner sc) {
        while (!sc.hasNextInt()) {
            System.out.println("Por favor digite un numero entero");
            sc.nextLine();
        }
        return sc.nextInt();
    }

    public Stack<String> llenarPila(Stack<String> p, Scanner sc) {
        System.out.println("Ingrese la cantidad de elementos: ");
        int n = ValidarEntero(sc);
        for (int i = 0; i < n; i = i + 1) {
            System.out.println("Ingrese el elemento " + (i + 1) + ": ");
            p.push(sc.next());
        }
        return p;
    }

    public void buscarEnPila(Stack<String> p, Scanner sc) {
        boolean encontrado = false;
        while (!encontrado) {
            if (p.isEmpty()) {
                System.out.println("La pila esta vacia, debe llenarla primero.");
                p = llenarPila(p, sc);
            }
            System.out.println("Ingrese el caracter o numero a buscar: ");
            String buscar = sc.next();
            Stack<String> aux = new Stack<>();
            int posicion = -1;
            int pos = 1;
            int n = p.size();
            for (int i = 0; i < n; i = i + 1) {
                String elemento = p.pop();
                aux.push(elemento);
                if (elemento.equalsIgnoreCase(buscar)) {
                    posicion = pos;
                }
                pos = pos + 1;
            }
            for (int i = 0; i < n; i = i + 1) {
                p.push(aux.pop());
            }
            if (posicion != -1) {
                System.out.println("Elemento encontrado en la posicion: " + posicion);
                System.out.println("-----------------------------");
                encontrado = true;
            } else {
                System.out.println("Elemento no encontrado, intente de nuevo.");
            }
        }
    }
}