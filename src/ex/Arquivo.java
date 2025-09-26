package ex;

public class Arquivo implements ElementoSistemaArquivos {
    protected String nome;
    protected int tamanhoEmKB;

    public Arquivo(String nome, int tamanhoEmKB) {
        this.nome = nome;
        this.tamanhoEmKB = tamanhoEmKB;
    }

    @Override
    public int getTamanhoEmKB() {
        return this.tamanhoEmKB;
    }
}