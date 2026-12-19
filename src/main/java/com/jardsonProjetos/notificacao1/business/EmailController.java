package com.jardsonProjetos.notificacao1.business;

import com.jardsonProjetos.notificacao1.business.dto.Tarefa1DTO;
import lombok.RequiredArgsConstructor;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.PostMapping;
import org.springframework.web.bind.annotation.RequestBody;
import org.springframework.web.bind.annotation.RequestMapping;
import org.springframework.web.bind.annotation.RestController;

@RestController
@RequiredArgsConstructor
@RequestMapping("/email")
public class EmailController {

    private final EmailService emailService;

    @PostMapping
    public ResponseEntity<Void> enviarEmail(@RequestBody Tarefa1DTO dto){
        emailService.enviaEmail(dto);
        return ResponseEntity.ok().build();
    }



}
