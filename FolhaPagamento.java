import java.util.ArrayList;
import java.util.List;
import java.util.Comparator;

public class FolhaPagamento {
    private List<Colaborador> listaCadastros = new ArrayList<>();
    private int valorEscolhido;
    private double totalDaSomaSalarialFinal = 0;

    public void arquivarColaboradores(Colaborador colaborador) {
        listaCadastros.add(colaborador);
        listaCadastros.sort(Comparator.comparingInt(Colaborador::getMatricula));

    }

    public void mostrarColaboradoresArquivados() { 
        for (int i = 0; i < listaCadastros.size();i++)
            System.out.printf("[%d] %s - %s%n", i, listaCadastros.get(i).getNome(), listaCadastros.get(i).getTipo());
        System.out.println("---------------------------------------");
    }

    public void detalhesColaborador() {
        Colaborador selecionado = listaCadastros.get(valorEscolhido);
        selecionado.exibirDados();
    }

    public double somaPagamento() {
        for (int i = 0; i < listaCadastros.size(); i++) {
            totalDaSomaSalarialFinal += listaCadastros.get(i).calcularSalarioFinal();
        }
        return totalDaSomaSalarialFinal;
    }
    public double mediaSalarial() {
        return totalDaSomaSalarialFinal / totalLista();
    }

    public int totalLista() {
        return listaCadastros.size();
    }
    public void setValorEscolhido(int valor) {
        valorEscolhido = valor;
    }
}

