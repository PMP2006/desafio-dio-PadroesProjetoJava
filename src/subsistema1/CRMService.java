package subsistema1;

public class CRMService {

    private CRMService() {
    }

    public static void gravarCliente(String nome, String cep, String estado){
        System.out.println("Cliente salvo no sistema de CRM");
        System.out.println(nome);
        System.out.println(cep);
        System.out.println(estado);
    }

}
