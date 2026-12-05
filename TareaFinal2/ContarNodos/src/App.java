public class App {
    public static void main(String[] args) throws Exception {

        // Creamos nuestra lista vacia
        SimpleList list = new SimpleList();

        // Insertamos los numeros al final en orden
        list.insertAtLast(7);
        list.insertAtLast(14);
        list.insertAtLast(21);
        list.insertAtLast(28);
        list.insertAtLast(35);

        // Mostramos los elementos de la lista
        list.showList();

        // Pedimos el total con contar() y lo imprimimos
        System.out.println("Total de nodos: " + list.contar());
    }
}