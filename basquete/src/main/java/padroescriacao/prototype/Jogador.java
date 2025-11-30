package padroescriacao.prototype;

public class Jogador implements Cloneable {
    private int numero;
    private String nome;
    private Estatisticas estatisticas;
    private String posicao;

    public Jogador(int numero, String nome, Estatisticas estatisticas, String posicao) {
        this.numero = numero;
        this.nome = nome;
        this.estatisticas = estatisticas;
        this.posicao = posicao;
    }

    public int getNumero() {
        return numero;
    }

    public void setNumero(int numero) {
        this.numero = numero;
    }

    public String getNome() {
        return nome;
    }

    public void setNome(String nome) {
        this.nome = nome;
    }

    public Estatisticas getEstatisticas() {
        return estatisticas;
    }

    public void setEstatisticas(Estatisticas estatisticas) {
        this.estatisticas = estatisticas;
    }

    public String getPosicao() {
        return posicao;
    }

    public void setPosicao(String posicao) {
        this.posicao = posicao;
    }

    @Override
    public Jogador clone() throws CloneNotSupportedException {
        Jogador jogadorClone = (Jogador) super.clone();
        jogadorClone.estatisticas = (Estatisticas) jogadorClone.estatisticas.clone();
        return jogadorClone;
    }

    @Override
    public String toString() {
        return "Jogador{" +
                "numero=" + numero +
                ", nome='" + nome + '\'' +
                ", estatisticas=" + estatisticas +
                ", posicao='" + posicao + '\'' +
                '}';
    }
}
