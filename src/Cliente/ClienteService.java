package Cliente;

import Fábricas.DatabaseFactory;
import Produtos.ClienteRepository;
import Produtos.DatabaseConnection;

public class ClienteService {
    private final ClienteRepository repository;
    private final DatabaseConnection connection;

    public ClienteService(DatabaseFactory factory) {
        this.repository = factory.criarRepository();
        this.connection = factory.criarConexao();
    }

    public void cadastrar(String nome) {
        connection.conectar();
        repository.salvar(nome);
    }
}
