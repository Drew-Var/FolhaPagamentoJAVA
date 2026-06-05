import java.util.ArrayList;
import java.util.Scanner;

public class FolhaPagamento {
    /*
     * =======================
     * CLASSES DE FUNCIONARIOS
     * =======================
     */
    public static class FuncionarioPadrao { // Crio uma classe molde do meu Funcionario Padrao

        String nome;
        int matricula;
        double salarioFinal;

    }

    public static class FuncionarioComissionado {// Crio uma classe molde do meu Funcionario Comissionado

        String nome;
        int matricula, totalVendas;
        double percentual, salarioFinal;

    }

    public static class FuncionarioProducao {// Crio uma classe molde do meu Funcionario de Producao

        String nome;
        int matricula, totalPecas;
        double valorPecas, salarioFinal;

    }

    /*
     * ======================
     * LISTAS DE FUNCIONARIOS
     * ======================
     */

    // Crio três ArrayList Globais que irá armazenar 3 tipos de funcionários e
    // armazenar em seus índices.
    static ArrayList<FuncionarioPadrao> funcionarioPadrao = new ArrayList<>();
    static ArrayList<FuncionarioComissionado> funcionarioComissionado = new ArrayList<>();
    static ArrayList<FuncionarioProducao> funcionarioProducao = new ArrayList<>();

    // Crio uma constante global que armazenará o salário base dos funcionário:
    final static double SALARIO_BASE = 2000;

    static int somaTotalFuncionarios = 0;

    /*
     * ================
     * MÉTODO PRINCIPAL
     * ================
     */
    public static void main(String[] args) {

        // Crio um objeto leitor para capturar os dados digitados do usuário no teclado;
        Scanner leitor = new Scanner(System.in);

        int respostaSelecao;

        System.out.println("\n          === SISTEMA DE CADASTRAMENTO DE FUNCIONARIOS (SCF) ===");

        System.out.println("---------------------------------------------------------------------------");

        do { //Estrutura de repetição do-while para Menu de Seleção

            System.out.println("\n1: Cadastrar Funcionário Padrão.");
            System.out.println("2: Cadastrar Funcionário Comissionado.");
            System.out.println("3: Cadastrar Funcionário de Producao.");
            System.out.println("4: Gerar Folha de Pagamento.");
            System.out.println("0: Sair.");
            System.out.println("");

            int resposta = leitor.nextInt();
            respostaSelecao = validarSelecao(resposta, leitor);
            leitor.nextLine();

            switch (respostaSelecao) {
                case 1:
                    System.out.println("\n---------------------------------------------------------------------------");
                    System.out.println("            === CADASTRAMENTO DE FUNCIONÁRIO PADRÃO ===");

                    System.out.println("Digite -1 a qualquer momento para encerrar o cadastramento de funcionários.");

                    cadastrarFuncionarioPadrao(leitor);
                    break;

                case 2:
                    System.out.println("\n---------------------------------------------------------------------------");
                    System.out.println("            === CADASTRAMENTO DE FUNCIONÁRIO COMISSIONADO ===");

                    System.out.println("Digite -1 a qualquer momento para encerrar o cadastramento de funcionários.");

                    cadastrarFuncionarioComissionado(leitor);
                    break;

                case 3:
                    System.out.println("\n---------------------------------------------------------------------------");
                    System.out.println("            === CADASTRAMENTO DE FUNCIONÁRIO DE PRODUÇÃO ===");

                    System.out.println("Digite -1 a qualquer momento para encerrar o cadastramento de funcionários.");

                    cadastrarFuncionarioProducao(leitor);
                    break;

                case 4:
                    gerarFolhaPagamento(leitor);
                    break;

            }

        } while (respostaSelecao != 0);

    }

    /*
     * ====================
     * MÉTODOS DE VALIDAÇÃO
     * ====================
     */

    public static int validarSelecao(int valor, Scanner leitor) {

        while (valor < 0 || valor > 4) {
            System.out.println("Valor inválido. Digite novamente");
            valor = leitor.nextInt();
        }
        return valor;
    }

    public static int validarMaiorZero(int valor, Scanner leitor) {
        while (valor <= 0) {
            System.out.println("Digite um número maior que zero.");
            valor = leitor.nextInt();
            leitor.nextLine();
        }
        return valor;
    }

