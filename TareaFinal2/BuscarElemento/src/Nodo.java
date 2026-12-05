public class Nodo {

    public int dato; // Dato entero que guarda este nodo
    
    public Nodo next; // Apuntador al siguiente nodo (null significa que no hay nadie despues)

    // Constructor para crear un nodo nuevo o mi fabrica.
    public Nodo(int dato) {
        this.dato = dato;
        this.next = null;
    }
}