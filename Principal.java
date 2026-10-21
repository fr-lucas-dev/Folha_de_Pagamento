import java.util.Scanner;
public class Principal {
    public static void main(String[] args){
    Scanner terminal = new Scanner(System.in);
    FolhaPagamento cadastrarColaborador = new FolhaPagamento();
    int teclado = -1;  

        while (teclado != 0) {
            // terminal de exibição
            System.out.println();
            System.out.println("----------lista de pagamentos----------");
            System.out.println("[1] Cadastrar Colaborador Padrão");
            System.out.println("[2] Cadastrar Colaborador Comissionado");
            System.out.println("[3] Cadastrar Colaborador Produção");
            System.out.println("[4] Gerar Folha de Pagamento");
            System.out.println("[5] Exibir Resumo da Folha");
            System.out.println("[0] Sair do Programa");
            System.out.println("---------------------------------------");
            
            //terminal de interação
            System.out.println("digite o valor do comando: ");
            System.out.print("entrada: ");
            teclado = Validador.lerInteiroFinito(terminal, 0, 5);

            // pocessamento de escolha do terminal interativo
            switch (teclado) {
                case 1:
                    ColaboradorPadrao padrao = new ColaboradorPadrao();
                    padrao.exibirTerminal(terminal);
                    cadastrarColaborador.arquivarColaboradores(padrao);
                    break;
                case 2:
                    ColaboradorComissionado comissionado = new ColaboradorComissionado();
                    comissionado.exibirTerminal(terminal);
                    System.out.print("digite a quantidade de vendas: ");
                    comissionado.setvalordeVendas(Validador.lerInteiro(terminal));
                    System.out.print("digite o percentual de comissão: ");
                    comissionado.setpercentualComissao(Validador.lerInteiro(terminal));
                    comissionado.calcularSalarioFinal();
                    cadastrarColaborador.arquivarColaboradores(comissionado);
                    break;
                case 3:
                    ColaboradorProducao producao = new ColaboradorProducao();
                    producao.exibirTerminal(terminal);
                    System.out.print("digite a quantidade de peças vendidas: ");
                    producao.setQuantidadePecas(Validador.lerInteiro(terminal));
                    System.out.print("digite o valor de cada peça vendida: ");
                    producao.setValorPorPeca(Validador.lerDecimal(terminal));
                    cadastrarColaborador.arquivarColaboradores(producao);
                    break;
                case 4:
                    while (true) {
                        System.out.println();
                        System.out.println("--lista dos colaboradores cadastrados--");
                        cadastrarColaborador.mostrarColaboradoresArquivados();
                        System.out.print("digite o índice do colaborador: ");
                        cadastrarColaborador.setValorEscolhido(Validador.lerInteiroFinito(terminal, 0, cadastrarColaborador.totalLista()));
                        cadastrarColaborador.detalhesColaborador();
                        System.out.print("quer olhar outro cadastro? [S/N]: ");
                        boolean resposta = Validador.lerSimOuNao(terminal);
                        if (resposta == false) {
                            break;
                        }
                    }
                    break;
                case 5:
                    System.out.println();
                    System.out.println("------------Resumo da Folha------------");
                    System.out.printf("quantidade total de colaboradores: %d%n", cadastrarColaborador.totalLista());
                    System.out.printf("soma total da folha de pagamento: %.2f%n", cadastrarColaborador.somaPagamento());
                    System.out.printf("média salarial dos colaboradores: %.2f%n", cadastrarColaborador.mediaSalarial());
                    System.out.printf("---------------------------------------");
                    System.out.println();
                    break;
                case 0:
                    System.out.println("---------------------------------------");
                    System.out.println("programa encerrado");
                    System.out.println("---------------------------------------");
                    break;
            }
        }
    terminal.close();
    }
}