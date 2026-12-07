import javax.swing.*;
import java.awt.*;


public class Janela extends JFrame {

    public Janela() {
        super("Calculadora"); 
        setSize(300, 400);
        setDefaultCloseOperation(JFrame.EXIT_ON_CLOSE);
        setLocationRelativeTo(null);

        Visor visor = new Visor();
        PainelBotoes painel = new PainelBotoes(visor);

        add(visor, BorderLayout.NORTH);
        add(painel, BorderLayout.CENTER);
    }
}
