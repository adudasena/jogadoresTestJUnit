import java.time.LocalDate;
import java.time.Period;

public class ServicoJogadores {

    public static void imprimirDados(jogadores jogador) {
        System.out.println("Nome: " + jogador.getNome());
        System.out.println("Posição: " + jogador.getPosicao());
        System.out.println("Data de Nascimento: " + jogador.getDataNascimento());
        System.out.println("Nacionalidade: " + jogador.getNacionalidade());
        System.out.println("Altura: " + jogador.getAltura() + " cm");
        System.out.println("Peso: " + jogador.getPeso() + " kg");
    }

    public static int CalcularIdadeDoJogador(LocalDate dataNascimento) {
        LocalDate hoje = LocalDate.now();
        if (dataNascimento == null) {
            throw new IllegalArgumentException("Data de nascimento não pode ser nula");
        }
        return Period.between(dataNascimento, hoje).getYears();
    }

    public static int CalcularAposentadoriaTempo(jogadores jogador) {
        int idade = CalcularIdadeDoJogador(jogador.getDataNascimento());
        int idadeDaAposentadoria = 0;

        switch (jogador.getPosicao().toLowerCase()) {
            case "defesa":
                idadeDaAposentadoria = 40;
                break;
            case "meio-campo":
                idadeDaAposentadoria = 38;
                break;
            case "atacante":
                idadeDaAposentadoria = 35;
                break;
            default:
                throw new IllegalArgumentException("Posição desconhecida");
        }

        return Math.max(idadeDaAposentadoria - idade, 0);
    }
}


