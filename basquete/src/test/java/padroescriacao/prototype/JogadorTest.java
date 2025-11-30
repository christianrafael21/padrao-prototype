package padroescriacao.prototype;

import org.junit.jupiter.api.Test;

import static org.junit.jupiter.api.Assertions.*;

class JogadorTest {

    @Test
    void testClone() throws CloneNotSupportedException {
        Jogador jogador = new Jogador(23, "Jogador Original", new Estatisticas(25, 10), "Armador");

        Jogador jogadorClone = jogador.clone();
        jogadorClone.setNumero(10);
        jogadorClone.setNome("Jogador Clonado");
        jogadorClone.getEstatisticas().setPontos(30);

        assertEquals("Jogador{numero=23, nome='Jogador Original', estatisticas=Estatisticas{pontos=25, rebotes=10}, posicao='Armador'}", jogador.toString());
        assertEquals("Jogador{numero=10, nome='Jogador Clonado', estatisticas=Estatisticas{pontos=30, rebotes=10}, posicao='Armador'}", jogadorClone.toString());
    }
}
