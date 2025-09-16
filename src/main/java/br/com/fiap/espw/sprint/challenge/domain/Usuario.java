package br.com.fiap.espw.sprint.challenge.domain;

import br.com.fiap.espw.sprint.challenge.domain.vo.Email_usuario;
import jakarta.persistence.*;
import lombok.*;

import java.util.UUID;

@AllArgsConstructor
@NoArgsConstructor
@Getter
@Setter
@Entity
public class Usuario {
    @Id
    @GeneratedValue(strategy = GenerationType.UUID)
    private UUID id;

    private String nome;
    @Embedded
    private Email_usuario email;

    private String senha;
}
