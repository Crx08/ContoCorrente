package gestionebanca;

public class GestioneBanca {
    public static void main(String args[]) {
        System.out.println("Apertura sessione");
        Conto conto1 = new Conto("conto1", 50000);
        Conto conto2 = new Conto("conto2", 3000);

        // Suddivisione conti correnti:
        // 1° Conto: Giovanni Rossi, Gabriele Catalucci, Matteo Roses
        // 2° Conto: Metteo Frittelli, Jabed Ahmed
        Cliente c1 = new Cliente("Giovanni", "Rossi", conto1);
        Cliente c2 = new Cliente("Gabriele", "Catalucci", conto1);
        Cliente c3 = new Cliente("Matteo", "Roses", conto1);
        Cliente c4 = new Cliente("Matteo", "Frittelli", conto2);
        Cliente c5 = new Cliente("Jabed", "Ahmed", conto2);
        c1.start();
        c2.start();
        c3.start();
        c4.start();
        c5.start();

        try {
            Thread.sleep(1500);
        } catch (InterruptedException e) {
            System.err.println("Errore nell'utilizzo di sleep()");
        }

        conto1.stampaMovimenti();
        conto2.stampaMovimenti();
        System.out.println("Chiusura della sessione ");
    }
}
