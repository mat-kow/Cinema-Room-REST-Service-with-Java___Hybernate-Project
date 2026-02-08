package cinema;

import cinema.model.Seat;
import cinema.model.CinemaInfo;
import cinema.request.PurchaseReq;
import cinema.request.ReturnReq;
import cinema.response.ErrorResponse;
import cinema.response.PurchaseResponse;
import cinema.response.SuccessReturn;
import cinema.response.SuccessfulResponse;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.*;

import java.util.Map;
import java.util.UUID;

@RestController
public class MainController {

    private final CinemaService cinemaService;

    public MainController(CinemaService cinemaService) {
        this.cinemaService = cinemaService;
    }

    @GetMapping("/seats")
    public CinemaInfo getSeats() {
        return cinemaService.getCinemaInfo();
    }

    @PostMapping("/purchase")
    public ResponseEntity<? extends PurchaseResponse> purchase(@RequestBody PurchaseReq req) {
        int row = req.getRow();
        int column = req.getColumn();
        if (!cinemaService.seatExists(row, column))
            return ResponseEntity
                    .badRequest()
                    .body(new ErrorResponse("The number of a row or a column is out of bounds!"));
        if (cinemaService.isAvailable(row, column)) {
            String token = UUID.randomUUID().toString();
            Seat seat = cinemaService.purchase(row, column, token);
            return ResponseEntity.ok(new SuccessfulResponse(seat, token));
        }
        return ResponseEntity
                .badRequest()
                .body(new ErrorResponse("The ticket has been already purchased!"));
    }

    @PostMapping("/return")
    public ResponseEntity<? extends PurchaseResponse> returnTicket(@RequestBody ReturnReq req) {
        System.out.println(req.getToken());
        Seat seat = cinemaService.makeSeatAvailable(req.getToken());
        if (seat != null) {
            return ResponseEntity.ok(new SuccessReturn(seat));
        }

        return ResponseEntity
                .badRequest()
                .body(new ErrorResponse("Wrong token!"));
    }

    @GetMapping("/stats")
    public ResponseEntity<? extends PurchaseResponse> stats(@RequestParam(required = false) String password) {

        if ("super_secret".equals(password)) {
            return ResponseEntity.ok(cinemaService.getStats());
        }
        return ResponseEntity.status(401).body(new ErrorResponse("The password is wrong!"));
    }


}

