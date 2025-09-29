import java.util.*;

public class Punto_1 {

    // Nodo con letra y número
    static class Nodo {
        String letra;
        int num;
        Nodo izq, der;
        Nodo(String letra, int num) { this.letra = letra; this.num = num; }
        Nodo(String letra, int num, Nodo izq, Nodo der) {
            this.letra = letra; this.num = num; this.izq = izq; this.der = der;
        }
    }

    // Recorridos por letra
    static void preL(Nodo n, List<String> out){ if(n==null) return; out.add(n.letra); preL(n.izq,out); preL(n.der,out); }
    static void postL(Nodo n, List<String> out){ if(n==null) return; postL(n.izq,out); postL(n.der,out); out.add(n.letra); }
    static void inL(Nodo n, List<String> out){ if(n==null) return; inL(n.izq,out); out.add(n.letra); inL(n.der,out); }

    // Recorridos por número
    static void preN(Nodo n, List<Integer> out){ if(n==null) return; out.add(n.num); preN(n.izq,out); preN(n.der,out); }
    static void postN(Nodo n, List<Integer> out){ if(n==null) return; postN(n.izq,out); postN(n.der,out); out.add(n.num); }
    static void inN(Nodo n, List<Integer> out){ if(n==null) return; inN(n.izq,out); out.add(n.num); inN(n.der,out); }

    static String join(List<?> lst){
        StringBuilder sb = new StringBuilder();
        for (int i = 0; i < lst.size(); i++) {
            if (i>0) sb.append(" ");
            sb.append(lst.get(i));
        }
        return sb.toString();
    }

    public static void main(String[] args) {
        // Construcción del árbol de la figura
        //     A1
        //    /  \
        //  C5    D7
        //  /    /  \
        // B3  F9    D1
        // /   / \
        //F8  T3 A2
        //  \
        //  J1
        Nodo J1 = new Nodo("J", 1);
        Nodo F8 = new Nodo("F", 8, null, J1);
        Nodo B3 = new Nodo("B", 3, F8, null);
        Nodo C5 = new Nodo("C", 5, B3, null);

        Nodo T3 = new Nodo("T", 3);
        Nodo A2 = new Nodo("A", 2);
        Nodo F9 = new Nodo("F", 9, T3, A2);
        Nodo D1 = new Nodo("D", 1);
        Nodo D7 = new Nodo("D", 7, F9, D1);

        Nodo A1 = new Nodo("A", 1, C5, D7); // raíz

        List<String> preL = new ArrayList<>(), postL = new ArrayList<>(), inL = new ArrayList<>();
        List<Integer> preN = new ArrayList<>(), postN = new ArrayList<>(), inN = new ArrayList<>();

        preL(A1, preL);  postL(A1, postL);  inL(A1, inL);
        preN(A1, preN);  postN(A1, postN);  inN(A1, inN);

        System.out.println("== Punto 1: Árbol de la figura ==");
        System.out.println("Preorden  (letras): " + join(preL));
        System.out.println("Postorden (letras): " + join(postL));
        System.out.println("Inorden   (letras): " + join(inL));
        System.out.println("Preorden  (números): " + join(preN));
        System.out.println("Postorden (números): " + join(postN));
        System.out.println("Inorden   (números): " + join(inN));
    }
}
