import java.util.Scanner;
public class ColaboradorComissionado extends Colaborador{
    Scanner Scan = new Scanner(System.in);
    private double valordeVendas;
    private int percentualComissao;

    ColaboradorComissionado() {
        super.setValorTipo(2);
    }

    public double calcularComissao() {
        return (valordeVendas * percentualComissao) / 100;
    }

    @Override 
    public double calcularSalarioFinal() {
        return calcularComissao() + super.getSalarioBase();
    }

    @Override 
    public void exibirDados() {
        super.exibirDados();
        System.out.printf("valor da comissão: R$ %.2f%n", calcularComissao());
        System.out.printf("salario final: R$ %.2f%n", calcularSalarioFinal());
        System.out.println("---------------------------------------");
    }

    //getters e setters
    public double getvalordeVendas() {
        return valordeVendas;
    }
    public void setvalordeVendas(int valordeVendas) {
        this.valordeVendas = valordeVendas;
    }
    public int getpercentualComissao() {
            return percentualComissao;
        }
    public void setpercentualComissao(int percentualComissao) {
        this.percentualComissao = percentualComissao;
    }
    
}