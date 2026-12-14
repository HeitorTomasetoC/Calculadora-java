public class Controlador {
    private Visor visor;
    private Logica logica;
    private boolean mostrandoResultado;

    public Controlador(Visor visor) {
        this.visor = visor;
        this.logica = new Logica();
    }
    public void botaoClicado(String texto) {
        if (texto.equals("C")) {
            visor.limpar();
            logica.limpar();

        } else if (texto.equals("+") || texto.equals("-") || texto.equals("*") || texto.equals("/")) {
            if (visor.estaVazio() || visor.temErro()) {
                return;
            }
            double numero = visor.getNumero();
            if (logica.temOperacao()) {
                numero = logica.calcular(numero);
            }
            logica.definirOperacao(numero, texto);
            visor.limpar();

        } else if (texto.equals("=")) {
            if (visor.estaVazio() || visor.temErro()) {
                return;
            }
            double segundoNumero = visor.getNumero();
            double resultado = logica.calcular(segundoNumero);
            visor.mostrar(resultado);
            logica.limpar();
            mostrandoResultado = true;
        
        } else if (texto.equals("←")) {
            if (mostrandoResultado) {
                visor.limpar();
                mostrandoResultado = false;
            } else {
                visor.apagarUltimo();
            }
        
        } else if (texto.equals(".")) {
        if (mostrandoResultado) {
            visor.limpar();
            mostrandoResultado = false;
        }
        if (visor.temPonto()) {
            return;
        }
        if (visor.estaVazio() || visor.temErro()) {
            visor.adicionar("0.");
        } else {
            visor.adicionar(texto);
        }
        
        } else {
            if (mostrandoResultado) {
                visor.limpar();
                mostrandoResultado = false;
            }
            visor.adicionar(texto);
        }
    }
}