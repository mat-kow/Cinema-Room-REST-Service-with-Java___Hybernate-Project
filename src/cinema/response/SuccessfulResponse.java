package cinema.response;

import cinema.model.Seat;

public class SuccessfulResponse implements PurchaseResponse {
    private Seat ticket;
    private String token;

    public SuccessfulResponse(Seat ticket, String token) {
        this.ticket = ticket;
        this.token = token;
    }

    public Seat getTicket() {
        return ticket;
    }

    public void setTicket(Seat ticket) {
        this.ticket = ticket;
    }

    public String getToken() {
        return token;
    }

    public void setToken(String token) {
        this.token = token;
    }
}
