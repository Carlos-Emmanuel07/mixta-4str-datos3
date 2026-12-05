public class SimpleList {

    // Primer nodo de la lista (si es null, esta vacia)
    public Nodo head;

    // Constructor: inicia la lista vacia
    public SimpleList() {
        head = null;
    }

    // Agrega un nodo nuevo al principio de la lista
    public void insertAtStart(int dato) {
        Nodo newNodo = new Nodo(dato);
        // El nuevo nodo apunta al que antes estaba primero
        newNodo.next = head;
        // Ahora el nuevo nodo es el primero
        this.head = newNodo;
    }

    // Agrega un nodo nuevo hasta el final de la lista
    public void insertAtLast(int dato) {
        Nodo newNodo = new Nodo(dato);

        // Si la lista esta vacia, este queda como primero
        if (head == null) {
            head = newNodo;
        } else {
            // Auxiliar para recorrer sin perder el inicio
            Nodo aux = head;
            // Avanza hasta el ultimo nodo
            while (aux.next != null) {
                aux = aux.next;
            }
            // Conecta el ultimo nodo con el nuevo
            aux.next = newNodo;
        }
    }

    // Imprime todos los valores guardados en la lista
    public void showList() {
        Nodo aux = this.head;

        // Mientras no lleguemos al final (null)
        while (aux != null) {
            System.out.println(aux.dato + "");
            aux = aux.next;
        }

        System.out.println("===========================");
    }

    // Cuenta cuantos nodos hay en la lista
    public int contar() {
        int total = 0;
        Nodo aux = this.head;

        while (aux != null) {
            total++;
            aux = aux.next;
        }

        return total;
    }

    // Busca un dato en la lista: regresa true si lo encuentra, false si no
    public boolean buscar(int dato) {
        // Empezamos desde el primer nodo
        Nodo aux = this.head;

        // Recorremos mientras haya nodos por revisar
        while (aux != null) {
            // Comparamos el dato del nodo actual con el que buscamos
            if (aux.dato == dato) {
                // Si coincide, regresamos true de una vez
                return true;
            }
            // Si no coincide, pasamos al siguiente nodo
            aux = aux.next;
        }

        // Si terminamos el ciclo y no lo hallamos, regresamos false
        return false;
    }
}