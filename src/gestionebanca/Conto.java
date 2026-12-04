package gestionebanca;

import java.io.BufferedWriter;
import java.io.FileWriter;
import java.io.IOException;

class Conto {
    long saldo;  // Risorsa condivisa
    String nome;
    String movimenti;

    Conto(String nome, int saldo) {
        this.nome = nome;
        this.saldo = saldo;
        movimenti = "Apertura conto " + nome + " saldo iniziale: " + saldo + "\n";
    }

    public synchronized void versa(String cliente, int somma) {
        saldo = saldo + somma;
        String riga = cliente + " versa " + somma + " saldo: " + saldo;
        movimenti = movimenti + riga + "\n";
        System.out.println("[" + nome + "] " + riga);
    }

    public synchronized void preleva(String cliente, int somma) {
        String riga;
        if (saldo >= somma) {
            saldo = saldo - somma;
            riga = cliente + " preleva " + somma + " saldo: " + saldo;
        } else {
            riga = cliente + " preleva " + somma + " non è possibile prelevare, saldo insufficiente: " + saldo;
        }
        movimenti = movimenti + riga + "\n";
        System.out.println("[" + nome + "] " + riga);
    }

    public synchronized long visualizzaSaldo(String cliente) {
        String riga = cliente + " visualizza saldo: " + saldo;
        movimenti = movimenti + riga + "\n";
        System.out.println("[" + nome + "] " + riga);
        return saldo;
    }

    public synchronized void stampaMovimenti() {
        BufferedWriter bw = null;
        try {
            bw = new BufferedWriter(new FileWriter("movimenti_" + nome + ".txt"));
            bw.write(movimenti);
            bw.flush();
        } catch (IOException e) {
            System.err.println("Errore nella scrittura del file: " + e.getMessage());
        } finally {
            if (bw != null) {
                try {
                    bw.close();
                } catch (IOException e) {
                    System.err.println("Errore nella chiusura del file: " + e.getMessage());
                }
            }
        }
    }
}