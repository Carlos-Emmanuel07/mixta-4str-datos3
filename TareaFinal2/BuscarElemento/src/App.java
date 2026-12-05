public class App {
    public static void main(String[] args) throws Exception {

        // Creamos la lista vacia
        SimpleList list = new SimpleList();

        // Metemos al inicio el 30, luego el 20 y luego el 10
        // (al final la lista empieza con 10 -> 20 -> 30)
        list.insertAtStart(30);
        list.insertAtStart(20);
        list.insertAtStart(10);

        // Metemos al final el 40 (queda 10 -> 20 -> 30 -> 40)
        list.insertAtLast(40);

        // Mostramos la lista completa
        list.showList();

        // Buscamos el 30 y mostramos mensaje segun el resultado
        if (list.buscar(30)) {
            System.out.println("el 30 sí está");
        } else {
            System.out.println("el 30 no está");
        }

        // Buscamos el 99 y mostramos mensaje segun el resultado
        if (list.buscar(99)) {
            System.out.println("el 99 sí está");
        } else {
            System.out.println("el 99 no está");
        }
    }
}