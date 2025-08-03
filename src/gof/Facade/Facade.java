package gof.Facade;

import subsistema1.CRMService;
import subsistema2.CepApi;

public class Facade {

    public void migrarCliente(String nome, String cep){
       String estado =  CepApi.getInstancia().recuperarEstado(cep);

        CRMService.gravarCliente(nome, cep, estado);
    }
}
