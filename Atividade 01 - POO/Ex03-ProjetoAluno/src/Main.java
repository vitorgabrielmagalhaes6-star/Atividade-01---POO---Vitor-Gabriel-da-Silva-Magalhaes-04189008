
public class Main {
    public static void main(String[] args) {
     
        Aluno a1 = new Aluno();
        a1.nome = "Vitor";
        a1.matricula = 123;
        a1.notaAv1 = 6.0;
        a1.notaAv2 = 8.0;

        Aluno a2 = new Aluno();
        a2.nome = "Bruno";
        a2.matricula = 456;
        a2.notaAv1 = 3.0;
        a2.notaAv2 = 5.0;

        a2.notaAv2 = 7.0;

        a1.mostrarDados();
        System.out.println("Situação: " + a1.verificarAprovacao());

        a2.mostrarDados();
        System.out.println("Situação: " + a2.verificarAprovacao());
    }
}
