package br.ufu.ppp.lab2.q1;

/**
 *
 * @author fabiola
 */
public class AppleFactory implements FabricanteCelular {

    @Override
    public Celular constroiCelular(String modelo) {
        if(modelo.equals("IPhoneX")){
            return new IPhoneX();
        } else {
            return new IPhoneS();
        }
    }
    
}
