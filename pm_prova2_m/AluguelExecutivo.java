package pm_prova2_m;

public class AluguelExecutivo extends Aluguel {

    // possui quilometragem ilimitada, oferece motorista particular, pode receber
    // avalicação

    public AluguelExecutivo(String nomeCliente, int quantidadeDias, double valorTotal, StatusAluguel status) {
        super(nomeCliente, quantidadeDias, valorTotal, status);
    }

    @Override
    public void exibirDetalhes() {
        System.out.println("Possui quilometragem ilimitada, oferece motorista particular");

    }

    @Override
    public boolean possuiSeguroIncluso() {
        // TODO Auto-generated method stub
        return true;
    }

}
