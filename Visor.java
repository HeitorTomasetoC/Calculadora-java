import javax.swing.*;
import java.awt.*;

public class Visor extends JTextField {

    public Visor() {
        setEditable(false);
        setHorizontalAlignment(JTextField.RIGHT);
        setFont(new Font("Arial", Font.BOLD, 40));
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
        if (numero == (long) numero) {
            setText(String.valueOf((long) numero));
        } else {
            setText(String.valueOf(numero));
        }
    }

    public boolean estaVazio() {
        return getText().isEmpty();
    }

}