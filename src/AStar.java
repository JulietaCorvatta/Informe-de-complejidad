import java.util.*;

public class AStar implements Buscador {

    @Override
    public Resultado buscar(Mapa mapa, Nodo inicio, Nodo fin) {
        Map<Nodo, Integer> g = new HashMap<>();
        Map<Nodo, Nodo> padre = new HashMap<>();

        PriorityQueue<Nodo> abiertos = new PriorityQueue<>(
                Comparator.comparingInt(n ->
                        g.getOrDefault(n, Integer.MAX_VALUE) + heuristica(n, fin)
                )
        );

        g.put(inicio, 0);
        abiertos.add(inicio);

        int nodosVisitados = 0;

        while (!abiertos.isEmpty()) {
            Nodo actual = abiertos.poll();
            nodosVisitados++;

            if (actual.equals(fin)) break;

            for (Nodo vecino : vecinos(mapa, actual)) {
                if (vecino.bloqueado) continue;

                int nuevoG = g.get(actual) + 1;

                if (!g.containsKey(vecino) || nuevoG < g.get(vecino)) {
                    g.put(vecino, nuevoG);
                    padre.put(vecino, actual);
                    abiertos.add(vecino);
                }
            }
        }

        int longitud = reconstruirCamino(padre, inicio, fin);
        return new Resultado(nodosVisitados, longitud);
    }

    private int heuristica(Nodo a, Nodo b) {
        int h = Integer.MAX_VALUE;

        if (a != null && b != null) {
            h = Math.abs(a.x - b.x) + Math.abs(a.y - b.y);
        }

        return h;
    }

    private List<Nodo> vecinos(Mapa mapa, Nodo n) {
        List<Nodo> v = new ArrayList<>();
        int[][] dirs = {{1,0},{-1,0},{0,1},{0,-1}};
        for (int[] d : dirs) {
            Nodo x = mapa.get(n.x + d[0], n.y + d[1]);
            if (x != null) v.add(x);
        }
        return v;
    }

    private int reconstruirCamino(Map<Nodo,Nodo> padre, Nodo inicio, Nodo fin) {
        int l = 0;
        Nodo actual = fin;

        while (actual != null && !actual.equals(inicio) && padre.containsKey(actual)) {
            actual = padre.get(actual);
            l++;
        }

        return l;
    }
}
