public class ColaboradorPadrao extends Colaborador {

    ColaboradorPadrao() {
        super.setValorTipo(1);
    }

    @Override 
    public void exibirDados() {
        super.exibirDados();
        System.out.printf("salario final: R$ %.2f%n", calcularSalarioFinal());
        System.out.println("---------------------------------------"); 
    }
}

