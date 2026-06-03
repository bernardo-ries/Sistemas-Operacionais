import java.util.concurrent.Semaphore;

public class Barbearia {

    private final int totalCadeiras;
    private int cadeirasOcupadas = 0;

    private final Semaphore clientes = new Semaphore(0);
    private final Semaphore barbeiro = new Semaphore(0);
    private final Semaphore mutex = new Semaphore(1);

    public Barbearia(int totalCadeiras) {
        this.totalCadeiras = totalCadeiras;
    }

    public void atenderCliente() {
        try {
            System.out.println("Barbeiro: Dormindo Zzz...");

            clientes.acquire();

            mutex.acquire();

            cadeirasOcupadas--;

            barbeiro.release();

            mutex.release();

            System.out.println("Barbeiro: Cortando o cabelo...");
            Thread.sleep(2000);
            System.out.println("Barbeiro: Terminou o corte.");

        } catch (InterruptedException e) {
            Thread.currentThread().interrupt();
        }
    }

    public void entrarNaBarbearia(int clienteId) {
        try {
            mutex.acquire();

            if (cadeirasOcupadas < totalCadeiras) {

                cadeirasOcupadas++;

                System.out.println("Cliente " + clienteId + ": Entrou. Cadeiras ocupadas: " + cadeirasOcupadas);

                clientes.release();

                mutex.release();

                barbeiro.acquire();

                System.out.println("Cliente " + clienteId + ": Está tendo o cabelo cortado.");
            } else {
                System.out.println("Cliente " + clienteId + ": Barbearia cheia. Foi embora.");
                mutex.release();
            }

        } catch (InterruptedException e) {
            Thread.currentThread().interrupt();
        }
    }
}