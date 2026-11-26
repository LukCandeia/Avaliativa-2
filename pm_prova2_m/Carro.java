package pm_prova2_m;

public class Carro extends Veiculo implements Avaliavel {

    private int qtdporta;

    public Carro(String placa, String modelo, int anoFabricacao, double valorDiaria, double quilometragem,
            StatusVeiculo status, int qtdporta) {
        super(placa, modelo, anoFabricacao, valorDiaria, quilometragem, status);
        this.qtdporta = qtdporta;
    }

    @Override
    public void avaliar(int nota) {
    }

    @Override
    public void exibirDetalhes() {
    }

    public int getQtdporta() {
        return qtdporta;
    }

    public void setQtdporta(int qtdporta) {
        this.qtdporta = qtdporta;
    }

    @Override
    public boolean possuiSeguroEspecial() {
        return false;
    }

}