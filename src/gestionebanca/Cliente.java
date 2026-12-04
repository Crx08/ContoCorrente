package gestionebanca;

class Cliente extends Thread {
    Conto conto;
    String nome;
    String cognome;
    int noperazioni;

    Cliente(String nome,String cognome, Conto c) {
        this.nome = nome;
        this.cognome = cognome;
        conto = c;
        noperazioni = 10;
    }

    @Override
    public void run() {
        int i = 0;
        while (i < noperazioni) {
            int somma = ((int) (Math.random() * 10) + 1) * 50;
            int scelta = (int) (Math.random() * 3);
            if (scelta == 0) {
                conto.versa(nome, somma);
            } else if (scelta == 1) {
                conto.preleva(nome, somma);
            } else {
                conto.visualizzaSaldo(nome);
            }
            i++;
        }
    }
}
