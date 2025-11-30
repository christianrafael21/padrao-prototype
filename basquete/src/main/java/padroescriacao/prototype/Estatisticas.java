package padroescriacao.prototype;

public class Estatisticas implements Cloneable {
    private Integer pontos;
    private Integer rebotes;

    public Estatisticas(Integer pontos, Integer rebotes) {
        super();
        this.pontos = pontos;
        this.rebotes = rebotes;
    }

    public Integer getPontos() {
        return pontos;
    }

    public void setPontos(Integer pontos) {
        this.pontos = pontos;
    }

    public Integer getRebotes() {
        return rebotes;
    }

    public void setRebotes(Integer rebotes) {
        this.rebotes = rebotes;
    }

    @Override
    public Object clone() throws CloneNotSupportedException {
        return super.clone();
    }

    @Override
    public String toString() {
        return "Estatisticas{" +
                "pontos=" + pontos +
                ", rebotes=" + rebotes +
                '}';
    }
}
