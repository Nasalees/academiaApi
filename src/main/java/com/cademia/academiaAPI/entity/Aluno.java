package com.cademia.academiaAPI.entity;

import com.cademia.academiaAPI.entity.enums.AtivoDesativo;
import com.cademia.academiaAPI.entity.enums.Plano;
import jakarta.persistence.*;
import lombok.*;
import org.hibernate.annotations.UuidGenerator;

import java.time.LocalDate;


@Data
@Builder
@AllArgsConstructor
@NoArgsConstructor
@ToString


@Entity
public class Aluno {

    @Id
    @GeneratedValue
    @UuidGenerator
    private String id;

    private String nome;
    private LocalDate dataNascimento; //Idade minina 16 anos
    private String cep; //CEP precisa ser valido
    private String cpf;


    //Originalmente o JPA faz com que os ENUMs sejam guardado no banco de dados de forma ORDINAL.
    //Isso significa que ele vai guarda valores númericos com base na posição daquele ENUM. Se eu tenho 3 ENUMs declarados. por exemplo:
    //BASIC("Basico") = 0
    //PLUS("Plus") = 1
    //PRO("Pro") = 2
    //O que será salvo no banco de dados, será o valor númerico disso. Para que isso não acontece é necessário você colocar o @Enumerated(EnumType.STRING).
    //Você deixa explicito que o que será salvo é uma String.
    @Enumerated(EnumType.STRING)
    private Plano plano;

    @Enumerated(EnumType.STRING)
    private AtivoDesativo ativo;

}
