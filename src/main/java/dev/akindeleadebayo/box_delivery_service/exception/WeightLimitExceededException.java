package dev.akindeleadebayo.box_delivery_service.exception;

public class WeightLimitExceededException extends BoxServiceException {

    public WeightLimitExceededException(String message) {
        super(message);
    }
}