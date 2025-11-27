public class Book {
    private String title;
    private String isbn;
    private String author;
    private int publicationYear;
    private boolean available;
    private int timesLoaned;
    
    private Pila historialPrestamos;

    public Book(String title, String isbn, String author, int publicationYear) {
        this.title = title;
        this.isbn = isbn;
        this.author = author;
        this.publicationYear = publicationYear;
        this.available = true; 
        this.timesLoaned = 0;
        
        this.historialPrestamos = new Pila();
    }

    public void lend(String solicitante) {
        if (this.available) {
            this.available = false; 
            this.timesLoaned++;
            
            Prestamo nuevoPrestamo = new Prestamo(solicitante);
            this.historialPrestamos.insertar(nuevoPrestamo);
            
            System.out.println("Libro '" + title + "' prestado a: " + solicitante);
        } else {
            System.out.println("Error: El libro '" + title + "' ya está prestado.");
        }
    }

    public void undoLastLoan() {
        if (historialPrestamos.esVacia()) {
            System.out.println("No hay préstamos para deshacer en este libro.");
            return;
        }

        Prestamo ultimo = (Prestamo) historialPrestamos.quitar();
        
        this.available = true;
        this.timesLoaned--; 

        System.out.println("DESHACER: Se canceló el préstamo de " + ultimo.getSolicitante());
    }

    public void showLastLoan() {
        if (historialPrestamos.esVacia()) {
            System.out.println("Este libro no tiene historial de préstamos.");
        } else {
            System.out.println("Último movimiento: " + historialPrestamos.verTope().toString());
        }
    }

    public void returnBook() {
        if (!this.available) {
            this.available = true;
            System.out.println("El libro '" + title + "' ha sido devuelto.");
        } else {
            System.out.println("El libro ya estaba disponible.");
        }
    }

    public String getTitle() { return title; }
    public void setTitle(String title) { this.title = title; }

    public String getIsbn() { return isbn; }
    public void setIsbn(String isbn) { this.isbn = isbn; }

    public String getAuthor() { return author; }
    public void setAuthor(String author) { this.author = author; }

    public int getPublicationYear() { return publicationYear; }
    public void setPublicationYear(int publicationYear) { this.publicationYear = publicationYear; }

    public boolean isAvailable() { return available; }
    
    public int getTimesLoaned() { return timesLoaned; }
    
    @Override
    public String toString() {
        String estado = available ? "Disponible" : "Prestado";
        return "Libro: " + title + " (" + isbn + ") [" + estado + "]";
    }
}