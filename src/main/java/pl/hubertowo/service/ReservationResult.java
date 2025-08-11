package pl.hubertowo.service;

public class ReservationResult {
    private final boolean success;
    private final String message;
    private final int reservationId;

    public boolean isSuccess() {
        return success;
    }

    public String getMessage() {
        return message;
    }

    public int getReservationId() {
        return reservationId;
    }

    public ReservationResult(boolean success, String message,int reservationId) {
        this.success = success;
        this.message = message;
        this.reservationId = reservationId;
    }

    @Override
    public String toString() {
        return "ReservationResult{" +
                "success=" + success +
                ", message='" + message + '\'' +
                ", reservationId=" + reservationId +
                '}';
    }
}
