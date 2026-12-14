//Ishita
package threading;

import model.Booking;
import model.User;
import model.*;
import java.time.temporal.ChronoUnit;
import service.EarningsService;

import java.util.List;

public class EarningsTask implements Runnable {

    private EarningsService earningsService;
    private User lender;
    private List<Booking> bookings;

    public EarningsTask(EarningsService earningsService,
                        User lender,
                        List<Booking> bookings) {

        this.earningsService = earningsService;
        this.lender = lender;
        this.bookings = bookings;
    }

    @Override
    public void run() {

        System.out.println(
                Thread.currentThread().getName()
                        + " is generating earnings report..."
        );

        earningsService.printEarningsReport(lender, bookings);
    }
    public double calculateTotalEarnings(User lender, List<Booking> bookings) {

        double totalEarnings = 0;

        for (Booking booking : bookings) {

            Resource resource = booking.getResource();

            if (resource != null
                    && resource.getOwnerId() == lender.getUserId()
                    && "PAID".equalsIgnoreCase(resource.getBorrowingType())
                    && booking.getStatus() == BookingStatus.RETURNED
                    && booking.getReturnDate() != null) {

                long days = ChronoUnit.DAYS.between(
                        booking.getBorrowDate(),
                        booking.getReturnDate()
                );

                if (days < 1) {
                    days = 1;
                }

                totalEarnings += resource.getPricePerDay() * days;
            }
        }

        return totalEarnings;
    }
}
