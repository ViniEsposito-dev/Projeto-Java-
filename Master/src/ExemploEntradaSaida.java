import java.util.Scanner;

public class ExemploEntradaSaida {

    public static void main(String[] args)  {
            //Ler as notas do aluno e calcular a media FIAP
        Scanner leitor = new Scanner(System.in);

        //Declarar as variáveis necessárias

        System.out.println("Digite o nome do aluno");
        String nome = leitor.next() + leitor.nextLine();  //Le mais palavras

        System.out.println("Digite a nota da cp1");
        double cp1 = leitor.nextDouble(); //Le um valor do tipo double do teclado

        System.out.println("Digite a nota de cp2");
        double cp2 = leitor.nextDouble();

        System.out.println("Digite a nota da gs");
        double gs = leitor.nextDouble();

        System.out.println("Digite a nota do Challenge1");
        double challenge1 = leitor.nextDouble();

        System.out.println("Digite a nota do Challenge2");
        double challenge2 = leitor.nextDouble();

         //Calcular a média
        double mediaCp = (cp1 + cp2) / 2;
        double mediaChallenge = (challenge1 + challenge2) / 2;
        double mediaSemestre = mediaChallenge * 0.2 + mediaCp * 0.2 + gs * 0.6;

        System.out.println("Média Semestre : " + mediaSemestre);
        System.out.println( "Nome do Aluno: " +nome);

    }
}
