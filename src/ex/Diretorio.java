package ex;

import java.util.ArrayList;
import java.util.List;

public class Diretorio implements ElementoSistemaArquivos {
    private String nome;

    private final List<ElementoSistemaArquivos> elementos = new ArrayList<>();

    public void adicionar(ElementoSistemaArquivos elemento) {
        elementos.add(elemento);
    }

    public void remover(ElementoSistemaArquivos elemento) {
        elementos.remove(elemento);
    }

    @Override
    public int getTamanhoEmKB() {
        int tamanhoTotal = 0;
        for (ElementoSistemaArquivos elemento : elementos) {
            tamanhoTotal += elemento.getTamanhoEmKB();
        }
        return tamanhoTotal;
    }

    public String getNome() {
        return nome;
    }

    public void setNome(String nome) {
        this.nome = nome;
    }

    public List<ElementoSistemaArquivos> getElementos() {
        return elementos;
    }
}