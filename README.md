# ContoCorrente

Applicazione Java in cui più clienti operano sullo stesso conto corrente, per verificare l'utilizzo del **monitor**.

## Funzionamento

La classe `Conto` (package `gestionebanca`) è la risorsa condivisa. Permette di versare, prelevare, visualizzare il saldo e salvare i movimenti nel file `movimenti_<nome>.txt`.

I suoi metodi sono `synchronized`: un thread alla volta acquisisce il monitor del conto, mentre gli altri aspettano. In questo modo si evitano race condition sul saldo.

## Esecuzione

![Esecuzione dell'applicazione](docs/esecuzione.png)

## Riferimenti al corso

TPSIT, UdA 2 (thread, mutua esclusione e monitor), prof.ssa Ciuchetti, classe 5BINF, ITT "A. Volta" di Perugia, a.s. 2026/27.

## Fonti

- *Project Work 2*, Tecnologie e Progettazione di Sistemi Informatici e di Telecomunicazioni, Mondadori Education
- *Claude.ai*
- *Gemini.google.com*: Gemini education fornito dalla scuola con la mail *@voltatechub.edu.it*

## Contributi

- Cesare: sviluppo dell'applicazione
- Claude (Anthropic): aiuto nella scrittura su file e nel README
