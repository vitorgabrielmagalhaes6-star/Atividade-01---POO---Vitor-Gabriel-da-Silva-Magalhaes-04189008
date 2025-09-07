public class Main {
    public static void main(String[] args) throws Exception {
       
        Livro obj1 = new Livro();
        Livro obj2 = new Livro();

        obj1.titulo = "Harry Potter e a Pedra Filosofal";
        obj1.numeroPaginas = 304;
        obj1.anoPublicacao = 1997;
        obj1.preco = 25.90;

        System.out.println("Título: " + obj1.titulo);
        System.out.println("Número de págs.: " + obj1.numeroPaginas);
        System.out.println("Ano: " + obj1.anoPublicacao);
        System.out.println("Preço: " + obj1.preco);

        obj1.cadastrar();
        double frete = obj1.calcFrete("66097-055");
        System.out.printf("Frete: R$ %.2f%n", frete);
        obj1.vender();
        System.out.println(obj1.trocar());

    }
}
