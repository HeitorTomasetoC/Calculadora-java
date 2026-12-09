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
            double numero = visor.getNumero();
            logica.definirOperacao(numero, texto);
            visor.limpar();

        } else if (texto.equals("=")) {
            double segundoNumero = visor.getNumero();
            double resultado = logica.calcular(segundoNumero);
            visor.mostrar(resultado);
            
        } else {
            visor.adicionar(texto);
        }
    }
}
