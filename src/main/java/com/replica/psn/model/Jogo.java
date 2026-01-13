package com.replica.psn.model;

import lombok.Data;

@Data
public class Jogo {
    private Long id;
    private String title;
    private String description;
    private String image;
    private Double price;
    private String categoria;

    public Jogo(Long id, String title, String description,String image ,Double price, String categoria){
        this.id = id;
        this.title = title;
        this.description = description;
        this.image = image;
        this.price = price;
        this.categoria = categoria;
    }
}
