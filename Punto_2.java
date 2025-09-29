import java.util.*;

public class Punto_2 {

    static class BST {
        static class Nodo {
            int key; Nodo izq, der;
            Nodo(int k){ key = k; }
        }
        Nodo raiz;

        void insertar(int k){ raiz = insertarRec(raiz, k); }
        private Nodo insertarRec(Nodo n, int k){
            if(n==null) return new Nodo(k);
            if(k < n.key) n.izq = insertarRec(n.izq, k);
            else          n.der = insertarRec(n.der, k);
            return n;
        }

        void pre(Nodo n, List<Integer> out){ if(n==null) return; out.add(n.key); pre(n.izq,out); pre(n.der,out); }
        void post(Nodo n, List<Integer> out){ if(n==null) return; post(n.izq,out); post(n.der,out); out.add(n.key); }
        void in(Nodo n, List<Integer> out){ if(n==null) return; in(n.izq,out); out.add(n.key); in(n.der,out); }

        static String join(List<?> lst){
            StringBuilder sb = new StringBuilder();
            for (int i = 0; i < lst.size(); i++) {
                if (i>0) sb.append(" ");
                sb.append(lst.get(i));
            }
            return sb.toString();
        }
    }

    public static void main(String[] args) {
        int[] datos = {150, 44, 180, 20, 11, 15, 147, 8};
        BST abb = new BST();
        for (int x : datos) abb.insertar(x);

        List<Integer> pre = new ArrayList<>(), post = new ArrayList<>(), in = new ArrayList<>();
        abb.pre(abb.raiz, pre); abb.post(abb.raiz, post); abb.in(abb.raiz, in);

        System.out.println("== Punto 2: Árbol Binario de Búsqueda ==");
        System.out.println("Datos: " + Arrays.toString(datos));
        System.out.println("Preorden:  " + BST.join(pre));
        System.out.println("Postorden: " + BST.join(post));
        System.out.println("Inorden:   " + BST.join(in)); // debería quedar en orden ascendente
    }
}
