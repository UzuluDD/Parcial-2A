public class Library {
    private String name;
    private LinkedList books;

    public Library(String name) {
        this.name = name;
        this.books = new LinkedList();
    }

    public void addBook(Book newBook) {
        if (findBookByIsbn(newBook.getIsbn()) == null) {
            this.books.agregar(newBook);
            System.out.println("Libro agregado: " + newBook.getTitle());
        } else {
            System.out.println("Error: Ya existe un libro con el ISBN " + newBook.getIsbn());
        }
    }

    public void removeBook(String isbn) {
        if (books.esVacia()) return;

        Node actual = books.getCabeza();
        Node anterior = null;
        boolean encontrado = false;

        while (actual != null) {
            Book libroActual = (Book) actual.getDato();

            if (libroActual.getIsbn().equals(isbn)) {
                if (anterior == null) {
                    books.eliminarPrimero();
                } 
                else {
                    anterior.setSiguiente(actual.getSiguiente());
                }
                System.out.println("Libro con ISBN " + isbn + " eliminado.");
                encontrado = true;
                break;
            }

            anterior = actual;
            actual = actual.getSiguiente();
        }

        if (!encontrado) {
            System.out.println("No se encontró ningún libro con ISBN: " + isbn);
        }
    }

    public Book findBookByIsbn(String isbn) {
        Node actual = books.getCabeza();
        while (actual != null) {
            Book book = (Book) actual.getDato();
            if (book.getIsbn().equals(isbn)) {
                return book;
            }
            actual = actual.getSiguiente();
        }
        return null;
    }

    public LinkedList findBooksByTitle(String title) {
        LinkedList resultados = new LinkedList();
        Node actual = books.getCabeza();
        
        while (actual != null) {
            Book book = (Book) actual.getDato();
            if (book.getTitle().toLowerCase().contains(title.toLowerCase())) {
                resultados.agregar(book);
            }
            actual = actual.getSiguiente();
        }
        return resultados;
    }

    public LinkedList findBooksByAuthor(String author) {
        LinkedList resultados = new LinkedList();
        Node actual = books.getCabeza();
        
        while (actual != null) {
            Book book = (Book) actual.getDato();
            if (book.getAuthor().toLowerCase().contains(author.toLowerCase())) {
                resultados.agregar(book);
            }
            actual = actual.getSiguiente();
        }
        return resultados;
    }

    public LinkedList getAvailableBooks() {
        LinkedList disponibles = new LinkedList();
        Node actual = books.getCabeza();
        while (actual != null) {
            Book book = (Book) actual.getDato();
            if (book.isAvailable()) {
                disponibles.agregar(book);
            }
            actual = actual.getSiguiente();
        }
        return disponibles;
    }

    public LinkedList getLoanedBooks() {
        LinkedList prestados = new LinkedList();
        Node actual = books.getCabeza();
        while (actual != null) {
            Book book = (Book) actual.getDato();
            if (!book.isAvailable()) {
                prestados.agregar(book);
            }
            actual = actual.getSiguiente();
        }
        return prestados;
    }

    public void getStatistics() {
        int total = 0;
        int disponibles = 0;
        int prestados = 0;

        Node actual = books.getCabeza();
        while (actual != null) {
            Book book = (Book) actual.getDato();
            total++;
            if (book.isAvailable()) {
                disponibles++;
            } else {
                prestados++;
            }
            actual = actual.getSiguiente();
        }

        System.out.println("\n--- Estadísticas de " + this.name + " ---");
        System.out.println("Total de libros: " + total);
        System.out.println("Disponibles: " + disponibles);
        System.out.println("Prestados: " + prestados);
    }
    
    public void printList(LinkedList lista) {
        Node actual = lista.getCabeza();
        if (actual == null) {
            System.out.println(" (Lista vacía)");
        }
        while (actual != null) {
            System.out.println(" - " + actual.getDato().toString());
            actual = actual.getSiguiente();
        }
    }
}