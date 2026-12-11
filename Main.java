import javax.swing.*;
import javax.swing.plaf.metal.MetalLookAndFeel;

public class Main {
    public static void main(String[] args) throws Exception {
        MetalLookAndFeel.setCurrentTheme(new TemaRetro());
        UIManager.setLookAndFeel(new MetalLookAndFeel());
        JFrame.setDefaultLookAndFeelDecorated(true);
        Janela janela = new Janela();
        janela.setVisible(true);
    }
}