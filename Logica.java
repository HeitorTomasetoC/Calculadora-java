public class Logica {
    private double PrimeiroNumero;
    private String operaçao = "";

    public void definirOperaçao(double numero, String operaçao) {
        this.PrimeiroNumero = numero;
        this.operaçao = operaçao;
    }

    public double calcular(double segundoNumero) {
        double resultado;

        switch (operaçao) {
            case "+":
                resultado = PrimeiroNumero + segundoNumero;
                break;
            case "-":
                resultado = PrimeiroNumero - segundoNumero;
                break;
            case "*":
                resultado = PrimeiroNumero * segundoNumero;
                break;
            case "/":
                if (segundoNumero != 0) {
                    resultado = PrimeiroNumero / segundoNumero;
                } else {
                    resultado = 0; // Evita divisão por zero
                }
                break;
            default:
                resultado = 0;
                break;
        }

        return resultado;
    }
    public void limpar() {
        PrimeiroNumero = 0;
        operaçao = "";
    }
}

