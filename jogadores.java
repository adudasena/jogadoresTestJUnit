import java.time.LocalDate;

public class jogadores {

    private String nome;
    private String posicao;
    private LocalDate dataDeNascimento;
    private String nacionalidade;
    private int altura;
    private int peso;

    public jogadores(String nome, String posicao, LocalDate dataDeNascimento,
                     String nacionalidade, int altura, int peso) {
        this.nome = nome;
        this.posicao = posicao;
        this.dataDeNascimento = dataDeNascimento;
        this.nacionalidade = nacionalidade;
        this.altura = altura;
        this.peso = peso;
    }

    public jogadores() {}

    public String getNome() {
        return nome;
    }

    public String getPosicao() {
        return posicao;
    }

    public LocalDate getDataNascimento() {
        return dataDeNascimento;
    }

    public String getNacionalidade() {
        return nacionalidade;
    }

    public int getAltura() {
        return altura;
    }

    public int getPeso() {
        return peso;
    }

    public void setNome(String nome) {
        this.nome = nome;
    }

    public void setPosicao(String posicao) {
        this.posicao = posicao;
    }

    public void setDataNascimento(LocalDate dataNascimento) {
        this.dataDeNascimento = dataNascimento;
    }

    public void setNacionalidade(String nacionalidade) {
        this.nacionalidade = nacionalidade;
    }

    public void setAltura(int altura) {
        this.altura = altura;
    }

    public void setPeso(int peso) {
        this.peso = peso;
    }

    public void mostrarInformacoesJogador() {
        System.out.println("Nome: " + nome);
        System.out.println("Posição: " + posicao);
        System.out.println("Data de Nascimento: " + dataDeNascimento);
        System.out.println("Nacionalidade: " + nacionalidade);
        System.out.println("Altura: " + altura);
        System.out.println("Peso: " + peso + " kg");
    }
}

