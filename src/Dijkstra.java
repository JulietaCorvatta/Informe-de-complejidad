import java.util.*;

public class Dijkstra implements Buscador {

    @Override
    public Resultado buscar(Mapa mapa, Nodo inicio, Nodo fin) {
        Map<Nodo, Integer> dist = new HashMap<>();
        Map<Nodo, Nodo> padre = new HashMap<>();
        PriorityQueue<Nodo> pq = new PriorityQueue<>(Comparator.comparingInt(dist::get));

        dist.put(inicio, 0);
        pq.add(inicio);

        int nodosVisitados = 0;

        while (!pq.isEmpty()) {
            Nodo actual = pq.poll();
            nodosVisitados++;

            if (actual.equals(fin)) break;

            for (Nodo vecino : vecinos(mapa, actual)) {
                if (vecino.bloqueado) continue;

                int nuevaDist = dist.get(actual) + 1;
                if (!dist.containsKey(vecino) || nuevaDist < dist.get(vecino)) {
                    dist.put(vecino, nuevaDist);
                    padre.put(vecino, actual);
                    pq.add(vecino);
                }
            }
        }

        int longitud = reconstruirCamino(padre, inicio, fin);
        return new Resultado(nodosVisitados, longitud);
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

    private int reconstruirCamino(Map<Nodo, Nodo> padre, Nodo inicio, Nodo fin) {
        int l = 0;
        Nodo actual = fin;

        while (actual != null && !actual.equals(inicio) && padre.containsKey(actual)) {
            actual = padre.get(actual);
            l++;
        }

        return l;
    }

}

