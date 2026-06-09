import Cliente.ClienteService;
import Fábricas.DatabaseFactory;
import Fábricas.MySQLFactory;

public class Main {
    public static void main(String[] args) {

        // Instancia a fábrica concreta com seus respectivos produtos
        DatabaseFactory factory = new MySQLFactory();

        // Instancia a service que irá chamar os métodos da fábrica
        ClienteService service = new ClienteService(factory);

        // Chama o método cadastrar
        service.cadastrar("Maria");
    }
}