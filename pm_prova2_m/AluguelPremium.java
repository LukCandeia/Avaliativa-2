package pm_prova2_m;

public class AluguelPremium extends Aluguel {

    // possui quilometragem ilimitada, possui seguro incluso.

    public AluguelPremium(String nomeCliente, int quantidadeDias, double valorTotal, StatusAluguel status) {
        super(nomeCliente, quantidadeDias, valorTotal, status);
    }

    @Override
    public void exibirDetalhes() {
        System.out.println("Nome:" + Aluguel.getNomeCliente());
        System.out.println("Dias:" + Aluguel.getQuantidadeDias());
        System.out.println("Valor:" + Aluguel.getValorTotal());
        System.out.println("Possui quilometragem ilimitada, possui seguro incluso.");

    }

    @Override
    public boolean possuiSeguroIncluso() {
        return true;
    }

}