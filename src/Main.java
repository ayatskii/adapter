import round.roundPeg;
import round.roundHole;
import square.squarePeg;
import triangle.trianglePeg;
import adapters.squarePegAdapter;
import adapters.trianglePegAdapter;
public class Main {
    public static void main(String[] args) {
        roundHole hole = new roundHole(5);
        roundPeg rpeg = new roundPeg(5);
        if (hole.fits(rpeg)) {
            System.out.println("Round peg r5 fits round hole r5.");
        }

        squarePeg smallSqPeg = new squarePeg(2);
        squarePeg largeSqPeg = new squarePeg(20);

        squarePegAdapter smallSqPegAdapter = new squarePegAdapter(smallSqPeg);
        squarePegAdapter largeSqPegAdapter = new squarePegAdapter(largeSqPeg);
        if (hole.fits(smallSqPegAdapter)) {
            System.out.println("Square peg w2 fits round hole r5.");
        }
        if (!hole.fits(largeSqPegAdapter)) {
            System.out.println("Square peg w20 does not fit into round hole r5.");
        }

        trianglePeg smallTrPeg = new trianglePeg(2, 2, 2);
        trianglePeg largeTrPeg = new trianglePeg(20, 20, 20);

        trianglePegAdapter smallTrPegAdapter = new trianglePegAdapter(smallTrPeg);
        trianglePegAdapter largeTrPegAdapter = new trianglePegAdapter(largeTrPeg);
        System.out.println(smallTrPegAdapter.getRadius());
        System.out.println(largeTrPegAdapter.getRadius());
        if (hole.fits(smallTrPegAdapter)) {
            System.out.println("Small triangle fits the hole");
        }else{
            System.out.println("Small triangle does not fit");
        }
        if (hole.fits(largeTrPegAdapter)) {
            System.out.println("Large triangle fits the hole");
        } else{
            System.out.println("Large triangle does not fit");
        }
    }
}