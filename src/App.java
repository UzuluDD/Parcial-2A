public class App {
    public static void main(String[] args) {
        System.out.println("=== PARCIAL 2A ===\n");

        Library lib = new Library("Trucoteca Biblioteca");

        Book b1 = new Book("Pantera", "ISBN-001", "Rex Brown", 2014);
        Book b2 = new Book("No soy un asesino serial", "ISBN-002", "Dan Wells", 2008);
        Book b3 = new Book("Rust in Peace", "ISBN-003", "Dave Mustaine", 1605);

        lib.addBook(b1);
        lib.addBook(b2);
        lib.addBook(b3);

        System.out.println("\n---------- Estadísticas Iniciales ----------");
        lib.getStatistics();

        System.out.println("\n--- Operaciones de Préstamo con Historial ---");

        b1.lend("Fraquito Osa");
        
        b1.returnBook(); 
        System.out.println("\n> Prestamos el libro a la persona equivocada...");
        b1.lend("Walter (Equivocado)");
        b1.showLastLoan(); 

        System.out.println("\n> Deshaciendo último préstamo...");
        b1.undoLastLoan();
         
        System.out.println("Estado del libro: " + (b1.isAvailable() ? "Disponible" : "Prestado"));

        System.out.println("\n> Prestando a la persona correcta...");
        b1.lend("Fabricio Quierogas");
        b1.showLastLoan();

        System.out.println("\n---------- Estadísticas Finales ----------");
        lib.getStatistics(); 
    }
}