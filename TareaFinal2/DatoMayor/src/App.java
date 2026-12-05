public class App {
    public static void main(String[] args) throws Exception {

        // Creamos la lista
        SimpleList list = new SimpleList();

        // Metemos al final 25, 60, 15 y 40
        list.insertAtLast(25);
        list.insertAtLast(60);
        list.insertAtLast(15);
        list.insertAtLast(40);

        // Mostramos la lista
        list.showList();

        // Imprimimos el numero mayor de la lista
        System.out.println("El mayor es: " + list.mayor());
    }
}

