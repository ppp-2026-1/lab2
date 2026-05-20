package br.ufu.ppp.lab2.q1;

/**
 *
 * @author fabiola
 */
public class IPhoneS implements Celular {

    @Override
    public void fazLigacao() {
        System.out.println("IphoneS fazendo ligação...");
    }

    @Override
    public void tiraFoto() {
        System.out.println("IphoneS tirando foto...");
    }
    
}
