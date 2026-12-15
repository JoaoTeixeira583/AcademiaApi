package com.estudos.Academia.service.ia;

import com.estudos.Academia.database.model.exercicio.Exercicio;
import com.estudos.Academia.database.repository.exercicio.ExercicioRepository;
import org.springframework.ai.chat.client.ChatClient;
import org.springframework.stereotype.Service;

import java.util.Arrays;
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

        // seleciona os exercícios correspondentes
        List<Exercicio> exerciciosEncontrados  =  listaExercicio.stream()
                .filter(exercicio ->
                        // pq os split transforma em arrays de palavras
                        // converte esse array em um fluxo que pode ser usado em anyMatch
                        Arrays.stream(exercicio.getNome().toLowerCase().split(" "))
                                // para excluir certa palavras
                                .filter(palavra -> !List.of("com","de","da","do","para").contains(palavra))
                                .anyMatch(palavra -> pergunta.toLowerCase().contains(palavra))
                )
                .toList();

        String perguntaNormalizada = pergunta.toLowerCase();

        // ver a pergunta geral
        boolean perguntaGeral = List.of(
                "quais exercícios",
                "todos os exercícios",
                "exercícios cadastrados"
        ).stream().anyMatch(perguntaNormalizada::contains);

        List<Exercicio> exerciciosCatalogo =
                // se for pergunta geral coloca listaExercicio
                // se for pergunta especifica coloca listaExerciciosNomes
                perguntaGeral ? listaExercicio : exerciciosEncontrados;

        // verificar se a pergunta e específica e nenhum exercicio foi encontrado
        if(!perguntaGeral && exerciciosCatalogo.isEmpty()){
            return "Não encontrei esse exercício no catálogo.";
        }

        String catalogoExercicios = montarCatalogo(exerciciosCatalogo);

        // montar uma solicitação para a ia local
        // começar montar a solicitação
          String repostasBruta  = chatClient.prompt()
                  // da instruções gerais para a IA
                  .system("Responda em português do Brasil, de forma clara e concisa, em até cinco frases e em um único parágrafo. Use somente texto simples, sem títulos, listas, numeração ou Markdown. " +
                          "Use o catálogo fornecido como única fonte sobre os exercícios. " +
                          "Não acrescente músculos, benefícios, técnicas ou outras informações que não estejam nos campos cadastrados. " +
                          "Se o catálogo informar apenas um grupo muscular, mencione somente esse grupo; não tente deduzir músculos específicos. " +
                          "Se o exercício perguntado não estiver no catálogo, diga claramente que não está cadastrado. " +
                          "Se não houver informação suficiente no catálogo, diga isso. Não dê recomendações para tratar lesões ou condições médicas.\n" +
                          "\n" +
                          "Catálogo de exercícios:" + catalogoExercicios)
                  // a duvida da pessoa digitada
                  .user(pergunta)
                  // envia a solicitação ao modelo e guarda e reposta
                  .call()
                  // pega o texto da reposta e manda para o usuario
                  .content();
          return formatarResposta(repostasBruta);
    }

    // para montar um catologo
    private String montarCatalogo(List<Exercicio> exerciciosCatalogo){
        if(exerciciosCatalogo.isEmpty()){
           return "Não há exercícios cadastrados.";
        }

        return exerciciosCatalogo.stream()
                .map(exercicio ->
                        "Nome: " + exercicio.getNome()
                                + " | Descrição: " + exercicio.getDescricao()
                                + " | Grupo Muscular: " + exercicio.getGrupoMuscular())
                .collect(Collectors.joining("\n---\n"));
    }

    // formatar o texto repostas da ia
    private String formatarResposta(String reposta){
        // ve se a resposta esta null
        if(reposta == null || reposta.isBlank()){
            return "Não foi possível gerar uma reposta";
        }

        // formatar a reposta
        return reposta
                .replace("\r", " ")
                .replace("\n", " ")
                // remover os asteriscos
                .replace("*", "")
                // para reduzir espaços repetidos
                .replaceAll("\\s+", " ")
                .trim();

    }
}
