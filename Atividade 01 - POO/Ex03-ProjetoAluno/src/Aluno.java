public class Aluno {
    String nome;
    int matricula;
    double notaAv1;
    double notaAv2;

    void mostrarDados() {
        System.out.println("Aluno: " + nome);
        System.out.println("Matrícula: " + matricula);
        System.out.println("AV1: " + notaAv1);
        System.out.println("AV2: " + notaAv2);
        System.out.printf("Média: %.2f%n", calcularMedia());
    }

    double calcularMedia() {
        return (notaAv1 + notaAv2) / 2.0;
    }

    String verificarAprovacao() {
        double media = calcularMedia();
        if (media >= 7.0) return "Aprovado";
        if (media >= 4.0) return "Prova final";
        return "Reprovado";
    }
}
