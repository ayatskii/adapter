package adapters;
import square.squarePeg;
import round.roundPeg;

public class squarePegAdapter extends roundPeg {
    private squarePeg peg;
    public squarePegAdapter(squarePeg peg) {
        this.peg = peg;
    }

    @Override
    public double getRadius() {
        double result;
        result = (Math.sqrt(Math.pow((peg.getWidth() / 2), 2) * 2));
        return result;
    }
}
