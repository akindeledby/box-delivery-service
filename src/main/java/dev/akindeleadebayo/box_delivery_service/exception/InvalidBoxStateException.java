package dev.akindeleadebayo.box_delivery_service.exception;

public class InvalidBoxStateException extends BoxServiceException {

    public InvalidBoxStateException(String message) {
        super(message);
    }
}