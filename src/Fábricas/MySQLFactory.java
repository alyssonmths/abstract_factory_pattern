package Fábricas;

import Produtos.ClienteRepository;
import Produtos.DatabaseConnection;
import Produtos.MySQLClienteRepository;
import Produtos.MySQLConnection;

public class MySQLFactory implements DatabaseFactory {
    @Override
    public ClienteRepository criarRepository() {
        return new MySQLClienteRepository();
    }

    @Override
    public DatabaseConnection criarConexao() {
        return new MySQLConnection();
    }
}
