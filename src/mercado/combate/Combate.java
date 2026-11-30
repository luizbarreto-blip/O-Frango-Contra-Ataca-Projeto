
package mercado.combate;

import java.util.Scanner;
import mercado.personagens.Frango;
import mercado.inimigos.Inimigo;

public class Combate {

    private Scanner scanner;

    public Combate(Scanner scanner) {
        this.scanner = scanner;
    }

    public boolean iniciarCombate(Frango frango, Inimigo inimigo) {

        // Disponibiliza um kit no início de cada batalha
        frango.prepararNovaBatalha();

        System.out.println("\n=== COMBATE INICIADO ===");
        System.out.println("Inimigo: " + inimigo.getNome());

        while (frango.estaVivo() && inimigo.estaVivo()) {

            System.out.println("\n-------------------------");
            System.out.println("Vida do frango "+frango.getNome()+": "  + frango.getVida());
            System.out.println("Vida do inimigo: " + inimigo.getVida());
            System.out.println("Energia: " + frango.getEnergia());

            System.out.println("\nEscolha sua ação:");
            System.out.println("1 - Ataque normal");
            System.out.println("2 - Tempero Especial (30 energia)");
            System.out.println("3 - Kit de Emergência (+30 HP)");

            int escolha = lerEscolha();

            switch (escolha) {

                case 1:
                    frango.atacar(inimigo);
                    break;

                case 2:
                    if (!frango.usarTemperoEspecial(inimigo)) {
                        System.out.println("Energia insuficiente!");
                    }
                    break;

                case 3:
                    if (!frango.usarKitEmergencia()) {
                        System.out.println(
                                "Não é possível utilizar o kit agora!"
                        );
                    }
                    break;

                default:
                    System.out.println("Opção inválida!");
                    break;
            }

            // O inimigo ataca se ainda estiver vivo
            if (inimigo.estaVivo()) {
                inimigo.atacar(frango);
            }
        }

        if (frango.estaVivo()) {
            System.out.println("\nVocê derrotou " + inimigo.getNome() + "!");
            frango.ganharEnergia(15);
            System.out.println("Você ganhou 10 pontos de energia!");

            return true;
        }

        System.out.println("\nO frango foi derrotado!");
        return false;
    }

    private int lerEscolha() {

        while (!scanner.hasNextInt()) {
            System.out.println("Digite um número válido!");
            scanner.next();
        }

        return scanner.nextInt();
    }
}
