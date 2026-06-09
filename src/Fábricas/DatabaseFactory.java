package Fábricas;

import Produtos.ClienteRepository;
import Produtos.DatabaseConnection;

public interface DatabaseFactory {
    ClienteRepository criarRepository();
    DatabaseConnection criarConexao();
}
