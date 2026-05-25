package br.com.agenda.application;

import br.com.agenda.dao.ContatoDAO;
import br.com.agenda.model.Contato;

import java.util.Date;
import java.util.Scanner;
import java.util.Timer;
import java.util.TimerTask;

public class Main {
    public static void main(String[] args) {

        Scanner sc = new Scanner(System.in);

        ContatoDAO contatoDao = new ContatoDAO();
        Timer timer = new Timer();

        boolean executando = true;

        while (executando) {

            System.out.println("---------- Lista de Contatos: ----------");
            System.out.println("1. Adicionar Contato;");
            System.out.println("2. Listar Contato;");
            System.out.println("3. Atualizar Contato;");
            System.out.println("4. Deletar Contato;");
            System.out.println("0. Sair.");

            System.out.print("Escolha uma das opções: ");
            int opcao = sc.nextInt();

            switch (opcao) {

                case 1:

                    Contato contato = new Contato();

                    System.out.print("Digite o nome do contato: ");
                    String nome = sc.next();
                    contato.setNome(nome);

                    System.out.print("Digite a idade do contato: ");
                    int idade = sc.nextInt();
                    contato.setIdade(idade);

                    contato.setDataCadastro(new Date());

                    contatoDao.save(contato);

                    break;

                case 2:

                    for (Contato ct : contatoDao.listContatos()) {
                        System.out.println("Contato: " + ct.getNome());
                    }

                    break;

                case 3:

                    Contato c = new Contato();

                    System.out.print("Digite o id do contato: ");
                    int idAt = sc.nextInt();

                    c.setId(idAt);

                    System.out.print("Digite o nome do contato: ");
                    String nomeAt = sc.next();
                    c.setNome(nomeAt);

                    System.out.print("Digite a idade do contato: ");
                    int idadeAt = sc.nextInt();
                    c.setIdade(idadeAt);

                    c.setDataCadastro(new Date());

                    contatoDao.update(c);

                    break;

                case 4:

                    System.out.print("Informe o id do contato que será deletado: ");
                    int id = sc.nextInt();

                    contatoDao.delete(id);

                    break;

                case 0:

                    TimerTask tarefa = new TimerTask() {
                        @Override
                        public void run() {
                            System.out.println("Finalizado.");
                            timer.cancel();
                        }
                    };

                    System.out.println("Finalizando o sistema...");
                    timer.schedule(tarefa, 3000);

                    executando = false;

                    break;

                default:
                    System.out.println("Opção inválida.");
                    System.out.println(".");
                    System.out.println(".");
            }
        }

        sc.close();
    }
}
