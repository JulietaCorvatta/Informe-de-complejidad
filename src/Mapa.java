import java.util.Random;

public class Mapa {
    int ancho, alto;
    Nodo[][] nodos;

    public Mapa(int ancho, int alto, long semilla) {
        this.ancho = ancho;
        this.alto = alto;
        nodos = new Nodo[ancho][alto];

        Random r = new Random(semilla);

        for (int x = 0; x < ancho; x++) {
            for (int y = 0; y < alto; y++) {
                boolean bloqueado = r.nextDouble() < 0.2; // 20% obstáculos
                nodos[x][y] = new Nodo(x, y, bloqueado);
            }
        }

        nodos[0][0].bloqueado = false;
        nodos[ancho-1][alto-1].bloqueado = false;
    }

    public Nodo get(int x, int y) {
        Nodo resultado = null;

        if (!(x < 0 || y < 0 || x >= ancho || y >= alto)) {
            resultado = nodos[x][y];
        }

        return resultado;
    }

}
