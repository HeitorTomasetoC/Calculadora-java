import javax.swing.*;
import java.awt.*;


public class Janela extends JFrame {

    public Janela() {
        super("Calculadora"); 
        setSize(300, 400);
        setDefaultCloseOperation(JFrame.EXIT_ON_CLOSE);
        setLocationRelativeTo(null);
        setIconImage(new ImageIcon("IconeRetro.png").getImage());

        Visor visor = new Visor();
        Controlador controlador = new Controlador(visor);
        PainelBotoes painel = new PainelBotoes(controlador);

        add(visor, BorderLayout.NORTH);
        add(painel, BorderLayout.CENTER);
    }
}
