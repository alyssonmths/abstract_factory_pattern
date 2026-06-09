package Produtos;

public class MySQLConnection implements DatabaseConnection {

    @Override
    public void conectar() {
        System.out.println("Conectando ao MySQL");
    }
}
