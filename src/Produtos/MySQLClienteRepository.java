package Produtos;

public class MySQLClienteRepository implements ClienteRepository {

    @Override
    public void salvar(String nome) {
        System.out.println("Salvando cliente no MySQL");
        System.out.printf("INSERT INTO Cliente (nome) VALUES %s", nome);
    }
}
