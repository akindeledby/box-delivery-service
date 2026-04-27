package dev.akindeleadebayo.box_delivery_service.exception;

public class BoxNotFoundException extends BoxServiceException {

    public BoxNotFoundException(String message) {
        super(message);
    }
}