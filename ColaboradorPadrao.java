public class ColaboradorPadrao extends Colaborador {

    ColaboradorPadrao() {
        super.setvalorTipo(1);
    }

    @Override 
    public void exibirDados() {
        super.exibirDados();
        System.out.printf("salario base: R$ %.2f%n", getSalarioBase());
        System.out.printf("salario final: R$ %.2f%n", calcularSalarioFinal());
        System.out.println("---------------------------------------"); 
    }

    public void ColaboradorP() {
            super.exibirTerminal();
            this.exibirDados(); 
    }
}

