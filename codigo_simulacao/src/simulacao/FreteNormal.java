package simulacao;

public class FreteNormal implements CalculoFrete {
    @Override
    public double calcular(double peso, double volume, double distancia) {
        // Regra antiga: cálculo baseado apenas no peso e distância
        return (peso * 0.5) + (distancia * 0.1);
    }
}
