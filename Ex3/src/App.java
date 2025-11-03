public class App {
    public static void main(String[] args) {
        Eletronico eletronico = new Eletronico("Samsung", "220", "00391248010843", "S22", 1250.00);
        Livro livro = new Livro("George Orwell", "978-0451524935", "0012345678905", "1984", 19.84);
        Roupa roupa = new Roupa("Algodão", "M", "0098765432101", "Camiseta Básica", 39.90);

        eletronico.exibirDetalhes();
        livro.exibirDetalhes();
        roupa.exibirDetalhes();
    }
}
