public class Logica {
    private double primeiroNumero;
    private String operacao = "";

    public void definirOperacao(double numero, String operacao) {
        this.primeiroNumero = numero;
        this.operacao = operacao;
    }

    public double calcular(double segundoNumero) {
        double resultado;

        switch (operacao) {
            case "+":
                resultado = primeiroNumero + segundoNumero;
                break;
            case "-":
                resultado = primeiroNumero - segundoNumero;
                break;
            case "*":
                resultado = primeiroNumero * segundoNumero;
                break;
            case "/":
                if (segundoNumero != 0) {
                    resultado = primeiroNumero / segundoNumero;
                } else {
                    resultado = 0; // Evita divisão por zero
                }
                break;
            default:
                resultado = segundoNumero;
                break;
        }

        return resultado;
    }
    public void limpar() {
        primeiroNumero = 0;
        operacao = "";
    }
    
    public boolean temOperacao() {
        if (operacao.isEmpty()) {
            return false;
        } else {
            return true;
        }
    }
}