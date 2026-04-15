package christopherfa.U5_W2_D3.payloads;

import lombok.AllArgsConstructor;
import lombok.Getter;
import lombok.Setter;

@Getter
@Setter
@AllArgsConstructor
public class NewAuthorPayload {
    private String nome;
    private String cognome;
    private String email;
    private String dataDiNascita;
}