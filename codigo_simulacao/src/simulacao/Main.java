package simulacao;

public class Main {
    public static void main(String[] args) {
        System.out.println("--- Simulação de Manutenção: Cálculo de Frete ---");
        
        // Dados do pedido: Peso = 10kg, Volume = 0.1m³, Distância = 100km
        // O peso cubado será 0.1 * 300 = 30kg. 
        // Como 30kg > 10kg, o peso considerado na nova regra será 30kg.
        Pedido pedido = new Pedido(10, 0.1, 100);
        
        // Antes da manutenção (Regra Antiga)
        System.out.println("\n[Antes da Manutenção - Frete Normal]");
        System.out.println("Valor do Frete: R$ " + pedido.calcularValorFrete());
        
        // Após a manutenção (Nova Regra via User Story / Change Request)
        pedido.setCalculoFrete(new FretePesoCubado());
        System.out.println("\n[Após a Manutenção - Frete por Peso Cubado]");
        System.out.println("Valor do Frete: R$ " + pedido.calcularValorFrete());
        
        System.out.println("\nManutenção implementada com sucesso usando o padrão Strategy!");
    }
}
