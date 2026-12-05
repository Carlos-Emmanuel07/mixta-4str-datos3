public class Nodo {

    public int dato; // Valor que guarda este nodo
    public Nodo next; // Apuntador al siguiente nodo de la fila (empieza vacio)

    // Fabrica de nodos Mi Alegria
    public Nodo(int dato) {
        this.dato = dato;
        this.next = null;
    }
}