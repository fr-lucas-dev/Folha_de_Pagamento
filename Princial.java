import java.util.Scanner;
public class Princial {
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

        System.out.print("digite o valor do comando: ");
        
        while (!entradaValida) {
            try{
                teclado = terminal.nextInt();
                if(teclado >= 0 && teclado <= 5 ){
                    entradaValida = true;
                }   
                else{ 
                    System.out.print("entrada invalida! tente apenas numeros: ");
                }
            } 
            catch (Exception e) {
                System.out.print("entrada invalida! tente apenas numeros: ");
                terminal.nextLine();
            }   
        }
        System.out.println("entrada valida: " + teclado);
        terminal.close();
    }
}