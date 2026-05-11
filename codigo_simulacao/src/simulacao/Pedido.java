package simulacao;

public class Pedido {
    private double peso;
    private double volume;
    private double distancia;
    private CalculoFrete calculoFrete;

    public Pedido(double peso, double volume, double distancia) {
        this.peso = peso;
        this.volume = volume;
        this.distancia = distancia;
        this.calculoFrete = new FreteNormal(); // Regra original antes da manutenção
    }

    public void setCalculoFrete(CalculoFrete calculoFrete) {
        this.calculoFrete = calculoFrete;
    }

    public double calcularValorFrete() {
        return calculoFrete.calcular(this.peso, this.volume, this.distancia);
    }
}
