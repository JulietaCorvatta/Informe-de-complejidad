import java.util.*;

public class Bfs implements Buscador {

    @Override
    public Resultado buscar(Mapa mapa, Nodo inicio, Nodo fin) {
        Queue<Nodo> cola = new LinkedList<>();
        Map<Nodo, Nodo> padre = new HashMap<>();
        Set<Nodo> visitados = new HashSet<>();

        cola.add(inicio);
        visitados.add(inicio);

        int nodosVisitados = 0;

        while (!cola.isEmpty()) {
            Nodo actual = cola.poll();
            nodosVisitados++;

            if (actual.equals(fin)) break;

            for (Nodo vecino : vecinos(mapa, actual)) {
                if (!visitados.contains(vecino) && !vecino.bloqueado) {
                    visitados.add(vecino);
                    padre.put(vecino, actual);
                    cola.add(vecino);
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

