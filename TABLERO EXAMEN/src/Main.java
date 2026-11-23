import java.util.Random;
import java.util.Scanner;

public class Main {

    static int MAX_FIL = 10;
    static int MAX_COL = 10;
    static char LIBRE = 'L';
    static int filaOf;
    static int colOf;


    static void rellenarTablero(char[][] tablero){
        for (int i = 0; i < 10; i++) {
            for (int j = 0; j < 10; j++) {
                tablero[i][j] = LIBRE;
            }
        }
    }

    static void imprimirTablero(char[][] tablero){
        for (int i = 0; i < 10; i++) {
            for (int j = 0; j < 10; j++) {
                System.out.print(tablero[i][j] + "  ");
            }
            System.out.println(" ");
        }
    }

    static void randomElemento(char[][] tablero,char ELEMENTO){
        int n1,n2;
        Random aleatorio = new Random();
        do {
            n1 = aleatorio.nextInt(10);
            n2 = aleatorio.nextInt(10);
        }while (tablero[n1][n2] != LIBRE);
        tablero[n1][n2] = ELEMENTO;

        if ((ELEMENTO == 'S')||(ELEMENTO == 'M')){
            filaOf = n1;
            colOf = n2;
        }
    }

    static void juegoTablero(){
        Scanner lector = new Scanner(System.in);
        int vidas = 10;

        do {
            System.out.println("EMPIEZA EL JUEGO: Utiliza WASD para moverte por el tablero.");
            char mov = lector.next().charAt(0);
            int filaAnt = filaOf;
            int colAnt = colOf;

            switch (mov){
                case 'W':
                    filaOf--;
                    break;
                case 'A':
                    colOf--;
                    break;
                case 'S':
                    filaOf++;
                    break;
                case 'D';
                    colOf++;
                    break;
            }

            if (filaOf<0 || colOf<0 || filaOf>9 || colOf>9){

            }

        }while(vidas != 0);
    }

    public static void main(String[] args){
        char[][] mapa = new char[MAX_FIL][MAX_COL];
        char[][] minecraft = new char[MAX_FIL][MAX_COL];

        char SPYRO = 'S';
        char MURO = 'B';
        char ENEMIGOS = 'G';
        char CURACION = 'P';

        rellenarTablero(mapa);
        randomElemento(mapa,PERSONAJE);

        for (int i = 0; i < 10; i++) {
            randomElemento(mapa,MURO);
        }

        for (int i = 0; i < 7; i++) {
            randomElemento(mapa,ENEMIGOS);
        }

        for (int i = 0; i < 5; i++) {
            randomElemento(mapa,CURACION);
        }

        imprimirTablero(mapa);
        juegoTablero();





    }
}