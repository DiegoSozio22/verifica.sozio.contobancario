package sozio.it;


public class ContoBancario {
    /**
    * @param iban il numero del conto bancario
    * @param saldo il saldo iniziale del conto bancario
     */
    protected String iban;
    protected double saldo;
  
    /**
     * Costruttore che inizializza il conto bancario con un IBAN e un saldo iniziale.
     */
    public ContoBancario(String iban, double saldo) {
        this.iban = iban;
        this.saldo = saldo;
    }

    /**
     * Restituisce il numero del conto bancario 
     * @return il numero del conto bancario
     */
    public String getIban() {
        return iban;
    }

    /**
     * Restituisce il saldo corrente del conto bancario
     * @return il saldo del conto bancario
     */
    public double getSaldo() {
        return saldo;
    }

    /**
     * Deposita una somma di denaro sul conto bancario incrementando il saldo
     * @param importo l'importo da depositare
     * @throws IllegalArgumentException se l'importo è negativo
     */
    public void deposita(double importo) {
        if (importo < 0) {
            throw new IllegalArgumentException("l'importo da depositare non può essere negativo");
        }
        saldo = saldo + importo;
    }

    /**
     * Preleva una somma di denaro dal conto bancario decrementando il saldo
     * @param importo l'importo da prelevare
     * @throws IllegalArgumentException se l'importo è negativo o supera il saldo
     */
    public void preleva(double importo) {
        if (importo < 0) {
            throw new IllegalArgumentException("l'importo da prelevare non può essere negativo");
        }
        if (importo > saldo) {
            throw new IllegalArgumentException("saldo insufficiente");
        }
        saldo = saldo - importo;
    }

    /**
     * Restituisce una rappresentazione stringa del conto bancario, includendo l'iban
     * e il saldo 
     * @return  rappresentazione stringa del conto bancario inclusivo di iban e saldo
     */
    @Override
    public String toString() {
        return "Conto Bancario:" +
               "IBAN: " + iban + " " +
               "Saldo: " + saldo ;
    }
}
