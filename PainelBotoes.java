import javax.swing.*;
import java.awt.*;

public class PainelBotoes extends JPanel {

    public PainelBotoes(Controlador controlador) {
        setLayout(new GridLayout(4, 4));

        String[] textos = {
            "7", "8", "9", "/",
            "4", "5", "6", "*",
            "1", "2", "3", "-",
            "C", "0", "=", "+"
        };

        for (String texto : textos) {
            JButton botao = new JButton(texto);
            botao.setFont(new Font("Arial", Font.BOLD, 24));

            botao.addActionListener(e -> {
                controlador.botaoClicado(texto);
            });

            add(botao);
        }
    }
}