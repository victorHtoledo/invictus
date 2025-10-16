package com.invictus.api.model;

import jakarta.persistence.*;
import jakarta.validation.constraints.Email;
import jakarta.validation.constraints.NotBlank;
import lombok.Data;
import lombok.NoArgsConstructor;
import lombok.AllArgsConstructor;

import java.time.LocalDateTime;

@Entity
@Table(name = "contatos")
@Data
@NoArgsConstructor
@AllArgsConstructor
public class Contato {
    
    @Id
    @GeneratedValue(strategy = GenerationType.IDENTITY)
    private Long id;
    
    @NotBlank(message = "Nome é obrigatório")
    @Column(nullable = false, length = 100)
    private String nome;
    
    @Email(message = "Email deve ser válido")
    @NotBlank(message = "Email é obrigatório")
    @Column(nullable = false, length = 150)
    private String email;
    
    @Column(length = 15)
    private String telefone;
    
    @NotBlank(message = "Mensagem é obrigatória")
    @Column(nullable = false, columnDefinition = "TEXT")
    private String mensagem;
    
    @Column(name = "data_envio")
    private LocalDateTime dataEnvio;
    
    @Column(name = "respondido")
    private Boolean respondido = false;
    
    @PrePersist
    protected void onCreate() {
        dataEnvio = LocalDateTime.now();
    }
}