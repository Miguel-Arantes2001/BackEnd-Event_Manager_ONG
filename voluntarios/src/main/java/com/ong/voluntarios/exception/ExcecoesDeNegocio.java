package com.ong.voluntarios.exception;

/**
 * Exceções customizadas do domínio.
 */
public class ExcecoesDeNegocio {

    public static class RecursoNaoEncontradoException extends RuntimeException {
        public RecursoNaoEncontradoException(String mensagem) {
            super(mensagem);
        }
    }


    public static class TurnoSemVagasException extends RuntimeException {
        public TurnoSemVagasException(String mensagem) {
            super(mensagem);
        }
    }

    public static class InscricaoDuplicadaException extends RuntimeException {
        public InscricaoDuplicadaException(String mensagem) {
            super(mensagem);
        }
    }
}