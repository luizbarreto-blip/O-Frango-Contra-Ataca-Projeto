
package mercado.personagens;

public class Frango extends Personagem {

    private static final int DANO_NORMAL = 15;
    private static final int DANO_ESPECIAL = 30;
    private static final int CUSTO_ESPECIAL = 30;
    private static final int CURA_KIT = 35;

    private int energia;
    private boolean kitDisponivel;

    public Frango() {
        this("Frango Congelado");
    }

    public Frango(String nome) {
        super(nome, 100);
        this.energia = 0;
        this.kitDisponivel = true;
    }

    public int getEnergia() {
        return energia;
    }

    @Override
    public void atacar(Personagem alvo) {
        System.out.println("O frango deu uma bicada!");
        alvo.receberDano(DANO_NORMAL);
    }

    public boolean usarTemperoEspecial(Personagem alvo) {
        if (energia < CUSTO_ESPECIAL) {
            return false;
        }

        energia -= CUSTO_ESPECIAL;
        System.out.println("O FRANGO USOU O TEMPERO ESPECIAL!");
        alvo.receberDano(DANO_ESPECIAL);

        return true;
    }

    public void ganharEnergia(int quantidade) {
        if (quantidade < 0) {
            throw new IllegalArgumentException(
                    "A quantidade não pode ser negativa."
            );
        }

        energia += quantidade;
    }

    public void prepararNovaBatalha() {
        kitDisponivel = true;
    }

    public boolean usarKitEmergencia() {
        if (!estaVivo() || !kitDisponivel) {
            return false;
        }

        if (getVida() >= getVidaMaxima()) {
            return false;
        }

        curar(CURA_KIT);
        kitDisponivel = false;

        System.out.println("O frango usou o Kit de Emergência!");
        System.out.println("Vida recuperada: " + CURA_KIT + " HP.");

        return true;
    }
}
