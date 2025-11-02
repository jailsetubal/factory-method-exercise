package br.com.lanche;

public class Main {
    public static void main(String[] args) {

        PessoaFactory pessoaFactory = new PessoaFactory();

        Pessoa pessoa1 = pessoaFactory.criarPessoa("Jefté", 34);
        Pessoa pessoa2 = pessoaFactory.criarPessoa("Jefté", 34);
        Pessoa pessoa3 = pessoaFactory.criarPessoa("Jefté", 34);
        Pessoa pessoa4 = pessoaFactory.criarPessoa("Jefté", 34);

        System.out.println(pessoa1);
        System.out.println(pessoa2);
        System.out.println(pessoa3);
        System.out.println(pessoa4);

    }
}