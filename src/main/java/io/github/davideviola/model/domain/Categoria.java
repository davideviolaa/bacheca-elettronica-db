package io.github.davideviola.model.domain;

public class Categoria {

    private String nomeCategoria;
    private String categoriaPadre;

    public Categoria() {
    }

    public Categoria(String nomeCategoria, String categoriaPadre) {
        this.nomeCategoria = nomeCategoria;
        this.categoriaPadre = categoriaPadre;
    }

    public String getNomeCategoria() {
        return nomeCategoria;
    }

    public void setNomeCategoria(String nomeCategoria) {
        this.nomeCategoria = nomeCategoria;
    }

    public String getCategoriaPadre() {
        return categoriaPadre;
    }

    public void setCategoriaPadre(String categoriaPadre) {
        this.categoriaPadre = categoriaPadre;
    }
}