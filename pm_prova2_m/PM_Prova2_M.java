package pm_prova2_m;

import java.util.ArrayList;
import java.util.Scanner;

public class PM_Prova2_M {

    public static void main(String[] args) {
        
        Scanner sc = new Scanner(System.in);

        private void DadosIniciais(ArrayList<Veiculo> veiculos, ArrayList<Aluguel> alugueis) {  

        }

        private void exibirVeiculos() {
        }

        private void exibirAlugueisCadastrados() {
        }

        ArrayList<Veiculo> veiculos = new ArrayList<>();
        ArrayList<Aluguel> alugueis = new ArrayList<>();

        DadosInicias(veiculos, alugueis);

        do {
            System.out.println("Escolha uma opção: \n 1. Alugar Veículo \n 2. Inspecionar Veículo \n  3.Exibir Veículos \n 4. Exibir Alugueis Cadastrados \n 5. Exibir Apenas Veiculos Disponíveis \n 6. Sair");
            op = sc.nextInt();
            sc.nextLine();
        } while (op >= 1 || op <= 5);
    }

}
