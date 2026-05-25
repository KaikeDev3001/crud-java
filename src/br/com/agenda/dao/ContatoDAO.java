package br.com.agenda.dao;

import br.com.agenda.factory.ConnectionFactory;
import br.com.agenda.model.Contato;

import java.sql.ResultSet;
import java.util.ArrayList;
import java.util.List;
import java.sql.Connection;
import java.sql.Date;
import java.sql.PreparedStatement;

// CRUD
public class ContatoDAO {

    // CREATE
    public void save(Contato contato) {
        // Comando de Inserção de dados na tabela
        String sql = "INSERT INTO contatos (nome, idade, dataCadastro) VALUES (?, ?, ?)";

        Connection conn = null;
        PreparedStatement pstm = null; // prepara o estado

        try {
            // criar uma conexão com o BD
            conn = ConnectionFactory.createConnectionToMySQL();

            // criamos uma PreparedStatement para executar uma query
            pstm = (PreparedStatement) conn.prepareStatement(sql);

            // adiciona os valores esperados pela query
            pstm.setString(1, contato.getNome());
            pstm.setInt(2, contato.getIdade());
            pstm.setDate(3, new Date(contato.getDataCadastro().getTime()));

            // executar query
            pstm.execute();
            System.out.println(".");
            System.out.println("Contato salvo com sucesso!");
            System.out.println(".");
            System.out.println(".");

        } catch (Exception e) {
            e.printStackTrace();
        } finally {

            // fechar conexões
            try {
                if (pstm != null) {
                    pstm.close();
                }

                if (conn != null) {
                    conn.close();
                }
            } catch (Exception e) {
                e.printStackTrace();
            }
        }
    }
    // READ
    public List<Contato> listContatos() {
        String sql = "SELECT * FROM contatos";

        List<Contato> contatos = new ArrayList<Contato>();

        // conexão com o banco
        Connection conn = null;
        PreparedStatement pstm = null;
        // classe que recupera os dados do banco
        ResultSet rs = null;

        try {
            conn = ConnectionFactory.createConnectionToMySQL();

            pstm = (PreparedStatement) conn.prepareStatement(sql);

            rs = pstm.executeQuery();

            while (rs.next()) {
                Contato contato = new Contato();
                // Recupera os dados da tabela
                contato.setId(rs.getInt("id"));
                contato.setNome(rs.getString("nome"));
                contato.setIdade(rs.getInt("idade"));
                contato.setDataCadastro(rs.getDate("dataCadastro"));

                contatos.add(contato);
                System.out.println(".");
                System.out.println(".");
            }

        } catch (Exception e) {
            e.printStackTrace();
        } finally {
            try {
                if(rs != null) {
                    rs.close();
                }
                if(pstm != null) {
                    pstm.close();
                }
                if(conn != null) {
                    conn.close();
                }
            } catch (Exception e) {
                e.printStackTrace();
            }
        }
        return contatos;
    }

    // UPDATE
    public void update(Contato contato) {
        String sql = "UPDATE contatos SET nome = ?, idade = ?, dataCadastro = ? WHERE id = ?";

        Connection conn = null;
        PreparedStatement pstm = null;

        try {
            // cria conexão
            conn = ConnectionFactory.createConnectionToMySQL();

            // criar a classe para executar a query
            pstm = conn.prepareStatement(sql);

            // adicionar os valores para atualizar
            pstm.setString(1, contato.getNome());
            pstm.setInt(2, contato.getIdade());
            pstm.setDate(3, new Date(contato.getDataCadastro().getTime()));

            // qual Id deseja atualizar?
            pstm.setInt(4, contato.getId());

            // executa a query
            pstm.execute();
            System.out.println(".");
            System.out.println("Contato atualizado com sucesso!");
            System.out.println(".");
            System.out.println(".");

        } catch (Exception e) {
            e.printStackTrace();
        } finally {

            try {
                if(pstm != null) {
                    pstm.close();
                }
                if(conn != null) {
                    conn.close();
                }

            } catch (Exception e) {
                e.printStackTrace();
            }
        }
    }

    // DELETE
    public void delete(int id) {
        String sql = "DELETE FROM contatos WHERE id = ?";

        Connection conn = null;
        PreparedStatement pstm = null;

        try {
            conn = ConnectionFactory.createConnectionToMySQL();
            pstm = conn.prepareStatement(sql);

            pstm.setInt(1, id);

            pstm.execute();
            System.out.println(".");
            System.out.println("Contato deletado com sucesso!");
            System.out.println(".");
            System.out.println(".");

        } catch (Exception e) {
            e.printStackTrace();
        } finally {
            try {
                if(pstm != null) {
                    pstm.close();
                }
                if(conn != null) {
                    conn.close();
                }
            } catch (Exception e) {
                e.printStackTrace();
            }
        }

    }
}
