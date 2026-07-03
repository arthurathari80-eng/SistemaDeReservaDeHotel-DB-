package Rei.Project;

import java.sql.Connection;
import java.sql.SQLException;
import java.sql.Statement;
import java.util.InputMismatchException;
import java.util.Scanner;
import java.util.SimpleTimeZone;

import Rei.hospede.Hospede;
import Rei.hospede.FormaPag;
import Rei.jDBC_ClassConnection.ClassConnection;

public class Project {
    public static void main(String[] args) throws SQLException {

        Scanner sc = new Scanner(System.in);

        System.out.println("Qual sua cidade: ");
        String cidade = sc.next();

        System.out.println("Qual seu nome: ");
        String nome = sc.next();

        int idade = 0;
        try {
            System.out.println("Qual sua idade: ");
            idade = sc.nextInt();
        } catch (InputMismatchException e) {
            System.out.println("Erro: ALGO DEU ERRADO " + e.getMessage() );
            System.exit(0);
        }

        int quantity = 0;
        int in = 0;
        int out = 0;

        try {
            System.out.println("Quantas pessoas: ");
            quantity = sc.nextInt();
            System.out.println("Quantos dias até a chegada: ");
            in = sc.nextInt();
            System.out.println("Quantos dias até check-out: ");
            out = sc.nextInt();
        } catch (InputMismatchException e) {
            System.out.println("ERROR... "+ e.getMessage());
            System.exit(0);
        }

        System.out.println("Qual o hotel: ");
        String but = sc.next();

        System.out.println("Deseja o Quarto-1/Quarto-2/Quarto-3");
        String quarto = sc.next();
        System.out.println();

        System.out.println("Qual a forma de pagamento (DEBITO, CREDITO, PIX, DINHEIRO):");
        String pagarTexto = sc.next().toUpperCase();
        FormaPag pagar = FormaPag.valueOf(pagarTexto);

        Connection conexao = ClassConnection.getConnection();

        String sql ="INSERT INTO hospede (nome, idade) VALUES ('"+nome+"', '"+idade+"'); ";
        String sql2 = " INSERT INTO hotel (nomeDoHotel) VALUES ('"+but+"'); ";
        String sql3 = " INSERT INTO cidade (nomeDaCidade) VALUES ('"+cidade+"'); ";

        Statement stmt = conexao.createStatement();
        stmt.execute(sql);
        stmt.execute(sql2);
        stmt.execute(sql3);
        System.out.println("Tabela criada com sucesso!");
        conexao.close();

        System.out.println("Valor do Quarto $220");
        System.out.println("Insira o valor: ");
        int price = sc.nextInt();

        Hospede hospe = new Hospede(cidade, quantity, in, out, but, pagar, price);

        System.out.println("Quartos do hotel... ");
        hospe.Hope();

        hospe.valor();


    }
}