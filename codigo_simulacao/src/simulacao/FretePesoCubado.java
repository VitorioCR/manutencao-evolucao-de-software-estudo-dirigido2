package simulacao;

public class FretePesoCubado implements CalculoFrete {
    private double fatorCubagem = 300.0; // Fator de cubagem padrão (ex: 300 kg/m³)

    @Override
    public double calcular(double peso, double volume, double distancia) {
        // Nova regra: cálculo considera o maior valor entre o peso real e o peso cubado
        double pesoCubado = volume * fatorCubagem;
        double pesoConsiderado = Math.max(peso, pesoCubado);
        
        return (pesoConsiderado * 0.5) + (distancia * 0.1);
    }
}
