public class Pessoa {
    String nome;
    int idade;

    Pessoa(String nome, int idade) {
        this.nome = nome;
        this.idade = idade;
    }

    void fazerAnivo() {
        idade++;
    }

    void apresenta() {
        System.out.println("Nome: " + nome + ", Idade: " + idade);
    }

    public static void main(String[] args) {
        Pessoa p = new Pessoa("Allan", 17);
        p.apresenta();
        p.fazerAniv();
        p.apresenta();
    }
}
