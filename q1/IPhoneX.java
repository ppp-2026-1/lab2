package br.ufu.ppp.lab2.q1;

/**
 *
 * @author fabiola
 */
public class IPhoneX implements Celular {

    @Override
    public void fazLigacao() {
        System.out.println("IphoneX fazendo ligação...");
    }

    @Override
    public void tiraFoto() {
        System.out.println("IphoneX tirando foto...");
    }
    
}
