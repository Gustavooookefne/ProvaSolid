package org.example.dto.Prato;

public record PratoResponse (
        long id,
        String nome,
        double preco,
        int estoque
){
}
