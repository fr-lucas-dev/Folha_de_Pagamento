import java.util.Scanner;
public class Principal {
    public static void main(String[] args){
    Scanner terminal = new Scanner(System.in);
    int teclado = -1;
        
        while (teclado != 0) {
            // terminal de exibição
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
                    padrao.exibirDados();
                    break;
                case 2:
                    ColaboradorComissionado comissionado = new ColaboradorComissionado();
                    comissionado.exibirTerminal(terminal);
                    System.out.print("digite a quantidade de vendas: ");
                    comissionado.setvalordeVendas(Validador.lerInteiro(terminal));
                    System.out.print("digite o percentual de comissão: ");
                    comissionado.setpercentualComissao(Validador.lerInteiro(terminal));
                    comissionado.calcularSalarioFinal();
                    comissionado.exibirDados();
                    break;
                case 3:
                    ColaboradorProducao producao = new ColaboradorProducao();
                    producao.exibirTerminal(terminal);
                    System.out.print("digite a quantidade de peças vendidas: ");
                    producao.setQuantidadePecas(Validador.lerInteiro(terminal));
                    System.out.print("digite o valor de cada peça vendida: ");
                    producao.setValorPorPeca(Validador.lerDecimal(terminal));
                    producao.exibirDados();
                    break;
                case 4:

                    break;
                case 5:

                    break;
                case 0:
                    System.out.println("programa encerrado");
                    break;
            }
        }
    terminal.close();
    }
}