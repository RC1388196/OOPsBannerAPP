/**
 * OOPSBannerApp
 *
 * UC5: Print OOPS Banner using Array Initialization
 * Combines array declaration and initialization using String.join().
 *
 * @author Rohan
 * @version 5.0
 */
public class OOPSBannerApp {

    public static void main(String[] args) {

        String[] bannerLines = {
                String.join(" ", " ***** ", " ***** ", " ***** ", " ***** "),
                String.join(" ", "*     *", "*     *", "*        ", "*     *"),
                String.join(" ", "*     *", "*     *", "*        ", "*     *"),
                String.join(" ", "*     *", "*     *", " *****  ", " ***** "),
                String.join(" ", "*     *", "*     *", "*        ", "*   *  "),
                String.join(" ", "*     *", "*     *", "*        ", "*    * "),
                String.join(" ", " ***** ", " ***** ", " *****  ", "*     *")
        };

        for (String line : bannerLines) {
            System.out.println(line);
        }
    }
}
