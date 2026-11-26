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

    static void imprimirTablero(char[][] tablero, char PERSONAJE){
        String ROJO = "\u001B[31m";
        String RESET = "\u001B[0m";
        for (int i = 0; i < MAX_FIL; i++) {
            for (int j = 0; j < MAX_COL; j++) {
                if (tablero[i][j] == PERSONAJE) {
                    System.out.print(ROJO + tablero[i][j] + RESET + " ");
                } else {
                    System.out.print(tablero[i][j] + " ");
                }
            }
            System.out.println();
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

    static void juegoTablero(char[][] tablero, char PERSONAJE){

        char FINAL = 'F';
        char MURO = '|';
        char ENEMIGOS = 'G';
        char CURACION = 'P';
        char TP = '#';

        rellenarTablero(tablero);
        tablero[9][9] = FINAL;
        randomElemento(tablero,PERSONAJE);

        for (int i = 0; i < 10; i++) {
            randomElemento(tablero,MURO);
        }

        for (int i = 0; i < 7; i++) {
            randomElemento(tablero,ENEMIGOS);
        }

        for (int i = 0; i < 5; i++) {
            randomElemento(tablero,CURACION);
        }

        for (int i = 0; i < 2; i++) {
            randomElemento(tablero,TP);
        }

        imprimirTablero(tablero,PERSONAJE);

        Scanner lector = new Scanner(System.in);
        int vidas = 10;

        do {
            System.out.println("EMPIEZA EL JUEGO: (Utiliza WASD para moverte por el tablero)");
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
                case 'D':
                    colOf++;
                    break;
            }

            if (filaOf<0 || colOf<0 || filaOf>9 || colOf>9){
                System.out.println("NO PUEDES SALIRTE DEL LÍMITE");
                filaOf = filaAnt;
                colOf = colAnt;
            } else {
                if (tablero[filaOf][colOf] == MURO){
                    System.out.println("TE HAS CHOCADO CONTRA UN MURO");
                    filaOf = filaAnt;
                    colOf = colAnt;
                } else if (tablero[filaOf][colOf] == ENEMIGOS) {
                    System.out.println("TE HAS ENCONTRADO A UN ENEMIGO");
                    System.out.println("PIERDES UNA VIDA");
                    tablero[filaOf][colOf] = PERSONAJE;
                    tablero[filaAnt][colAnt] = LIBRE;
                    vidas--;
                }else if (tablero[filaOf][colOf] == CURACION) {
                    System.out.println("TE HAS ENCONTRADO A UNA POCIÓN");
                    System.out.println("GANAS UNA VIDA");
                    tablero[filaOf][colOf] = PERSONAJE;
                    tablero[filaAnt][colAnt] = LIBRE;
                    vidas++;
                } else if (tablero[filaOf][colOf] == LIBRE) {
                    tablero[filaOf][colOf] = PERSONAJE;
                    tablero[filaAnt][colAnt] = LIBRE;
                } else if (tablero[filaOf][colOf] == FINAL) {
                    vidas = 0;
                } else if (tablero[filaOf][colOf] == TP) {
                    tablero[filaAnt][colAnt] = LIBRE;
                    randomElemento(tablero,PERSONAJE);
                }
            }

            imprimirTablero(tablero,PERSONAJE);
            System.out.println(" ");

        }while(vidas != 0);
    }

    public static void main(String[] args){
        char[][] mapa = new char[MAX_FIL][MAX_COL];
        char[][] minecraft = new char[MAX_FIL][MAX_COL];
        char PERSONAJE;
        char[][] tableroAct = null;
        boolean cambio = false;

        char SPYRO = 'S';
        char MINECRAFT = 'M';
        for (int i = 0; i < 2; i++) {

            if (!cambio){
                System.out.println("TABLERO SPYRO");
                PERSONAJE = SPYRO;
                tableroAct = mapa;
                cambio = true;
            }else{
                System.out.println("TABLERO MINECRAFT");
                PERSONAJE = MINECRAFT;
                tableroAct = minecraft;
            }

            juegoTablero(tableroAct, PERSONAJE);
        }

    }
}