import java.util.Scanner;
public class ColaboradorPadrao extends Colaborador {
    public ColaboradorPadrao(){

    }
    public void ColaboradorP(Scanner Scan) {
       Colaborador colabp = new Colaborador();
            colabp.exibirTerminal(Scan);
            colabp.exibirDados(); 
    }
}

