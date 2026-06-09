package Produtos;

public class PostgresConnection implements DatabaseConnection {

    @Override
    public void conectar() {
        System.out.println("Conectando ao Postgres");
    }
}
