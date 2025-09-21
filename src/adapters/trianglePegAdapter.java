package adapters;
import round.roundPeg;
import triangle.trianglePeg;

public class trianglePegAdapter extends roundPeg {
    private trianglePeg peg;

    public trianglePegAdapter(trianglePeg peg) {
        this.peg = peg;
    }

    @Override
    public double getRadius() {
        double result;
        result = peg.getMultiplicationSides()/(4*peg.getArea());
        return result;
    }
}
