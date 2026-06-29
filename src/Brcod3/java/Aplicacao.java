import View.TabuleiroConsole;
import modelo.Tabuleiro;

public class Aplicacao {
    static void main() {

        Tabuleiro tabuleiro = new Tabuleiro(6,6,3);
        new TabuleiroConsole(tabuleiro);

    }
}
