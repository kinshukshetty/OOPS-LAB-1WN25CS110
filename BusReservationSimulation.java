public class BusReservationSimulation {

    static class BusReservation {
        private final String busNumber;
        private final String seatNumber;
        private boolean isBooked;
        private String bookedBy;

        public BusReservation(String busNumber, String seatNumber) {
            this.busNumber = busNumber;
            this.seatNumber = seatNumber;
            this.isBooked = false;
            this.bookedBy = null;
        }

        public String getSeatNumber() {
            return seatNumber;
        }

        public synchronized boolean isSeatBooked() {
            return isBooked;
        }

        public synchronized String getBookedBy() {
            return bookedBy;
        }

        public void resetSeat() {
            this.isBooked = false;
            this.bookedBy = null;
        }

        public boolean bookSeatUnsafe(String customerName) {
            if (!isBooked) {
                try {
                    Thread.sleep(50);
                } catch (InterruptedException e) {
                    Thread.currentThread().interrupt();
                }
                isBooked = true;
                bookedBy = customerName;
                System.out.println("[UNSAFE] " + customerName + " booked seat " + seatNumber + " on bus " + busNumber);
                return true;
            } else {
                System.out.println("[UNSAFE] " + customerName + " could NOT book seat " + seatNumber + " (already booked by " + bookedBy + ")");
                return false;
            }
        }

        public synchronized boolean bookSeatSafe(String customerName) {
            if (!isBooked) {
                try {
                    Thread.sleep(50);
                } catch (InterruptedException e) {
                    Thread.currentThread().interrupt();
                }
                isBooked = true;
                bookedBy = customerName;
                System.out.println("[SAFE]   " + customerName + " booked seat " + seatNumber + " on bus " + busNumber);
                return true;
            } else {
                System.out.println("[SAFE]   " + customerName + " could NOT book seat " + seatNumber + " (already booked by " + bookedBy + ")");
                return false;
            }
        }
    }

    static class CustomerBookingTask implements Runnable {
        private final BusReservation reservation;
        private final String customerName;
        private final boolean useSynchronization;

        public CustomerBookingTask(BusReservation reservation, String customerName, boolean useSynchronization) {
            this.reservation = reservation;
            this.customerName = customerName;
            this.useSynchronization = useSynchronization;
        }

        @Override
        public void run() {
            if (useSynchronization) {
                reservation.bookSeatSafe(customerName);
            } else {
                reservation.bookSeatUnsafe(customerName);
            }
        }
    }

    public static void main(String[] args) throws InterruptedException {
        String[] customers = {"Aarav", "Priya", "Rohan"};

        System.out.println("=== 1. WITHOUT SYNCHRONIZATION (Race Condition Demo) ===");
        BusReservation seatA1 = new BusReservation("KA-01-AB-1234", "A1");
        runConcurrentBookings(seatA1, customers, false);
        System.out.println("Final state -> Booked: " + seatA1.isSeatBooked() + ", Owner: " + seatA1.getBookedBy() + "\n");

        System.out.println("=== 2. WITH SYNCHRONIZATION (Thread-Safe Demo) ===");
        seatA1.resetSeat();
        runConcurrentBookings(seatA1, customers, true);
        System.out.println("Final state -> Booked: " + seatA1.isSeatBooked() + ", Owner: " + seatA1.getBookedBy());
        System.out.println("\n\nName: Kinshuk Shetty\nUSN: 1WN25CS110");
    }

    private static void runConcurrentBookings(BusReservation reservation, String[] customers, boolean useSynchronization)
            throws InterruptedException {
        Thread[] threads = new Thread[customers.length];

        for (int i = 0; i < customers.length; i++) {
            threads[i] = new Thread(new CustomerBookingTask(reservation, customers[i], useSynchronization));
            threads[i].start();
        }

        for (Thread thread : threads) {
            thread.join();
        }
    }
}