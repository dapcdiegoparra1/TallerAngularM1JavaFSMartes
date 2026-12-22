package co.huellaamiga.api.error;

import org.springframework.http.HttpStatus;
import org.springframework.web.bind.annotation.ExceptionHandler;
import org.springframework.web.bind.annotation.ResponseStatus;
import org.springframework.web.bind.annotation.RestControllerAdvice;

@RestControllerAdvice
public class ManejadorErrores {

    @ExceptionHandler(NoEncontradoException.class)
    @ResponseStatus(HttpStatus.NOT_FOUND)
    public ErrorRespuesta manejarNoEncontrado(NoEncontradoException ex) {
        return new ErrorRespuesta(ex.getMessage());
    }

    @ExceptionHandler(DatosInvalidosException.class)
    @ResponseStatus(HttpStatus.BAD_REQUEST)
    public ErrorRespuesta manejarDatosInvalidos(DatosInvalidosException ex) {
        return new ErrorRespuesta(ex.getMessage());
    }

    @ExceptionHandler(NoAutorizadoException.class)
    @ResponseStatus(HttpStatus.UNAUTHORIZED)
    public ErrorRespuesta manejarNoAutorizado(NoAutorizadoException ex) {
        return new ErrorRespuesta(ex.getMessage());
    }

    @ExceptionHandler(AccesoDenegadoException.class)
    @ResponseStatus(HttpStatus.FORBIDDEN)
    public ErrorRespuesta manejarAccesoDenegado(AccesoDenegadoException ex) {
        return new ErrorRespuesta(ex.getMessage());
    }
}