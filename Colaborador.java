import java.util.Scanner;
public class Colaborador{
    private int matricula;
    private String nome;
    private double salarioBase = 2000;
    private String tipo;
    private int valorTipo;

    //metodo para calcular o salario
    public double calcularSalarioFinal() {
        return this.salarioBase;
    }

    //cadastro global de nome e matricula
    public void exibirTerminal(Scanner terminal) {
        System.out.println();
        System.out.println("--------Cadastro do Colaborador--------");
        System.out.print("Cadastre o numero da matricula: ");
        this.setMatricula(Validador.lerInteiro(terminal));
        System.out.print("Cadastre o nome: ");
        this.setNome(Validador.lerTexto(terminal));
    }

    // exibe os dados provisorio
    public void exibirDados(){
        System.out.println();
        System.out.println("---------Dados do Colaborador----------");
        setValorTipo(valorTipo);
        System.out.println("Tipo: " + this.tipo);
        System.out.println("Matricula: " + getMatricula());
        System.out.println("Nome: " + getNome());
        System.out.printf("Salario base: R$ %.2f%n", getSalarioBase());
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
                this.tipo = "Padrão";
                break;
            case 2:
                this.tipo = "Comissionado";
                break;
            case 3:
                this.tipo = "Produção";
                break;
        }
    }
    public String getTipo() {
        return tipo;
    }
}