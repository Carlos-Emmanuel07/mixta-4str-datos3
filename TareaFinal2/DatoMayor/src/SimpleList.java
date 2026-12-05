public class SimpleList {

    // Primer nodo de la lista
    public Nodo head;

    // Inicia la lista vacia
    public SimpleList() {
        head = null;
    }

    // Inserta un nodo nuevo al inicio
    public void insertAtStart(int dato) {
        Nodo newNodo = new Nodo(dato);
        newNodo.next = head;
        this.head = newNodo;
    }

    // Inserta un nodo nuevo hasta el final
    public void insertAtLast(int dato) {
        Nodo newNodo = new Nodo(dato);

        // Si esta vacia, el nuevo nodo es el primero
        if (head == null) {
            head = newNodo;
        } else {
            // Recorremos hasta el ultimo nodo
            Nodo aux = head;
            while (aux.next != null) {
                aux = aux.next;
            }
            // Conectamos el ultimo con el nuevo
            aux.next = newNodo;
        }
    }

    // Muestra todos los elementos de la lista
    public void showList() {
        Nodo aux = this.head;

        while (aux != null) {
            System.out.println(aux.dato + "");
            aux = aux.next;
        }

        System.out.println("===========================");
    }

    // Cuenta cuantos nodos tiene la lista
    public int contar() {
        int total = 0;
        Nodo aux = this.head;

        while (aux != null) {
            total++;
            aux = aux.next;
        }

        return total;
    }

    // Busca un dato en la lista y regresa true o false
    public boolean buscar(int dato) {
        Nodo aux = this.head;

        while (aux != null) {
            if (aux.dato == dato) {
                return true;
            }
            aux = aux.next;
        }

        return false;
    }

    // Recorre la lista comparando y regresa el dato mas grande
    public int mayor() {
        // Si la lista esta vacia, regresamos 0
        if (head == null) {
            return 0;
        }

        // Empezamos tomando el dato del primer nodo como el mayor por ahora
        int max = this.head.dato;
        // Empezamos a revisar desde el siguiente nodo
        Nodo aux = this.head.next;

        // Recorremos el resto de la lista
        while (aux != null) {
            // Si el nodo actual tiene un dato mayor que max, actualizamos max
            if (aux.dato > max) {
                max = aux.dato;
            }
            aux = aux.next;
        }

        // Regresamos el numero mas grande encontrado
        return max;
    }
}