package com.invictus.api.dto;

import com.invictus.api.model.PlanoEnum;
import jakarta.validation.constraints.Email;
import jakarta.validation.constraints.NotBlank;
import lombok.Data;

@Data
public class RegisterRequest {
    
    @NotBlank(message = "Nome é obrigatório")
    private String nome;
    
    @Email(message = "Email deve ser válido")
    @NotBlank(message = "Email é obrigatório")
    private String email;
    
    private String telefone;
    
    @NotBlank(message = "Senha é obrigatória")
    private String senha;
    
    private PlanoEnum plano;
}