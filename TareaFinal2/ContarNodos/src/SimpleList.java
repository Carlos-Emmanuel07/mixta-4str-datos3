public class SimpleList {

    // Primer nodo de la lista (si es null, la lista esta vacia)
    public Nodo head;

    // Al crear la lista, empieza sin nodos
    public SimpleList() {
        head = null;
    }

    // Mete un nodo nuevo al principio de la lista
    public void insertAtStart(int dato) {
        Nodo newNodo = new Nodo(dato);
        // El nuevo nodo apunta al que antes era el primero
        newNodo.next = head;
        // Ahora el nuevo nodo pasa a ser el primero
        this.head = newNodo;
    }

    // Mete un nodo nuevo hasta el final de la lista
    public void insertAtLast(int dato) {
        Nodo newNodo = new Nodo(dato);

        // Si no hay nadie en la lista, este es el primero
        if (head == null) {
            head = newNodo;
        } else {
            // Usamos aux para caminar desde el inicio sin perder head
            Nodo aux = head;
            // Avanzamos mientras haya un nodo siguiente
            while (aux.next != null) {
                aux = aux.next;
            }
            // Cuando aux es el ultimo, lo conectamos al nuevo nodo
            aux.next = newNodo;
        }
    }

    // Imprime todos los datos de la lista uno por uno
    public void showList() {
        Nodo aux = this.head;

        // Mientras aux no se salga de la lista (no sea null)
        while (aux != null) {
            System.out.println(aux.dato + "");
            // Pasamos al siguiente nodo
            aux = aux.next;
        }

        System.out.println("===========================");
    }

    // Recorre la lista y regresa cuantos nodos hay en total
    public int contar() {
        int total = 0; // Aqui vamos sumando los nodos
        Nodo aux = this.head; // Empezamos desde el primer nodo

        // Mientras exista un nodo actual
        while (aux != null) {
            total++; // Sumamos 1 por este nodo
            aux = aux.next; // Avanzamos al que sigue
        }

        // Regresamos la cuenta final
        return total;
    }

}
