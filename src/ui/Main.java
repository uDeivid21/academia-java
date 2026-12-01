package ui;

import model.Aluno;
import model.DescontoEstudante;
import model.DescontoPromocional;
import model.Matricula;
import model.PlanoAnual;
import model.PlanoMensal;
import model.PoliticaDesconto;
import service.AcademiaService;
import java.util.Scanner;

public class Main {
    public static void main(String[] args) {
        AcademiaService service = new AcademiaService();
        carregarDadosExemplo(service);
        Scanner sc = new Scanner(System.in);
        int opcao = -1;

        while (opcao != 0) {
            System.out.println("\n--- SISTEMA ACADEMIA ---");
            System.out.println("1. Cadastrar aluno");
            System.out.println("2. Listar alunos");
            System.out.println("3. Inativar aluno");
            System.out.println("4. Cadastrar plano (Mensal/Anual)");
            System.out.println("5. Listar planos (Polimorfismo)");
            System.out.println("6. Nova matricula");
            System.out.println("7. Aplicar desconto em matricula");
            System.out.println("8. Alterar status (Confirmar / Concluir / Cancelar)");
            System.out.println("9. Relatorios gerenciais");
            System.out.println("0. Sair");
            System.out.print("Opcao: ");

            try {
                opcao = Integer.parseInt(sc.nextLine());
                switch (opcao) {
                    case 1 -> {
                        System.out.print("ID: "); String id = sc.nextLine();
                        System.out.print("Nome: "); String nome = sc.nextLine();
                        System.out.print("CPF: "); String cpf = sc.nextLine();
                        service.cadastrarAluno(new Aluno(id, nome, cpf));
                        System.out.println("Aluno cadastrado.");
                    }
                    case 2 -> service.listarAlunos().forEach(a ->
                            System.out.printf("%s - %s (CPF: %s) | Ativo: %b%n", a.getId(), a.getNome(), a.getCpf(), a.isAtivo()));
                    case 3 -> {
                        System.out.print("ID do aluno: ");
                        service.inativarAluno(sc.nextLine());
                        System.out.println("Aluno inativado.");
                    }
                    case 4 -> {
                        System.out.print("Tipo (1-Mensal, 2-Anual): "); int tipo = Integer.parseInt(sc.nextLine());
                        System.out.print("Codigo: "); String cod = sc.nextLine();
                        System.out.print("Nome: "); String nome = sc.nextLine();
                        System.out.print("Valor base: "); double base = Double.parseDouble(sc.nextLine());
                        if (tipo == 1) {
                            System.out.print("Taxa matricula: "); double taxa = Double.parseDouble(sc.nextLine());
                            service.cadastrarPlano(new PlanoMensal(cod, nome, base, taxa));
                        } else {
                            System.out.print("Desconto fidelidade (%): "); double desc = Double.parseDouble(sc.nextLine());
                            System.out.print("Meses fidelidade: "); int meses = Integer.parseInt(sc.nextLine());
                            service.cadastrarPlano(new PlanoAnual(cod, nome, base, desc, meses));
                        }
                        System.out.println("Plano cadastrado.");
                    }
                    case 5 -> service.listarPlanos().forEach(p ->
                            System.out.printf("%s - %s | Base: R$ %.2f | Valor Final: R$ %.2f | Ativo: %b%n",
                                    p.getCodigo(), p.getNome(), p.getValorBase(), p.calcularValorFinal(), p.isAtivo()));
                    case 6 -> {
                        System.out.print("Codigo matricula: "); String codM = sc.nextLine();
                        System.out.print("ID aluno: "); String idA = sc.nextLine();
                        System.out.print("Codigo plano: "); String codP = sc.nextLine();
                        Matricula m = service.abrirMatricula(codM, idA, codP);
                        System.out.printf("Matricula %s criada. Total: R$ %.2f%n", m.getCodigo(), m.getValorTotal());
                    }
                    case 7 -> {
                        System.out.print("Codigo matricula: "); Matricula m = service.buscarMatriculaPorCodigo(sc.nextLine());
                        if (m == null) throw new IllegalArgumentException("Matricula nao encontrada.");
                        System.out.print("Politica (1-Estudante 20% max, 2-Promocional R$30 max): ");
                        int pol = Integer.parseInt(sc.nextLine());
                        System.out.print("Percentual solicitado: "); double pct = Double.parseDouble(sc.nextLine());
                        PoliticaDesconto politica = (pol == 1) ? new DescontoEstudante(20.0) : new DescontoPromocional(30.0);
                        m.aplicarPoliticaDesconto(politica, pct);
                        System.out.printf("Novo total: R$ %.2f%n", m.getValorTotal());
                    }
                    case 8 -> {
                        System.out.print("Codigo matricula: "); Matricula m = service.buscarMatriculaPorCodigo(sc.nextLine());
                        if (m == null) throw new IllegalArgumentException("Matricula nao encontrada.");
                        System.out.print("Acao (1-Confirmar, 2-Concluir, 3-Cancelar): ");
                        int acao = Integer.parseInt(sc.nextLine());
                        if (acao == 1) m.confirmar();
                        else if (acao == 2) m.concluir();
                        else if (acao == 3) m.cancelar();
                        System.out.println("Status atual: " + m.getStatus());
                    }
                    case 9 -> {
                        System.out.println(service.gerarRelatorioPorSituacao());
                        System.out.println(service.gerarRelatorioGeral());
                    }
                }
            } catch (Exception e) {
                System.out.println("Operacao bloqueada: " + e.getMessage());
            }
        }
        sc.close();
    }

    private static void carregarDadosExemplo(AcademiaService service) {
        service.cadastrarAluno(new Aluno("A1", "Lucas Silva", "111.111.111-11"));
        service.cadastrarAluno(new Aluno("A2", "Mariana Costa", "222.222.222-22"));
        service.cadastrarPlano(new PlanoMensal("P1", "Musculacao Mensal", 120.0, 30.0));
        service.cadastrarPlano(new PlanoAnual("P2", "Anual Completo", 1200.0, 15.0, 12));

        Matricula m1 = service.abrirMatricula("M1", "A1", "P1");
        m1.confirmar();
    }
}