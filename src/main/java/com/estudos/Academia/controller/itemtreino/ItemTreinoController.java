// ItemTreinoController.java
package com.estudos.Academia.controller.itemtreino;

import com.estudos.Academia.dto.itemtreino.ItemTreinoRequestDto;
import com.estudos.Academia.dto.itemtreino.ItemTreinoResponseDto;
import com.estudos.Academia.service.itemtreino.ItemTreinoService;
import jakarta.validation.Valid;
import lombok.RequiredArgsConstructor;
import org.springframework.http.HttpStatus;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.*;

import java.util.List;

@RestController
@RequestMapping("/treinos/{idTreino}/itens")
@RequiredArgsConstructor
public class ItemTreinoController {

    private final ItemTreinoService itemTreinoService;

    @GetMapping
    public ResponseEntity<List<ItemTreinoResponseDto>> listarItensDoTreino(
            @PathVariable Long idTreino
    ) {
        return ResponseEntity.ok(itemTreinoService.listarItensDoTreino(idTreino));
    }

    @PostMapping
    public ResponseEntity<ItemTreinoResponseDto> adicionarItemAoTreino(
            @PathVariable Long idTreino,
            @RequestBody @Valid ItemTreinoRequestDto dto
    ) {
        ItemTreinoResponseDto item = itemTreinoService.adicionarItemAoTreino(idTreino, dto);

        return ResponseEntity.status(HttpStatus.CREATED).body(item);
    }

    @PutMapping("/{idItem}")
    public ResponseEntity<ItemTreinoResponseDto> atualizarItemDoTreino(
            @PathVariable Long idTreino,
            @PathVariable Long idItem,
            @RequestBody @Valid ItemTreinoRequestDto dto
    ) {
        ItemTreinoResponseDto item =
                itemTreinoService.atualizarItemDoTreino(idTreino, idItem, dto);

        return ResponseEntity.ok(item);
    }

    @DeleteMapping("/{idItem}")
    public ResponseEntity<Void> removerItemDoTreino(
            @PathVariable Long idTreino,
            @PathVariable Long idItem
    ) {
        itemTreinoService.removerItemDoTreino(idTreino, idItem);

        return ResponseEntity.noContent().build();
    }
}