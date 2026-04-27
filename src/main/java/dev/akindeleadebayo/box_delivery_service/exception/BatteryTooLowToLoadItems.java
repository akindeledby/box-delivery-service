package dev.akindeleadebayo.box_delivery_service.exception;

public class BatteryTooLowToLoadItems extends BoxServiceException {

    public BatteryTooLowToLoadItems(String message) {
        super(message);
    }
}