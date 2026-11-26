package pm_prova2_m;

public class Moto extends Veiculo implements Avaliavel, Inspecionavel {

    private int cilindrada;

    public Moto(String placa, String modelo, int anoFabricacao, double valorDiaria, double quilometragem,
            StatusVeiculo status, int cilindrada) {
        super(placa, modelo, anoFabricacao, valorDiaria, quilometragem, status);
        this.cilindrada = cilindrada;
    }

    public int getCilindrada() {
        return cilindrada;
    }

    @Override
    public void avaliar(int nota) {
    }

    public void setCilindrada(int cilindrada) {
        this.cilindrada = cilindrada;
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
}