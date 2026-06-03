public class Barbeiro implements Runnable {

    private final Barbearia barbearia;

    public Barbeiro(Barbearia barbearia) {
        this.barbearia = barbearia;
    }

    @Override
    public void run() {

        while (true) {
            barbearia.atenderCliente();
        }

    }
}