import java.util.Scanner;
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
    public void setMatricula(int matricula){
        this.matricula = matricula;
    }

    //cadastro global de nome e matricula
    public void exibirTerminal(Scanner Scan) {
    System.out.println("----cadastro do colaborador padrão----");
    int matriculaInput = 0;
    boolean entradaValida = false;

    while (!entradaValida) {
        try {
            System.out.print("cadastre o numero da matricula: ");
            matriculaInput = Scan.nextInt();

            if (matriculaInput >= 0) {
                entradaValida = true;
            } else {
                System.out.println("Entrada inválida! A matrícula não pode ser um número negativo.");
            }
        } 
        catch (Exception e) {
            System.out.println("Entrada inválida! Digite apenas números inteiros.");
            Scan.nextLine();
        }
    }
    this.setMatricula(matriculaInput);
    Scan.nextLine();
    System.out.print("cadastre o nome: ");
    this.setNome(Scan.nextLine());
    System.out.println("---------------------------------------");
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
