//TIP To <b>Run</b> code, press <shortcut actionId="Run"/> or
// click the <icon src="AllIcons.Actions.Execute"/> icon in the gutter.
public class Main {
    public static void main(String[] args) {

        Mapa mapa = new Mapa(80, 80, 12345);

        Nodo inicio = mapa.get(0,0);
        Nodo fin = mapa.get(49,49);

        medirAlgoritmo("A*", new AStar(), mapa, inicio, fin);
        medirAlgoritmo("Dijkstra", new Dijkstra(), mapa, inicio, fin);
        medirAlgoritmo("BFS", new Bfs(), mapa, inicio, fin);
    }

    static void medirAlgoritmo(String nombre, Buscador algoritmo,
                               Mapa mapa, Nodo inicio, Nodo fin) {

        long inicioTiempo = System.nanoTime();
        Resultado res = algoritmo.buscar(mapa, inicio, fin);
        long finTiempo = System.nanoTime();

        System.out.println(nombre);
        System.out.println("Tiempo: " + (finTiempo - inicioTiempo));
        System.out.println("Nodos visitados: " + res.nodosVisitados);
        System.out.println("Longitud camino: " + res.longitudCamino);
        System.out.println("--------------------");
    }
}

