import org.junit.jupiter.api.Test;
import java.time.LocalDate;
import static org.junit.jupiter.api.Assertions.assertEquals;

public class jogadoresTeste {

    @Test
    public void CalcularIdadeDoJogador1() {
        ServicoJogadores servicoJogadores = new ServicoJogadores();
        jogadores jogador = new jogadores();
        jogador.setNome("João Lucas");
        jogador.setPosicao("Atacante");
        jogador.setDataNascimento(LocalDate.of(2006, 2, 2));
        jogador.setNacionalidade("Brasileiro");
        jogador.setAltura(178);
        jogador.setPeso(75);

        int idadeDaAposentadoria= ServicoJogadores.CalcularIdadeDoJogador(jogador.getDataNascimento());
        assertEquals(18, idadeDaAposentadoria);
    }

    @Test
    public void CalcularAposentadoriaTempoJogador1() {
        ServicoJogadores servicoJogadores = new ServicoJogadores();
        jogadores jogador = new jogadores();
        jogador.setNome("João Lucas");
        jogador.setPosicao("Atacante");
        jogador.setDataNascimento(LocalDate.of(2006, 2, 2));
        jogador.setNacionalidade("Brasileiro");
        jogador.setAltura(178);
        jogador.setPeso(75);

        int tempoAteAposentadoria = ServicoJogadores.CalcularAposentadoriaTempo(jogador);
        assertEquals(17, tempoAteAposentadoria);
    }

    @Test
    public void CalcularIdadeDoJogador2() {
        jogadores jogador = new jogadores();
        jogador.setNome("Eduardo");
        jogador.setPosicao("Defesa");
        jogador.setDataNascimento(LocalDate.of(1990, 7, 4));
        jogador.setNacionalidade("Espanhol");
        jogador.setAltura(190);
        jogador.setPeso(83);

        int idadeDaAposentadoria= ServicoJogadores.CalcularIdadeDoJogador(jogador.getDataNascimento());
        assertEquals(34, idadeDaAposentadoria);;
    }

    @Test
    public void CalcularAposentadoriaTempoJogador2() {
        jogadores jogador = new jogadores();
        jogador.setNome("Eduardo");
        jogador.setPosicao("Defesa");
        jogador.setDataNascimento(LocalDate.of(1990, 7, 4));
        jogador.setNacionalidade("Espanhol");
        jogador.setAltura(190);
        jogador.setPeso(83);

        int tempoAteAposentadoria = ServicoJogadores.CalcularAposentadoriaTempo(jogador);
        assertEquals(6, tempoAteAposentadoria);
    }

    @Test
    public void CalcularIdadeDoJogador3() {
        jogadores jogador = new jogadores();
        jogador.setNome("Carlos");
        jogador.setPosicao("Meio-Campo");
        jogador.setDataNascimento(LocalDate.of(1988, 5, 10));
        jogador.setNacionalidade("Argentino");
        jogador.setAltura(192);
        jogador.setPeso(70);

        int idadeDaAposentadoria = ServicoJogadores.CalcularIdadeDoJogador(jogador.getDataNascimento());
        assertEquals(36, idadeDaAposentadoria);
    }

    @Test
    public void CalcularAposentadoriaTempoJogador3() {
        jogadores jogador = new jogadores();
        jogador.setNome("Carlos");
        jogador.setPosicao("Meio-Campo");
        jogador.setDataNascimento(LocalDate.of(1988, 5, 10));
        jogador.setNacionalidade("Argentino");
        jogador.setAltura(192);
        jogador.setPeso(70);

        int tempoAteAposentadoria = ServicoJogadores.CalcularAposentadoriaTempo(jogador);
        assertEquals(2, tempoAteAposentadoria);
    }

    @Test
    public void CalcularIdadeDoJogador4() {
        ServicoJogadores servicoJogadores = new ServicoJogadores();
        jogadores jogador = new jogadores();
        jogador.setNome("Gabriel Henrique");
        jogador.setPosicao("Defesa");
        jogador.setDataNascimento(LocalDate.of(1988, 5, 8));
        jogador.setNacionalidade("Português");
        jogador.setAltura(188);
        jogador.setPeso(89);

        int idadeDaAposentadoria= ServicoJogadores.CalcularIdadeDoJogador(jogador.getDataNascimento());
        assertEquals(36, idadeDaAposentadoria);
    }

    @Test
    public void CalcularAposentadoriaTempo4() {
        ServicoJogadores servicoJogadores = new ServicoJogadores();
        jogadores jogador = new jogadores();
        jogador.setNome("Gabriel Henrique");
        jogador.setPosicao("Defesa");
        jogador.setDataNascimento(LocalDate.of(1988, 5, 8));
        jogador.setNacionalidade("Português");
        jogador.setAltura(188);
        jogador.setPeso(89);

        int tempoAteAposentadoria = ServicoJogadores.CalcularAposentadoriaTempo(jogador);
        assertEquals(4, tempoAteAposentadoria);
    }

    @Test
    public void CalcularIdadeDoJogador5() {
        ServicoJogadores servicoJogadores = new ServicoJogadores();
        jogadores jogador = new jogadores();
        jogador.setNome("Renji Takashi");
        jogador.setPosicao("Meio-Campo");
        jogador.setDataNascimento(LocalDate.of(2001, 9, 22));
        jogador.setNacionalidade("Japonês");
        jogador.setAltura(201);
        jogador.setPeso(86);

        int idadeDaAposentadoria= ServicoJogadores.CalcularIdadeDoJogador(jogador.getDataNascimento());
        assertEquals(22, idadeDaAposentadoria);
    }

    @Test
    public void CalcularAposentadoriaTempoJogador5() {
        ServicoJogadores servicoJogadores = new ServicoJogadores();
        jogadores jogador = new jogadores();
        jogador.setNome("Renji Takashi");
        jogador.setPosicao("Meio-Campo");
        jogador.setDataNascimento(LocalDate.of(2001, 9, 22));
        jogador.setNacionalidade("Japonês");
        jogador.setAltura(201);
        jogador.setPeso(86);

        int tempoAteAposentadoria = ServicoJogadores.CalcularAposentadoriaTempo(jogador);
        assertEquals(16, tempoAteAposentadoria);
    }

}