    public static int validarNegativoInt(int valor, Scanner leitor) {

        while (valor < 0) {
            System.out.println("Digite um número positivo.");
            valor = leitor.nextInt();
            leitor.nextLine();
        }
        return valor;
    }

    public static double validarNegativoDouble(double valor, Scanner leitor) {

        while (valor < 0) {
            System.out.println("Digite um número positivo.");
            valor = leitor.nextDouble();
            leitor.nextLine();
        }
        return valor;
    }

    public static int verificarMatricula(int matricula, Scanner leitor) {

        matricula = validarMaiorZero(matricula, leitor); // Valida se o valor é maior que zero.

        boolean cadastrado = false;

        while (!cadastrado) {

            boolean encontrado = false;

            for (int i = 0; i < funcionarioPadrao.size(); i++) {

                if (matricula == funcionarioPadrao.get(i).matricula) {
                    encontrado = true;
                    break;
                }
            }

            if (!encontrado) {
                for (int i = 0; i < funcionarioComissionado.size(); i++) {

                    if (matricula == funcionarioComissionado.get(i).matricula) {
                        encontrado = true;
                        break;
                    }
                }
            }

            if (!encontrado) {
                for (int i = 0; i < funcionarioProducao.size(); i++) {

                    if (matricula == funcionarioProducao.get(i).matricula) {
                        encontrado = true;
                        break;
                    }
                }
            }

            if (encontrado) {
                System.out.println("Matrícula já cadastrada. Digite outra: ");
                matricula = leitor.nextInt();
                matricula = validarMaiorZero(matricula, leitor);

            } else {
                cadastrado = true;

            }

        }

        return matricula;
    }

    /*
     * ========================
     * MÉTODOS DE CADASTRAMENTO
     * ========================
     */

    public static void cadastrarFuncionarioPadrao(Scanner leitor) {
        int valor = 1;

        while (valor != -1) {
            System.out.println("---------------------------------------------------------------------------");

            funcionarioPadrao.add(new FuncionarioPadrao());

            // Crio uma variável para apontar para o objeto funcionário atual que está sendo
            // cadastrado.
            FuncionarioPadrao funcionarioAtual = funcionarioPadrao.get(funcionarioPadrao.size() - 1);

            System.out.println("\nDigite o nome completo do funcionário padrão: ");
            funcionarioAtual.nome = leitor.nextLine().toUpperCase().trim(); // Padronização de caracteres

            if (funcionarioAtual.nome.equals("-1")) {
                funcionarioPadrao.remove(funcionarioAtual);
                break;
            }

            System.out.println("\nDigite a matrícula de " + funcionarioAtual.nome + ":");
            int matricula = leitor.nextInt();

            if (matricula == -1) {
                funcionarioPadrao.remove(funcionarioAtual);
                break;
            }

            funcionarioAtual.matricula = verificarMatricula(matricula, leitor);

            funcionarioAtual.salarioFinal = SALARIO_BASE;

            imprimirCadastroPadrao(funcionarioAtual);

            System.out.println(
                    "\nDigite '-1' para encerrar o processo de cadastramento de um Funcionario Padrao ou 'qualquer número' para continuar com o cadastramento:");
            valor = leitor.nextInt();
            leitor.nextLine();

            somaTotalFuncionarios++;
        }

        System.out.println("\n---------------------------------------------------------------------------");

    }

    public static void cadastrarFuncionarioComissionado(Scanner leitor) {

        int valor = 1;

        while (valor != -1) {
            System.out.println("---------------------------------------------------------------------------");

            funcionarioComissionado.add(new FuncionarioComissionado());
            FuncionarioComissionado funcionarioAtual = funcionarioComissionado.get(funcionarioComissionado.size() - 1);

            System.out.println("\nDigite o nome completo do funcionário comissionado: ");
            funcionarioAtual.nome = leitor.nextLine().toUpperCase().trim(); // Padronização de caracteres

            if (funcionarioAtual.nome.equals("-1")) {
                funcionarioComissionado.remove(funcionarioAtual);
                break;
            }

            System.out.println("\nDigite a matrícula de " + funcionarioAtual.nome + ":");
            int matricula = leitor.nextInt();

            if (matricula == -1) {
                funcionarioComissionado.remove(funcionarioAtual);
                break;
            }

            funcionarioAtual.matricula = verificarMatricula(matricula, leitor);

            System.out.println("\nDigite o total de vendas no mês: ");
            int vendas = leitor.nextInt();

            if (vendas == -1) {
                funcionarioComissionado.remove(funcionarioAtual);
                break;
            }

            funcionarioAtual.totalVendas = validarNegativoInt(vendas, leitor);

            System.out.println("\nDigite o percentual de vendas do mês: ");
            double percentual = leitor.nextDouble();

            if (percentual == -1) {
                funcionarioComissionado.remove(funcionarioAtual);
                break;
            }

            funcionarioAtual.percentual = validarNegativoDouble(percentual, leitor);

            funcionarioAtual.salarioFinal = calcularSalarioComissionado(funcionarioAtual.totalVendas,
                    funcionarioAtual.percentual);

            imprimirCadastroComissionado(funcionarioAtual);

            System.out.println(
                    "\nDigite '-1' para encerrar o processo de cadastramento de um Funcionario Comissionado ou 'qualquer número' para continuar com o cadastramento:");
            valor = leitor.nextInt();
            leitor.nextLine();

            somaTotalFuncionarios++;
        }

        System.out.println("\n---------------------------------------------------------------------------");

    }

