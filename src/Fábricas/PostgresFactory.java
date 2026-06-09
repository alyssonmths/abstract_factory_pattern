package Fábricas;

import Produtos.ClienteRepository;
import Produtos.DatabaseConnection;
import Produtos.PostgresClienteRepository;
import Produtos.PostgresConnection;

public class PostgresFactory implements DatabaseFactory {
    @Override
    public DatabaseConnection criarConexao() {
        return new PostgresConnection();
    }

    @Override
    public ClienteRepository criarRepository() {
        return new PostgresClienteRepository();
    }
}
