import javax.swing.plaf.ColorUIResource;
import javax.swing.plaf.metal.DefaultMetalTheme;

public class TemaRetro extends DefaultMetalTheme {
    private ColorUIResource preto = new ColorUIResource(20, 20, 20);
    private ColorUIResource ambar = new ColorUIResource(255, 176, 0);

    @Override
    public ColorUIResource getWindowTitleBackground() {
        return preto;
    }

    @Override
    public ColorUIResource getWindowTitleForeground() {
        return ambar;
    }

    @Override
    public ColorUIResource getWindowTitleInactiveBackground() {
        return preto;
    }
    
    @Override
    public ColorUIResource getWindowTitleInactiveForeground() {
        return ambar;
    }

    @Override
    protected ColorUIResource getPrimary1() {
        return ambar;
    }

    @Override
    protected ColorUIResource getPrimary2() {
        return ambar;
    }

    @Override
    protected ColorUIResource getPrimary3() {
        return preto;
    }

    @Override
    protected ColorUIResource getWhite() {
        return preto;
    }

        @Override
    protected ColorUIResource getSecondary1() {
        return ambar;
    }

    @Override
    protected ColorUIResource getSecondary2() {
        return ambar;
    }

    @Override
    protected ColorUIResource getSecondary3() {
        return preto;
    }
}