    public static void cadastrarFuncionarioProducao(Scanner leitor) {
        int valor = 1;

        while (valor != -1) {
            System.out.println("---------------------------------------------------------------------------");

            funcionarioProducao.add(new FuncionarioProducao());
            FuncionarioProducao funcionarioAtual = funcionarioProducao.get(funcionarioProducao.size() - 1);

            System.out.println("\nDigite o nome completo do funcionário de produção: ");
            funcionarioAtual.nome = leitor.nextLine().toUpperCase().trim(); // Padronização de caracteres

            if (funcionarioAtual.nome.equals("-1")) {
                funcionarioProducao.remove(funcionarioAtual);
                break;
            }

            System.out.println("\nDigite a matrícula de " + funcionarioAtual.nome + ":");
            int matricula = leitor.nextInt();

            if (matricula == -1) {
                funcionarioProducao.remove(funcionarioAtual);
                break;
            }

            funcionarioAtual.matricula = verificarMatricula(matricula, leitor);

            System.out.println("\nDigite o total de peças produzidas no mês: ");
            int pecas = leitor.nextInt();

            if (pecas == -1) {
                funcionarioProducao.remove(funcionarioAtual);
                break;
            }

            funcionarioAtual.totalPecas = validarNegativoInt(pecas, leitor);

            System.out.println("\nDigite o valor de cada peça: ");
            double valorPeca = leitor.nextDouble();

            if (valorPeca == -1) {
                funcionarioProducao.remove(funcionarioAtual);
                break;
            }

            funcionarioAtual.valorPecas = validarNegativoDouble(valorPeca, leitor);

            funcionarioAtual.salarioFinal = calcularSalarioProducao(
                    funcionarioAtual.totalPecas, funcionarioAtual.valorPecas);

            imprimirCadastroProducao(funcionarioAtual);

            System.out.println(
                    "\nDigite '-1' para encerrar o processo de cadastramento de um Funcionario de Produção ou 'qualquer número' para continuar com o cadastramento:");
            valor = leitor.nextInt();
            leitor.nextLine();

            somaTotalFuncionarios++;
        }

        System.out.println("\n---------------------------------------------------------------------------");

    }

    /*
     * ===================
     * MÉTODOS DE CÁLCULOS
     * ===================
     */

    public static double calcularSalarioComissionado(int totalVendas, double percentual) {

        double bonus = (totalVendas * percentual) / 100;

        double salarioFinal = bonus + SALARIO_BASE;

        return salarioFinal;
    }

    public static double calcularSalarioProducao(int totalPecas, double valorPecas) {
        double bonus = totalPecas * valorPecas;
        double salarioFinal = bonus + SALARIO_BASE;

        return salarioFinal;
    }

    /*
     * ====================
     * MÉTODOS DE IMPRESSÃO
     * ====================
     */

    public static void imprimirCadastroPadrao(FuncionarioPadrao funcionarioAtual) {
        System.out.println("---------------------------------------------------------------------------");
        System.out.println("\n=== Funcionario Cadastrado: ===");
        System.out.println("    Nome: " + funcionarioAtual.nome);
        System.out.println("    Matrícula: " + funcionarioAtual.matricula);
        System.out.printf("    Salário Fixo: R$%.2f%n", SALARIO_BASE);
        System.out.println("    Extras: 0.0");
        System.out.printf("    Salário Final: R$%.2f%n", funcionarioAtual.salarioFinal);
    }

