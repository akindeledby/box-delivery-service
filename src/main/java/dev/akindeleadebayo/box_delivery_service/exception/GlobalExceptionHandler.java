package dev.akindeleadebayo.box_delivery_service.exception;

import org.springframework.http.HttpStatus;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.ExceptionHandler;
import org.springframework.web.bind.annotation.RestControllerAdvice;

@RestControllerAdvice
public class GlobalExceptionHandler {

    @ExceptionHandler(BoxNotFoundException.class)
    public ResponseEntity<ErrorResponse> handleBoxNotFound(BoxNotFoundException ex) {
        return ResponseEntity.status(HttpStatus.NOT_FOUND)
                .body(new ErrorResponse(ex.getMessage(), 404));
    }

    @ExceptionHandler(InvalidBoxStateException.class)
    public ResponseEntity<ErrorResponse> handleInvalidState(InvalidBoxStateException ex) {
        return ResponseEntity.status(HttpStatus.BAD_REQUEST)
                .body(new ErrorResponse(ex.getMessage(), 400));
    }

    @ExceptionHandler(WeightLimitExceededException.class)
    public ResponseEntity<ErrorResponse> handleWeightExceeded(WeightLimitExceededException ex) {
        return ResponseEntity.status(HttpStatus.BAD_REQUEST)
                .body(new ErrorResponse(ex.getMessage(), 400));
    }

    @ExceptionHandler(ItemsListCannotBeEmpty.class)
    public ResponseEntity<ErrorResponse> ItemsListCannotBeEmpty(ItemsListCannotBeEmpty ex) {
        return ResponseEntity.status(HttpStatus.BAD_REQUEST)
                .body(new ErrorResponse(ex.getMessage(), 400));
    }

    @ExceptionHandler(ItemWeightCannotBeNull.class)
    public ResponseEntity<ErrorResponse> ItemWeightCannotBeNull(ItemWeightCannotBeNull ex) {
        return ResponseEntity.status(HttpStatus.BAD_REQUEST)
                .body(new ErrorResponse(ex.getMessage(), 400));
    }

    @ExceptionHandler(BatteryTooLowToLoadItems.class)
    public ResponseEntity<ErrorResponse> BatteryTooLowToLoadItems(BatteryTooLowToLoadItems ex) {
        return ResponseEntity.status(HttpStatus.BAD_REQUEST)
                .body(new ErrorResponse(ex.getMessage(), 400));
    }

    @ExceptionHandler(Exception.class)
    public ResponseEntity<ErrorResponse> handleGeneral(Exception ex) {
        return ResponseEntity.status(HttpStatus.INTERNAL_SERVER_ERROR)
                .body(new ErrorResponse("Something went wrong", 500));
    }
}


//package dev.akindeleadebayo.box_delivery.exception;
//
//import org.springframework.http.HttpStatus;
//import org.springframework.http.ResponseEntity;
//import org.springframework.web.bind.annotation.ExceptionHandler;
//import org.springframework.web.bind.annotation.RestControllerAdvice;
//
//@RestControllerAdvice
//public class GlobalExceptionHandler {
//
//    @ExceptionHandler(BoxNotFoundException.class)
//    public ResponseEntity<String> handleBoxNotFound(BoxNotFoundException ex) {
//        return ResponseEntity.status(HttpStatus.NOT_FOUND)
//                .body(ex.getMessage());
//    }
//
//    @ExceptionHandler(InvalidBoxStateException.class)
//    public ResponseEntity<String> handleInvalidState(InvalidBoxStateException ex) {
//        return ResponseEntity.status(HttpStatus.BAD_REQUEST)
//                .body(ex.getMessage());
//    }
//
//    @ExceptionHandler(WeightLimitExceededException.class)
//    public ResponseEntity<String> handleWeightExceeded(WeightLimitExceededException ex) {
//        return ResponseEntity.status(HttpStatus.BAD_REQUEST)
//                .body(ex.getMessage());
//    }
//
//    @ExceptionHandler(ItemsListCannotBeEmpty.class)
//    public ResponseEntity<String> ItemsListCannotBeEmpty(ItemsListCannotBeEmpty ex) {
//        return ResponseEntity.status(HttpStatus.BAD_REQUEST)
//                .body(ex.getMessage());
//    }
//
//    @ExceptionHandler(ItemWeightCannotBeNull.class)
//    public ResponseEntity<String> ItemWeightCannotBeNull(ItemWeightCannotBeNull ex) {
//        return ResponseEntity.status(HttpStatus.BAD_REQUEST)
//                .body(ex.getMessage());
//    }
//
//    @ExceptionHandler(BatteryTooLowToLoadItems.class)
//    public ResponseEntity<String> BatteryTooLowToLoadItems(BatteryTooLowToLoadItems ex) {
//        return ResponseEntity.status(HttpStatus.BAD_REQUEST)
//                .body(ex.getMessage());
//    }
//
//    @ExceptionHandler(Exception.class)
//    public ResponseEntity<String> handleGeneral(Exception ex) {
//        return ResponseEntity.status(HttpStatus.INTERNAL_SERVER_ERROR)
//                .body("Something went wrong");
//    }
//}