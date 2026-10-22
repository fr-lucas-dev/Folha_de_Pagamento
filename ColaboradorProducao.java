public class ColaboradorProducao extends Colaborador{
    private int quantidadePecas;
    private double valorPorPeca;

    // método para calcular o produtividade
    public double calcularProdutividade() {
        return getQuantidadePecas() * getValorPorPeca();
    }

    // rescreve o método calculoSaladioFinal
    @Override 
    public double calcularSalarioFinal() {
        return super.getSalarioBase() + calcularProdutividade();
    }

    // Construtor: Já define o tipo '3' (Produção) assim que o objeto é criado
    public ColaboradorProducao() {
        super.setValorTipo(3);
    }

    // chama o método exibirDados e adiciona informações a mais do colaborador
    @Override
    public void exibirDados() {
        super.exibirDados();
        System.out.printf("peças vendidas: %d unidades %n", getQuantidadePecas());
                System.out.printf("Valor da peça: R$%.2f%n", getValorPorPeca());
                System.out.printf("Produtividade: R$%.2f%n", calcularProdutividade());
                System.out.printf("Salario final: R$%.2f%n", calcularSalarioFinal());
                System.out.println("---------------------------------------");
    }

    //getters e setters
    public int getQuantidadePecas() {
        return quantidadePecas;
    }
    public void setQuantidadePecas(int quantidade) {
        this.quantidadePecas = quantidade;
    }
    public double getValorPorPeca() {
        return valorPorPeca;
    }
    public void setValorPorPeca( double valorPorPeca) {
       this.valorPorPeca = valorPorPeca; 
    }
}     