    public static void imprimirCadastroComissionado(FuncionarioComissionado funcionarioAtual) {
        System.out.println("---------------------------------------------------------------------------");
        System.out.println("\n=== Funcionario Cadastrado: ===");
        System.out.println("    Nome: " + funcionarioAtual.nome);
        System.out.println("    Matrícula: " + funcionarioAtual.matricula);
        System.out.printf("    Salário Fixo: R$%.2f%n", SALARIO_BASE);
        System.out.printf("    Bônus: R$%.2f%n", (funcionarioAtual.totalVendas * funcionarioAtual.percentual) / 100);
        System.out.printf("    Salário Final: R$%.2f%n", funcionarioAtual.salarioFinal);
    }

    public static void imprimirCadastroProducao(FuncionarioProducao funcionarioAtual) {
        System.out.println("---------------------------------------------------------------------------");
        System.out.println("\n=== Funcionario Cadastrado: ===");
        System.out.println("    Nome: " + funcionarioAtual.nome);
        System.out.println("    Matrícula: " + funcionarioAtual.matricula);
        System.out.printf("    Salário Fixo: R$%.2f%n", SALARIO_BASE);
        System.out.printf("    Bônus: R$%.2f%n", (funcionarioAtual.totalPecas * funcionarioAtual.valorPecas));
        System.out.printf("    Salário Final: R$%.2f%n", funcionarioAtual.salarioFinal);
    }

    public static void gerarFolhaPagamento(Scanner leitor) {

        System.out.println("\n\n------------------------------------------------------------------");
        System.out.println("        === FOLHA DE PAGAMENTO DOS FUNCIONARIOS ===");
        System.out.println("        Número total de funcionários cadastrados: " + somaTotalFuncionarios);
        System.out.println("------------------------------------------------------------------");

        System.out.println("\n               === Funcionários Padrão ===");

        if (funcionarioPadrao.isEmpty()) {
            System.out.println("\n------------------------------------------------------------------");
            System.out.println("Nenhum funcionário cadastrado");
            System.out.println("------------------------------------------------------------------");

        } else
            for (FuncionarioPadrao funcionario : funcionarioPadrao) {
                System.out.println("\n    Nome: " + funcionario.nome);
                System.out.println("    Matrícula: " + funcionario.matricula);
                System.out.println("    Salário Fixo: " + SALARIO_BASE);
                System.out.println("    Extra: 0.0");
                System.out.printf("    Salário Final: R$%.2f%n%n", funcionario.salarioFinal);
            }

        System.out.println("------------------------------------------------------------------");

        System.out.println("\n            === Funcionários Comissionados ===");

        if (funcionarioComissionado.isEmpty()) {
            System.out.println("\n------------------------------------------------------------------");
            System.out.println("Nenhum funcionário cadastrado");
            System.out.println("------------------------------------------------------------------");

        } else

            for (FuncionarioComissionado funcionario : funcionarioComissionado) {
                System.out.println("\n    Nome: " + funcionario.nome);
                System.out.println("    Matrícula: " + funcionario.matricula);
                System.out.println("    Salário Fixo: " + SALARIO_BASE);
                System.out.printf("    Extra: %.2f%n", (funcionario.totalVendas*funcionario.percentual)/100);
                System.out.printf("    Salário Final: R$%.2f%n%n", funcionario.salarioFinal);
            }

        System.out.println("------------------------------------------------------------------");

        System.out.println("\n             === Funcionários de Produção ===");

        if (funcionarioProducao.isEmpty()) {
            System.out.println("\n------------------------------------------------------------------");
            System.out.println("Nenhum funcionário cadastrado");
            System.out.println("------------------------------------------------------------------");

        } else
            for (FuncionarioProducao funcionario : funcionarioProducao) {
                System.out.println("\n    Nome: " + funcionario.nome);
                System.out.println("    Matrícula: " + funcionario.matricula);
                System.out.println("    Salário Fixo: " + SALARIO_BASE);
                System.out.printf("    Extra: %.2f%n", funcionario.totalPecas*funcionario.valorPecas);
                System.out.printf("    Salário Final: R$%.2f%n%n", funcionario.salarioFinal);
            }

            System.out.println("\nAperte ENTER para ir ao menu...");
            leitor.nextLine();

    }

}