package br.edu.ifrn.qagym.service;

import br.edu.ifrn.qagym.model.Book;
import org.junit.jupiter.api.BeforeEach;
import org.junit.jupiter.api.Test;

import java.util.List;

import static org.assertj.core.api.Assertions.assertThat;

class LibraryServiceTest {

    private LibraryService service;

    @BeforeEach
    void setUp() {
        service = new LibraryService();
    }

    @Test
    void deveAdicionarLivroNaBiblioteca() {
        Book book = new Book("978-0-13-468599-1", "Clean Code", "Robert C. Martin", 2008);
        service.addBook(book);
        assertThat(service.getAllBooks()).contains(book);
    }

    @Test
    void deveBuscarLivroPorIsbn() {
        Book book = new Book("978-0-13-468599-1", "Clean Code", "Robert C. Martin", 2008);
        service.addBook(book);
        Book found = service.findBookByIsbn("978-0-13-468599-1");
        assertThat(found).isEqualTo(book);
    }

    @Test
    void deveRetornarNullParaIsbnInexistente() {
        Book found = service.findBookByIsbn("000-0-00-000000-0");
        assertThat(found).isNull();
    }

    @Test
    void deveBuscarLivrosPorTituloExato() {
        Book book = new Book("978-0-13-468599-1", "Clean Code", "Robert C. Martin", 2008);
        service.addBook(book);
        List<Book> found = service.findBooksByTitle("Clean Code");
        assertThat(found).contains(book);
    }

    @Test
    void deveRetornarListaVaziaParaTituloInexistente() {
        List<Book> found = service.findBooksByTitle("Titulo Inexistente");
        assertThat(found).isEmpty();
    }

    @Test
    void deveListarTodosOsLivros() {
        Book b1 = new Book("ISBN-1", "Livro A", "Autor A", 2000);
        Book b2 = new Book("ISBN-2", "Livro B", "Autor B", 2001);
        service.addBook(b1);
        service.addBook(b2);
        assertThat(service.getAllBooks()).hasSize(2);
    }

    @Test
    void deveRetornarZeroQuandoNaoExistemLivros(){
        assertThat(service.countBooks()).isZero(); //
    }

    @Test
    void deveContarDezLivrosNaBiblioteca() {
        Book b1 = new Book("ISBN-1", "Confissões", "Santo Agostinho", 397);
        Book b2 = new Book("ISBN-2", "Crime e Castigo", "Fiódor Dostoiévski", 1866);
        Book b3 = new Book("ISBN-3", "Dom Casmurro", "Machado de Assis", 1899);
        Book b4 = new Book("ISBN-4", "O Pequeno Príncipe", "Antoine de Saint-Exupéry", 1943);
        Book b5 = new Book("ISBN-5", "1984", "George Orwell", 1949);
        Book b6 = new Book("ISBN-6", "A Metamorfose", "Franz Kafka", 1915);
        Book b7 = new Book("ISBN-7", "O Processo", "Franz Kafka", 1925);
        Book b8 = new Book("ISBN-8", "Memórias Póstumas de Brás Cubas", "Machado de Assis", 1881);
        Book b9 = new Book("ISBN-9", "O Príncipe", "Nicolau Maquiavel", 1532);
        Book b10 = new Book("ISBN-10", "A República", "Platão", -375);

        service.addBook(b1);
        service.addBook(b2);
        service.addBook(b3);
        service.addBook(b4);
        service.addBook(b5);
        service.addBook(b6);
        service.addBook(b7);
        service.addBook(b8);
        service.addBook(b9);
        service.addBook(b10);

        assertThat(service.countBooks()).isEqualTo(10);
    }
}
