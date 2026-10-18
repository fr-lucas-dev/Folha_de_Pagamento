import java.util.Scanner;
public class Principal {
    public static void main(String[] args){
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
        Scanner terminal = new Scanner(System.in);
        int teclado = 0;
        boolean entradaValida = false;

        System.out.println("digite o valor do comando: ");

        while (!entradaValida) {
            try{
                System.out.print("entrada: ");
                teclado = terminal.nextInt();
                if(teclado >= 0 && teclado <= 5 ){
                    entradaValida = true;
                }   
                else{ 
                    System.out.println("entrada invalida! tente apenas números entre 0 e 5: ");
                }
            } 
            catch (Exception e) {
                System.out.println("entrada invalida! tente apenas números entre 0 e 5: ");
                terminal.nextLine();
            }   
        }
   
        // pocessamento de escolha do terminal interativo
        switch (teclado) {
            case 1:
                ColaboradorPadrao padrao = new ColaboradorPadrao();
                padrao.exibirTerminal();
                padrao.exibirDados();
                break;
            case 2:
                ColaboradorComissionado comissionado = new ColaboradorComissionado();
                comissionado.exibirTerminal();
                System.out.print("digite a quantidade de vendas: ");
                comissionado.setvalordeVendas(terminal.nextInt());
                System.out.print("digite o percentual de comissão: ");
                comissionado.setpercentualComissao(terminal.nextInt());
                comissionado.calcularSalarioFinal();
                comissionado.exibirDados();
                break;
            case 3:
                ColaboradorProducao producao = new ColaboradorProducao();
                producao.exibirTerminal();
                System.out.print("digite a quantidade de peças vendidas: ");
                producao.setQuantidadePecas(terminal.nextInt());
                System.out.print("digite o valor de cada peça vendida: ");
                producao.setValorPorPeca(terminal.nextDouble());
                producao.exibirDados();
                break;
            case 4:

                break;
            case 5:

                break;
            case 0:
                break;
            }

        System.out.println("programa encerrado");
        terminal.close();
    }
}