package Produtos;

public class PostgresClienteRepository implements ClienteRepository {

    @Override
    public void salvar(String nome) {
        System.out.println("Salvando cliente no Postgres");
        System.out.printf("INSERT INTO Cliente (nome) VALUES %s", nome);
    }
}
