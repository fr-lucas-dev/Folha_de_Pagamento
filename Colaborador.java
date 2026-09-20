public class Colaborador {
    private int matricula = 0;
    private String nome = "";
    private double salarioBase = 2000;

    public Colaborador(int matricula, String nome) {
        this.matricula = matricula;
        this.nome = nome;
    }
    public double CalcularSalarioFinal() {
        return this.salarioBase;
    }
    public void exibirDados() {
        System.out.println("---------Dados do Colaborador----------");
        System.out.println("matricula: " + this.matricula);
        System.out.println("nome: " + this.nome);
        System.out.println("salario base: " + this.salarioBase);
        System.out.println("salario base: " + CalcularSalarioFinal());
        System.out.println("---------------------------------------");
    }
    
    

}     
