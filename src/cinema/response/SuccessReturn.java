package cinema.response;

import cinema.model.Seat;

public class SuccessReturn implements PurchaseResponse {
    private Seat ticket;

    public Seat getTicket() {
        return ticket;
    }

    public void setTicket(Seat ticket) {
        this.ticket = ticket;
    }

    public SuccessReturn(Seat ticket) {
        this.ticket = ticket;
    }
}
