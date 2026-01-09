package h2;

public class H2_main {

    public static void main(String[] args) {

        Spielbrett brett = new Spielbrett(3);

        Feld[][] f = new Feld[3][3];
        f[0][0] = new Feld(false, 'L');
        f[0][1] = new Feld(true,  'R'); // boese-Feld
        f[0][2] = new Feld(false, 'L');

        f[1][0] = new Feld(false, 'L');
        f[1][1] = new Feld(false, 'R');
        f[1][2] = new Feld(false, 'U');

        f[2][0] = new Feld(false, 'L');
        f[2][1] = new Feld(false, 'U');
        f[2][2] = new Feld(false, 'U');

        brett.setBrett(f);

        Spielstein s = new Spielstein(brett, 2, 2);
        s.go(7);
    }
}
