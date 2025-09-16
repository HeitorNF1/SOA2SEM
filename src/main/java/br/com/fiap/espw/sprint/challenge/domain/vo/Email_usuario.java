package br.com.fiap.espw.sprint.challenge.domain.vo;


import jakarta.persistence.Column;
import jakarta.persistence.Embeddable;
import jakarta.validation.constraints.Email;
import jakarta.validation.constraints.NotBlank;
import lombok.NoArgsConstructor;

@Embeddable
@NoArgsConstructor
public class Email_usuario {
    @Email
    @NotBlank
    @Column(name = "email", nullable = false)
    private String value;

    public String getValue() {
        return value;
    }

    public void setValue(String value) {
        this.value = value;
    }
}

