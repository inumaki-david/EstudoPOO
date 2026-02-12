import Model.Pessoa;
import View.CursoView;

public class App {
    public static void main(String[] args) throws Exception {
        
        //instanciando obj das classes
        // Pessoa pes1 = new Pessoa("fulano", "123.456.789-00", "10/10/1910");
        // pes1.exibirInfo();

        new CursoView().menu();
    }
}
