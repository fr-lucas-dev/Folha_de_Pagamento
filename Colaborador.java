public class Colaborador{
    private int matricula;
    private String nome;
    private double salarioBase;

    // construtor 
    public Colaborador() {
    }

    // construtor
    public Colaborador(int matricula, String nome){
        this.matricula = matricula;
        this.nome = nome;
        this.salarioBase = 2000;
    }

    //metodo para calcular o salario
    public double CalcularSalarioFinal(){
        return this.salarioBase;
    }

    // getters e setters
    public String getNome(){
        return nome;
    }
    public void setNome(String nome){
        this.nome = nome;
    }
    public int getMatricula(){
        return matricula;
    }
    public void setMatrucula(int matricula){
        this.matricula = matricula;
    }
    
    // exibe os dados
    public void exibirDados(){
        System.out.println("---------Dados do Colaborador----------");
        System.out.println("matricula: " + this.matricula);
        System.out.println("nome: " + this.nome);
        System.out.println("salario base: " + this.salarioBase);
        System.out.println("salario base: " + CalcularSalarioFinal());
        System.out.println("---------------------------------------");
    }
}     
