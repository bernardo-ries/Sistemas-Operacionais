public class Main {

    public static void main(String[] args) throws InterruptedException {

        Barbearia barbearia = new Barbearia(3);

        Thread barbeiroThread = new Thread(new Barbeiro(barbearia));

        barbeiroThread.start();

        for (int i = 1; i <= 10; i++) {

            Thread clienteThread = new Thread(new Cliente(barbearia, i));

            clienteThread.start();

            Thread.sleep((long) (Math.random() * 1000));
        }
    }
}