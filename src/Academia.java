import java.util.Scanner;

public class Academia {
    public static void main(String[] args) {
        Scanner sc = new Scanner(System.in);

        int opcao = 1;
        int matriculas = 0;
        double faturamento = 0.0;

        while (opcao != 0) {

            // FASE 1: ler nome e idade

            System.out.print("Insira seu nome: ");
            String nomeAluno = sc.nextLine();

            System.out.print("Insira sua idade: ");
            int idade = sc.nextInt();
            sc.nextLine();

            // FASE 2: validar a idade (R1: menor de 14 não pode)

            if (idade < 14) {
                System.out.println("Idade mínima: 14 anos");
                continue;
            }

            // FASE 3: ler o plano

            System.out.println("Escolha o plano:");
            System.out.println("1 - Mensal (R$ 120,00/mês)");
            System.out.println("2 - Trimestral (R$ 100,00/mês)");
            System.out.println("3 - Anual (R$ 80,00/mês)");
            System.out.print("Opção: ");

            int plano = sc.nextInt();
            sc.nextLine();

            // FASE 4: definir nomePlano, meses e mensalidadePlano (e validar: R2)

            String nomePlano;
            int meses;
            double mensalidadePlano;

            if (plano == 1) {
                nomePlano = "Mensal";
                meses = 1;
                mensalidadePlano = 120.0;

            } else if (plano == 2) {
                nomePlano = "Trimestral";
                meses = 3;
                mensalidadePlano = 100.0;

            } else if (plano == 3) {
                nomePlano = "Anual";
                meses = 12;
                mensalidadePlano = 80.0;

            } else {
                System.out.println("Plano inválido");
                continue;
            }

            // FASE 5: ler se tem personal trainer

            System.out.println("Personal trainer? ");
            System.out.print("1 - Sim | 2 - Não: ");

            int personalTrainer = sc.nextInt();
            sc.nextLine();

            // FASE 6: calcular desconto, valorPersonal, mensalidadeFinal, taxaMatricula e totalContrato
            // R3: desconto de 20% para menores de 18 ou 60+

            double desconto;

            if (idade < 18 || idade >= 60) {
                desconto = mensalidadePlano * 0.20;
            } else {
                desconto = 0.0;
            }

            // R4: personal trainer, R$ 50 por mês
            double valorPersonal;

            if (personalTrainer == 1) {
                valorPersonal = 50.0;
            } else {
                valorPersonal = 0.0;
            }

            // Mensalidade final: desconto sai do plano, personal entra depois
            double mensalidadeFinal = mensalidadePlano - desconto + valorPersonal;

            // R5: taxa de matrícula, anual é isento
            double taxaMatricula;

            if (plano == 3) {
                taxaMatricula = 0.0;
            } else {
                taxaMatricula = 30.0;
            }

            double totalContrato = mensalidadeFinal * meses + taxaMatricula;

            // FASE 7: mostrar o resumo da matrícula

            System.out.println();
            System.out.println("==== RESUMO DA MATRÍCULA ====");
            System.out.println("Aluno: " + nomeAluno);
            System.out.println("Plano: " + nomePlano + " (" + meses + " meses)");
            System.out.printf("Mensalidade do plano: R$ %.2f%n", mensalidadePlano);
            System.out.printf("Desconto por idade: R$ %.2f%n", desconto);
            System.out.printf("Personal Trainer: R$ %.2f%n", valorPersonal);
            System.out.printf("Mensalidade final: R$ %.2f%n", mensalidadeFinal);
            System.out.printf("Taxa de matrícula: R$ %.2f%n", taxaMatricula);
            System.out.printf("Total do contrato: R$ %.2f%n", totalContrato);
            System.out.println("===============================");

            matriculas++;
            faturamento += totalContrato;

            System.out.print("Nova matrícula? (1 - Sim | 0 - Sair): ");
            opcao = sc.nextInt();
            sc.nextLine();
        }

        System.out.println();
        System.out.println("===== RELATÓRIO DO DIA =====");
        System.out.println("Matrículas realizadas: " + matriculas);
        System.out.printf("Faturamento total: R$ %.2f%n", faturamento);
        System.out.println("============================");

        sc.close();
    }
}