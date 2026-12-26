package exercicios.desafio5;

public class Usuario {
    protected String nome;
    protected String email;
    protected String senha;
    private boolean administrador;
    protected boolean logado = false;

    public Usuario(String nome, String email, String senha, boolean administrador) {
        this.nome = nome;
        this.email = email;
        this.senha = senha;
        this.administrador = administrador;
    }

    public boolean verificaDados(String nome, String email) {
        if (nome == null || nome.isEmpty() || email == null || email.isEmpty()) {
            System.out.println("\nNome ou Email inválidos, por favor digite os dados corretamente!");
            return false;
        }
        return true;
    }

    public void login(String nome, String email, String senhaAtual) {
        if (this.logado) {
            System.out.println("Já está logado!");
            return;
        }

        if (!verificaDados(nome, email)) {
            return;
        }

        if (!this.nome.equals(nome) || !this.email.equals(email) || !this.senha.equals(senhaAtual)) {
            System.out.println("Dados incorretos, favor verifique os dados cadastrados!");
            return;
        }

        this.logado = true;
        System.out.println("Login realizado com sucesso!");
    }

    public void logOff() {
        if (!this.logado) {
            System.out.println("Nenhum usuario foi logado.");
            return;
        }
        this.logado = false;
        System.out.println("Logoff realizado com sucesso!");
    }

    public void alterarDados(String novoNome, String novoEmail, String senhaAtual) {
        if (!this.logado) {
            System.out.println("Alteração de dados negado, nenhum usuário foi logado, faça login primeiro.");
            return;
        }

        if (!compararSenha(senhaAtual)) {
            return;
        }

        if (!verificaDados(novoNome, novoEmail)) {
            return;
        }

        this.nome = novoNome;
        this.email = novoEmail;
        System.out.println("Dados alterados com sucesso!");

    }

    public void consultarDados() {
        if (!this.logado) {
            System.out.println("Consulta de dados negado, nenhum usuário foi logado, faça login primeiro.");
            return;
        }

        System.out.println("\nDados Consultados com sucesso!");
        System.out.println("Nome: " + this.nome);
        System.out.println("Email: " + this.email);
    }

    public void alterarSenha(String senhaAtual, String novaSenha) {
        if (!this.logado) {
            System.out.println("Nenhum usuário foi logado, faça login primeiro.");
            return;
        }

        if (!verificaDados(senhaAtual, novaSenha)) {
            return;
        }

        if (!compararSenha(senhaAtual)) {
            return;
        }

        if (this.senha.equals(novaSenha)) {
            System.out.println("Senha nova não pode ser igual a antiga!");
            return;
        }

        this.senha = novaSenha;
        System.out.println("Senha alterada com sucesso!");
    }

    public boolean compararSenha(String senhaAtual) {
        if (!this.senha.equals(senhaAtual)) {
            System.out.println("Senha atual incorreta!");
            return false;
        }
        return true;
    }
}
