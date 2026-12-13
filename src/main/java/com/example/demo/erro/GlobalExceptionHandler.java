package com.example.demo.erro;

import jakarta.servlet.http.HttpServletRequest;
import lombok.extern.slf4j.Slf4j;
import org.springframework.core.convert.ConversionFailedException;
import org.springframework.dao.DataIntegrityViolationException;
import org.springframework.http.HttpStatus;
import org.springframework.http.ResponseEntity;
import org.springframework.http.converter.HttpMessageNotReadableException;
import org.springframework.web.bind.MethodArgumentNotValidException;
import org.springframework.web.bind.annotation.ExceptionHandler;
import org.springframework.web.bind.annotation.RestControllerAdvice;
import org.springframework.web.method.annotation.MethodArgumentTypeMismatchException;
import org.springframework.web.servlet.resource.NoResourceFoundException;

import java.util.List;

/**
 * Transforma as exceções da aplicação em respostas HTTP com um JSON único
 * ({@link ApiErro}) e mensagens em português.
 */
@RestControllerAdvice
@Slf4j
public class GlobalExceptionHandler {

    @ExceptionHandler(RecursoNaoEncontradoException.class)
    public ResponseEntity<ApiErro> tratarNaoEncontrado(RecursoNaoEncontradoException ex, HttpServletRequest requisicao) {
        return resposta(HttpStatus.NOT_FOUND, ex.getMessage(), List.of(), requisicao);
    }

    /**
     * Recurso que não existe (ex.: o favicon.ico que o navegador pede sozinho)
     * é um 404 comum, não um erro do servidor — e não precisa encher o log.
     */
    @ExceptionHandler(NoResourceFoundException.class)
    public ResponseEntity<ApiErro> tratarRecursoInexistente(NoResourceFoundException ex, HttpServletRequest requisicao) {
        return resposta(HttpStatus.NOT_FOUND, "Recurso não encontrado.", List.of(), requisicao);
    }

    @ExceptionHandler(ConflitoException.class)
    public ResponseEntity<ApiErro> tratarConflito(ConflitoException ex, HttpServletRequest requisicao) {
        return resposta(HttpStatus.CONFLICT, ex.getMessage(), List.of(), requisicao);
    }

    @ExceptionHandler(DataIntegrityViolationException.class)
    public ResponseEntity<ApiErro> tratarViolacaoDoBanco(DataIntegrityViolationException ex, HttpServletRequest requisicao) {
        log.warn("Violação de integridade ao processar {}: {}", requisicao.getRequestURI(), ex.getMostSpecificCause().getMessage());
        return resposta(HttpStatus.CONFLICT,
                "Os dados enviados violam uma restrição do banco (provavelmente número repetido).",
                List.of(), requisicao);
    }

    @ExceptionHandler(MethodArgumentNotValidException.class)
    public ResponseEntity<ApiErro> tratarValidacao(MethodArgumentNotValidException ex, HttpServletRequest requisicao) {
        List<String> detalhes = ex.getBindingResult().getFieldErrors().stream()
                .map(erro -> erro.getField() + ": " + erro.getDefaultMessage())
                .toList();
        return resposta(HttpStatus.BAD_REQUEST, "Dados inválidos.", detalhes, requisicao);
    }

    @ExceptionHandler({MethodArgumentTypeMismatchException.class, ConversionFailedException.class, IllegalArgumentException.class})
    public ResponseEntity<ApiErro> tratarParametroInvalido(Exception ex, HttpServletRequest requisicao) {
        return resposta(HttpStatus.BAD_REQUEST, mensagemMaisEspecifica(ex), List.of(), requisicao);
    }

    @ExceptionHandler(HttpMessageNotReadableException.class)
    public ResponseEntity<ApiErro> tratarCorpoInvalido(HttpMessageNotReadableException ex, HttpServletRequest requisicao) {
        return resposta(HttpStatus.BAD_REQUEST,
                "Corpo da requisição inválido: " + mensagemMaisEspecifica(ex), List.of(), requisicao);
    }

    @ExceptionHandler(Exception.class)
    public ResponseEntity<ApiErro> tratarErroInesperado(Exception ex, HttpServletRequest requisicao) {
        log.error("Erro inesperado ao processar {}", requisicao.getRequestURI(), ex);
        return resposta(HttpStatus.INTERNAL_SERVER_ERROR, "Erro inesperado no servidor.", List.of(), requisicao);
    }

    private ResponseEntity<ApiErro> resposta(HttpStatus status, String mensagem, List<String> detalhes,
                                             HttpServletRequest requisicao) {
        ApiErro erro = ApiErro.de(status.value(), mensagem, requisicao.getRequestURI(), detalhes);
        return ResponseEntity.status(status).body(erro);
    }

    /**
     * Desce na cadeia de causas para achar a mensagem mais útil
     * (por exemplo, "Elemento inválido: 'xyz'. Valores aceitos: ...").
     */
    private String mensagemMaisEspecifica(Throwable ex) {
        String mensagem = ex.getMessage();
        for (Throwable causa = ex.getCause(); causa != null; causa = causa.getCause()) {
            if (causa.getMessage() != null && !causa.getMessage().isBlank()) {
                mensagem = causa.getMessage();
            }
        }
        return (mensagem == null || mensagem.isBlank()) ? "Requisição inválida." : mensagem;
    }
}
