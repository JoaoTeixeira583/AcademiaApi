package com.estudos.Academia.service.ia;

import com.estudos.Academia.database.model.exercicio.Exercicio;
import com.estudos.Academia.database.repository.exercicio.ExercicioRepository;
import org.springframework.ai.chat.client.ChatClient;
import org.springframework.stereotype.Service;

import java.util.List;
import java.util.stream.Collectors;

@Service
public class AssistenteIaService {

    private final ChatClient chatClient;
    private final ExercicioRepository exercicioRepository;


    public AssistenteIaService(ChatClient.Builder chatClientBuilder,
                               ExercicioRepository exercicioRepository
                               ){
        this.chatClient = chatClientBuilder.build();
        this.exercicioRepository = exercicioRepository;
    }

    public String responderDuvida(String pergunta){
        List<Exercicio> listaExercicio = exercicioRepository.findAll();

        String catalogoExercicios = listaExercicio.isEmpty()
                ? "Nenhum exercício encontrado."
                : listaExercicio.stream()
                .map(exercicio -> "Nome: " + exercicio.getNome()
                        + " | Descrição: " + exercicio.getDescricao()
                        + " | Grupo Muscular: " + exercicio.getGrupoMuscular())
                // transformar o map em string
                .collect(Collectors.joining("\n---\n"));


        // montar uma solicitação para a ia local
        // começar montar a solicitação
          return chatClient.prompt()
                  // da instruções gerais para a IA
                  .system("Responda em português do Brasil, de forma clara e concisa, em até cinco frases e em um único parágrafo. " +
                          "Use texto simples, sem títulos, listas, numeração, asteriscos ou Markdown. Para responder sobre exercícios, baseie-se exclusivamente no catálogo abaixo. " +
                          "Não invente exercícios nem informações. Se o exercício perguntado não estiver no catálogo, diga que ele não está cadastrado. " +
                          "Não dê recomendações para tratar lesões ou condições médicas. Se não tiver certeza, informe isso. " +
                          "Catálogo de exercícios:\n" + catalogoExercicios)
                  // a duvida da pessoa digitada
                  .user(pergunta)
                  // envia a solicitação ao modelo e guarda e reposta
                  .call()
                  // pega o texto da reposta e manda para o usuario
                  .content();
    }
}
