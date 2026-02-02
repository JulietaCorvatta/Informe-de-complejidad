public class Nodo {
    public int x, y;
    public boolean bloqueado;

    public Nodo(int x, int y, boolean bloqueado) {
        this.x = x;
        this.y = y;
        this.bloqueado = bloqueado;
    }
    @Override
    public boolean equals(Object o) {
        boolean iguales = false;

        if (o != null && o.getClass() == Nodo.class) {
            Nodo n = (Nodo) o;
            iguales = (x == n.x && y == n.y);
        }

        return iguales;
    }
    @Override
    public int hashCode() {
        return 31 * x + y;
    }

}
