package pm_prova2_m;

public class Van extends Veiculo implements Avaliavel, Inspecionavel {

    private int qtdmax;

    public Van(String placa, String modelo, int anoFabricacao, double valorDiaria, double quilometragem,
            StatusVeiculo status, int qtdmax) {
        super(placa, modelo, anoFabricacao, valorDiaria, quilometragem, status);
        this.qtdmax = qtdmax;
    }

    public void setQtdmax(int qtdmax) {
        this.qtdmax = qtdmax;
    }

    @Override
    public void avaliar(int nota) {
    }

    @Override
    public void exibirDetalhes() {

    }

    @Override
    public boolean possuiSeguroEspecial() {
        return false;
    }

    @Override
    public void realizarInspecao() {

    }

    public int getQtdmax() {
        return qtdmax;
    }

}