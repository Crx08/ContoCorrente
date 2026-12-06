# ContoCorrente

Applicazione Java in cui più clienti operano sullo stesso conto corrente, ma grazie alla mutua esclusione non si verifica che due utenti modifichino il dato condiviso in maniera simultanea.

## Funzionamento

La classe `Conto` è la risorsa condivisa. Permette di versare, prelevare, visualizzare il saldo e salvare i movimenti nel file `movimenti_<nome>.txt`.

I suoi metodi sono `synchronized`: un thread alla volta acquisisce il monitor del conto, mentre gli altri aspettano. In questo modo si evitano race condition sul saldo.


## Fonti

- *Project Work 2*, Tecnologie e Progettazione di Sistemi Informatici e di Telecomunicazioni, Mondadori Education
- *Gemini.google.com*: Gemini education fornito dalla scuola con la mail *@voltatechub.edu.it*
- Repository GitHub di Monica Ciuchetti "Gestione Banca" (non sincronizzato): https://github.com/mciuchetti/GestioneBanca.git