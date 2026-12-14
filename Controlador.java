public class Controlador {
    private Visor visor;
    private Logica logica;

    public Controlador(Visor visor) {
        this.visor = visor;
        this.logica = new Logica();
    }
    public void botaoClicado(String texto) {
        if (texto.equals("C")) {
            visor.limpar();
            logica.limpar();

        } else if (texto.equals("+") || texto.equals("-") || texto.equals("*") || texto.equals("/")) {
            if (visor.estaVazio()) {
                return;
            }
            double numero = visor.getNumero();
            if (logica.temOperacao()) {
                numero = logica.calcular(numero);
            }
            logica.definirOperacao(numero, texto);
            visor.limpar();

        } else if (texto.equals("=")) {
            if (visor.estaVazio()) {
                return;
            }
            double segundoNumero = visor.getNumero();
            double resultado = logica.calcular(segundoNumero);
            visor.mostrar(resultado);
            logica.limpar();
        
        } else if (texto.equals("←")) {
            visor.apagarUltimo();
        
        } else {
            visor.adicionar(texto);
        }
    }
}
