package pm_prova2_m;

public class AluguelBasico extends Aluguel {

    // permite até 100 km por dia, não possui seguro incluso.

    public AluguelBasico(String nomeCliente, int quantidadeDias, double valorTotal, StatusAluguel status) {
        super(nomeCliente, quantidadeDias, valorTotal, status);
    }

    @Override
    public void exibirDetalhes() {
        System.out.println("Permite até 100 km por dia, não possui seguro incluso.");

    }

    @Override
    public boolean possuiSeguroIncluso() {

        return false;
    }
}
