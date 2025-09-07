public class Main {
    public static void main(String[] args) {
        Carro c1 = new Carro();
        c1.marca = "Honda";
        c1.modelo = "Civic";
        c1.ano = 2020;

        Carro c2 = new Carro();
        c2.marca = "Mitsubishi";
        c2.modelo = "Lancer Evolution";
        c2.ano = 2012;

        c2.ano = 2015;

        c1.mostrarInfo();
        c1.ligar();

        c2.mostrarInfo();
        c2.ligar();
    }
}
