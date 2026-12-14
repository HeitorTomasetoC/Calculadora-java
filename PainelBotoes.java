import javax.swing.*;
import java.awt.*;

public class PainelBotoes extends JPanel {

    public PainelBotoes(Controlador controlador) {
        setLayout(new GridLayout(5, 4, 6, 6));
        setBackground(Color.black);

            String[] textos = {
            "C", "/", "*", "←",
            "7", "8", "9", "-",
            "4", "5", "6", "+",
            "1", "2", "3", "=",
            "0", "."
        };

        for (String texto : textos) {
            JButton botao = new JButton(texto);
            botao.setFont(new Font(Font.MONOSPACED, Font.BOLD, 24));
            botao.setBackground(new Color(40, 40, 40));
            botao.setForeground(new Color(255, 176, 0));

            botao.addActionListener(e -> {
                controlador.botaoClicado(texto);
            });

            add(botao);
        }
    }
}