import java.util.Scanner;
public class Colaborador{
    Scanner Scan = new Scanner(System.in);
    private int matricula;
    private String nome;
    private double salarioBase = 2000;
    private String tipo;
    private int valorTipo;

    //metodo para calcular o salario
    public double calcularSalarioFinal() {
        return this.salarioBase;
    }

    //cadastro global de nome e matricula com validação
    public void exibirTerminal() {
    System.out.println();
    System.out.println("--------cadastro do colaborador--------");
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
    }

    // exibe os dados provisorio
    public void exibirDados(){
        System.out.println();
        System.out.println("---------Dados do Colaborador----------");
        setValorTipo(valorTipo);
        System.out.println("tipo: " + this.tipo);
        System.out.println("matricula: " + getMatricula());
        System.out.println("nome: " + getNome());
        System.out.printf("salario base: R$ %.2f%n", getSalarioBase());
    }

    // getters e setters
    public double getSalarioBase() {
        return salarioBase;
    }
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
    public int getvalorTipo() {
        return valorTipo;
    }
    public void setValorTipo(int valorTipo) {
        switch (valorTipo) {
            case 1:
                this.tipo = "padrão";
                break;
            case 2:
                this.tipo = "Comissionado";
                break;
            case 3:
                this.tipo = "Produção";
                break;
        }
    }  
}