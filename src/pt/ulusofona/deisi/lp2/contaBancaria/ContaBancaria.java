package pt.ulusofona.deisi.lp2.contaBancaria;

public class ContaBancaria {
    int saldoInicial;

    public ContaBancaria(int saldoInicial) {
        this.saldoInicial = saldoInicial;
    }


    void deposita(int valor){
        saldoInicial += valor;
    }

    boolean levanta(int valor){
        if (valor > saldoInicial){
            return false;
        }
        saldoInicial -= valor;
        return true;
    }

    String getSaldoComoString(){
        return String.valueOf(saldoInicial);
    }

}