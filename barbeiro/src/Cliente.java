public class Cliente implements Runnable {

    private final Barbearia barbearia;
    private final int id;

    public Cliente(Barbearia barbearia, int id) {
        this.barbearia = barbearia;
        this.id = id;
    }

    @Override
    public void run() {
        barbearia.entrarNaBarbearia(id);
    }
}