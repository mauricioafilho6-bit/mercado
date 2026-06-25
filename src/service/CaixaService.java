package service;

public class CaixaService {

    private Caixa caixa;

    public CaixaService() {
        caixa = new Caixa();
    }

    public double calcularTroco(double valorPago, double total) {
        return caixa.calcularTroco(valorPago, total);
    }
}
