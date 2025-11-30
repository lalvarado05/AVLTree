import java.util.Scanner;
import java.util.List;
import java.util.ArrayList;
import java.util.Collections;

public class MenuAVL {



    public static void main(String[] args) {
        AVL arbol = new AVL();
        System.out.println("Programa de prueba - Árbol AVL");
        menu(arbol);
    }

    public static void menu(AVL arbol) {
        Scanner sc = new Scanner(System.in);
        int opcion = -1;
        do {
            System.out.println("\n=== Árbol AVL - Menú ===");
            System.out.println("1. Insertar nodo");
            System.out.println("2. Buscar nodo");
            System.out.println("3. Eliminar nodo");
            System.out.println("4. Mostrar en orden");
            System.out.println("5. Mostrar pre-orden");
            System.out.println("6. Mostrar post-orden");
            System.out.println("7. Mostrar árbol en 2D (visual)");
            System.out.println("0. Salir");
            System.out.print("Seleccione una opción: ");
            if (!sc.hasNextInt()) {
                sc.next();
                System.out.println("Opción inválida.");
                continue;
            }
            opcion = sc.nextInt();
            switch (opcion) {
                case 1:
                    System.out.print("Ingrese la llave a insertar: ");
                    if (sc.hasNextInt()) {
                        int k = sc.nextInt();
                        arbol.insertar(k);
                        System.out.println("Llave " + k + " insertada.");
                    } else {
                        sc.next();
                        System.out.println("Entrada inválida.");
                    }
                    break;
                case 2:
                    System.out.print("Ingrese la llave a buscar: ");
                    if (sc.hasNextInt()) {
                        int k = sc.nextInt();
                        NodoAVL encontrado = arbol.buscar(k);
                        if (encontrado != null) {
                            System.out.println("Nodo encontrado: " + encontrado.getLlave());
                        }
                    } else {
                        sc.next();
                        System.out.println("Entrada inválida.");
                    }
                    break;
                case 3:
                    System.out.print("Ingrese la llave a eliminar: ");
                    if (sc.hasNextInt()) {
                        int k = sc.nextInt();
                        NodoAVL eliminado = arbol.eliminar(k);
                        if (eliminado != null) {
                            System.out.println("Nodo eliminado: " + eliminado.getLlave());
                        } else {
                            System.out.println("No se pudo eliminar. Nodo no encontrado.");
                        }
                    } else {
                        sc.next();
                        System.out.println("Entrada inválida.");
                    }
                    break;
                case 4:
                    System.out.print("Recorrido en-orden: ");
                    arbol.enOrden(arbol.getRaiz());
                    System.out.println();
                    break;
                case 5:
                    System.out.print("Recorrido pre-orden: ");
                    arbol.preOrden(arbol.getRaiz());
                    System.out.println();
                    break;
                case 6:
                    System.out.print("Recorrido post-orden: ");
                    arbol.postOrden(arbol.getRaiz());
                    System.out.println();
                    break;
                case 7:
                    System.out.println("Representación 2D del árbol:");
                    printTree2D(arbol.getRaiz());
                    break;
                case 0:
                    System.out.println("Saliendo...");
                    break;
                default:
                    System.out.println("Opción no válida.");
            }
        } while (opcion != 0);
        sc.close();
    }

    // ---------- Representación 2D del árbol ----------
    // https://www.geeksforgeeks.org/dsa/print-binary-tree-2-dimensions/
    public static int findHeight(NodoAVL root) {
        if (root == null) {
            return -1;
        }
        int leftHeight = findHeight(root.getHijoIzquierdo());
        int rightHeight = findHeight(root.getHijoDerecho());
        return Math.max(leftHeight, rightHeight) + 1;
    }

    private static void inorder(NodoAVL root, int row, int col, int height, List<List<String>> ans) {
        if (root == null) {
            return;
        }

        int offset = (int) Math.pow(2, height - row - 1);

        if (root.getHijoIzquierdo() != null) {
            inorder(root.getHijoIzquierdo(), row + 1, col - offset, height, ans);
        }

        ans.get(row).set(col, String.valueOf(root.getLlave()));

        if (root.getHijoDerecho() != null) {
            inorder(root.getHijoDerecho(), row + 1, col + offset, height, ans);
        }
    }

    public static List<List<String>> treeToMatrix(NodoAVL root) {
        int height = findHeight(root);
        int rows = height + 1;
        int cols = (int) Math.pow(2, height + 1) - 1;

        List<List<String>> ans = new ArrayList<>();
        for (int i = 0; i < rows; i++) {
            List<String> row = new ArrayList<>(Collections.nCopies(cols, ""));
            ans.add(row);
        }

        if (root != null) {
            inorder(root, 0, (cols - 1) / 2, height, ans);
        }
        return ans;
    }

    public static void print2DArray(List<List<String>> arr) {
        for (List<String> row : arr) {
            StringBuilder sb = new StringBuilder();
            for (String cell : row) {
                if (cell == null || cell.isEmpty()) {
                    sb.append(" ");
                } else {
                    sb.append(cell);
                }
            }
            System.out.println(sb.toString());
        }
    }

    public static void printTree2D(NodoAVL root) {
        if (root == null) {
            System.out.println("Árbol vacío.");
            return;
        }
        List<List<String>> mat = treeToMatrix(root);
        print2DArray(mat);
    }
}
