package com.itb.tcc.mif3an.pizzariamodelo.model.entity;


import jakarta.persistence.*;
import lombok.*;



@EqualsAndHashCode(callSuper = true)
@Entity
@DiscriminatorValue("CLIENTE")
@Getter
@Setter
@NoArgsConstructor
@AllArgsConstructor
public class Cliente extends Usuario {


    @Column(nullable = true, length = 10)
    private String numeroPontos;


}
