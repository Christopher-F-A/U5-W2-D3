package christopherfa.U5_W2_D3.payloads;

import jakarta.validation.constraints.Email;
import jakarta.validation.constraints.NotEmpty;
import lombok.*;

@Getter
@Setter
@AllArgsConstructor
public class NewAuthorPayload {
    @NotEmpty(message = "Il nome è obbligatorio")
    private String nome;

    @NotEmpty(message = "Il cognome è obbligatorio")
    private String cognome;

    @Email(message = "L'email inserita non è valida")
    @NotEmpty(message = "L'email è obbligatoria")
    private String email;

    @NotEmpty(message = "La data di nascita è obbligatoria")
    private String dataDiNascita;
}