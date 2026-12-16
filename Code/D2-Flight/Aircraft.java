import java.util.ArrayList;

public class Aircraft {

    private String type;
    private ArrayList<Seat> seats = new ArrayList<>();

    public Aircraft(String type, int seatCount) {
        this.type = type;
        for (int i = 1; i <= seatCount; i++) {
            seats.add(new Seat(i));
        }
    }

    public String getType() {
        return type;
    }

    public int getSeatCount() {
        return seats.size();
    }
}
