import javax.swing.*;
import java.awt.*;

public class Visor extends JTextField {

    public Visor() {
        setEditable(false);
        setHorizontalAlignment(JTextField.RIGHT);
        setFont(new Font(Font.MONOSPACED, Font.BOLD, 40));
        setBackground(Color.black);
        setForeground(new Color(255, 176, 0));
    }

    public void adicionar(String texto) {
        setText(getText() + texto);
    }

    public void limpar() {
        setText("");
    }

    public double getNumero() {
        return Double.parseDouble(getText());
    }

    public void mostrar(double numero) {
        if (Double.isNaN(numero)) {
            setText("Erro");
            return;
        }
        if (numero == (long) numero) {
            setText(String.valueOf((long) numero));
        } else {
            setText(String.valueOf(numero));
        }
    }

    public boolean estaVazio() {
        return getText().isEmpty();
    }

    public void apagarUltimo() {
    if (estaVazio()) {
        return;
    }
    String texto = getText();
    setText(texto.substring(0, texto.length() - 1));
    }

    public boolean temPonto() {
        return getText().contains(".");
    }

    public boolean temErro() {
        return getText().equals("Erro");
    }
}