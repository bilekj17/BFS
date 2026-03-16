import java.util.LinkedList;
import java.util.Queue;

//TIP To <b>Run</b> code, press <shortcut actionId="Run"/> or
// click the <icon src="AllIcons.Actions.Execute"/> icon in the gutter.
public class Main {
    public static void main(String[] args) {

        char[][] mapa = {
                ".S.X...".toCharArray(),
                "XX.X.X.".toCharArray(),
                "...X...".toCharArray(),
                ".X...X.".toCharArray(),
                ".X.X...".toCharArray(),
                "...X..P".toCharArray()
        };

        int rows = mapa.length;
        int cols = mapa[0].length;

        boolean[][] navstiveno = new boolean[rows][cols];
        int[][] vzdalenost = new int[rows][cols];
        Pozice[][] predchozi = new Pozice[rows][cols];

        Queue<Pozice> fronta = new LinkedList<>();

        Pozice start = null;

        for (int r = 0; r < rows; r++) {
            for (int s = 0; s < cols; s++) {
                if (mapa[r][s] == 'S') {
                    start = new Pozice(r, s);
                }
            }
        }

        fronta.add(start);
        navstiveno[start.radek][start.sloupec] = true;

        int[] dr = {-1, 1, 0, 0};
        int[] ds = {0, 0, -1, 1};

        Pozice poklad = null;

        while (!fronta.isEmpty()) {

            Pozice p = fronta.remove();

            if (mapa[p.radek][p.sloupec] == 'P') {
                poklad = p;
                break;
            }

            for (int i = 0; i < 4; i++) {

                int nr = p.radek + dr[i];
                int ns = p.sloupec + ds[i];

                if (nr >= 0 && ns >= 0 && nr < rows && ns < cols &&
                        !navstiveno[nr][ns] &&
                        mapa[nr][ns] != 'X') {

                    navstiveno[nr][ns] = true;
                    vzdalenost[nr][ns] = vzdalenost[p.radek][p.sloupec] + 1;

                    predchozi[nr][ns] = p;

                    fronta.add(new Pozice(nr, ns));
                }
            }
        }

        if (poklad == null) {
            System.out.println("Cesta k pokladu neexistuje.");
            return;
        }

        System.out.println("Nejkratsi vzdalenost: " + vzdalenost[poklad.radek][poklad.sloupec]);

        Pozice cur = poklad;

        while (cur != null && mapa[cur.radek][cur.sloupec] != 'S') {

            if (mapa[cur.radek][cur.sloupec] != 'P') {
                mapa[cur.radek][cur.sloupec] = '*';
            }

            cur = predchozi[cur.radek][cur.sloupec];
        }

        System.out.println("\nMapa s cestou:");

        for (int r = 0; r < rows; r++) {
            for (int s = 0; s < cols; s++) {
                System.out.print(mapa[r][s]);
            }
            System.out.println();
        }
    }
}