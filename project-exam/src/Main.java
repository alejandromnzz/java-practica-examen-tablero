import java.util.Random;
import java.util.Scanner;

public class Main{

    static int MAX_FIL = 10;
    static int MAX_COL = 10;
    static char LIBRE = '*';
    static char STEVE = 'S';
    static char DW = 'D';
    static char MURO = 'M';
    static char ENEMIGO = 'X';
    static char CURA = 'V';
    static char TP = 'T';
    static char META = 'F';
    static char PERSONAJE;
    static int fil_Of;
    static int col_Of;
    static Scanner lector = new Scanner(System.in);


    static void rellenarTablero(char[][] tablero){
        for (int i = 0; i < MAX_FIL; i++) {
            for (int j = 0; j < MAX_COL; j++) {
                tablero[i][j] = LIBRE;
            }
        }

        tablero[9][9] = META;

        posAleatoria(tablero,PERSONAJE);
        for (int i = 0; i < 10; i++) {
            posAleatoria(tablero,MURO);
        }
        for (int i = 0; i < 5; i++) {
            posAleatoria(tablero,ENEMIGO);
        }
        for (int i = 0; i < 5; i++) {
            posAleatoria(tablero,CURA);
        }
        for (int i = 0; i < 2; i++) {
            posAleatoria(tablero,TP);
        }
    }

    static void imprimirTablero(char[][] tablero){
        for (int i = 0; i < MAX_FIL; i++) {
            for (int j = 0; j < MAX_COL; j++) {
                System.out.print(tablero[i][j] + "  ");
            }
            System.out.println(" ");
        }
    }

    static void posAleatoria(char[][] tablero, char OBJETO){
        Random aleatorio = new Random();
        int n1;
        int n2;
        do {
            n1 = aleatorio.nextInt(10);
            n2 = aleatorio.nextInt(10);
        }while (tablero[n1][n2]!=LIBRE);

        tablero[n1][n2] = OBJETO;

        if ((OBJETO == DW) || (OBJETO == STEVE)){
            fil_Of = n1;
            col_Of = n2;
        }
    }

    static void tpPersonaje (char[][] tablero, int fil_TP, int col_TP){

        tablero[fil_TP][col_TP] = LIBRE;

        for (int i = 0; i < MAX_FIL; i++) {
            for (int j = 0; j < MAX_COL; j++) {
                if (tablero[i][j] == TP && (i != fil_TP || j != col_TP)){
                    fil_Of = i;
                    col_Of = j;
                    return;
                }
            }
        }
    }

    static void juegoTablero(char[][]tablero){
        System.out.println("PUEDES MOVERTE CON LAS LETRAS W A S D");
        int vidas = 10;
        boolean FINAL = false;
        do {
            System.out.println("SELECCIONA TU MOVIMIENTO:");
            char opcion = lector.next().charAt(0);
            int fil_Ant = fil_Of;
            int col_Ant = col_Of;
            switch(opcion){
                case 'W':
                    fil_Of--;
                    break;
                case 'A':
                    col_Of--;
                    break;
                case 'S':
                    fil_Of++;
                    break;
                case 'D':
                    col_Of++;
                    break;
                default:
                    System.out.println("TECLA NO VALIDA");
                    continue;
            }

            if (fil_Of<0 || col_Of<0 || fil_Of>=MAX_FIL || col_Of >= MAX_COL){
                System.out.println("NO PUEDES SALIRTE DEL MAPA");
                fil_Of = fil_Ant;
                col_Of = col_Ant;
                continue;
            } else if (tablero[fil_Of][col_Of] == MURO) {
                System.out.println("TE HAS CHOCADO CONTRA UN MURO");
                fil_Of = fil_Ant;
                col_Of = col_Ant;
                continue;
            } else if (tablero[fil_Of][col_Of] == ENEMIGO) {
                System.out.println("TE HAS ENCONTRADO A UN ENEMIGO / -1 VIDA");
                vidas--;
            } else if (tablero[fil_Of][col_Of] == CURA) {
                System.out.println("TE HAS ENCONTRADO UNA POCION / +1 VIDA");
                vidas++;
            } else if (tablero[fil_Of][col_Of] == TP) {
                System.out.println("TELETRANSPORTE");
                tpPersonaje(tablero, fil_Of, col_Of);
            } else if (tablero[fil_Of][col_Of] == META) {
                System.out.println("TE HAS PASADO EL JUEGO");
                FINAL = true;
            }

            tablero[fil_Ant][col_Ant] = LIBRE;
            tablero[fil_Of][col_Of] = PERSONAJE;
            imprimirTablero(tablero);

        }while (vidas>0 && !FINAL);
    }

    public static void main(String[] args){
        char[][] minecraft = new char[MAX_FIL][MAX_COL];
        char[][] starwars = new char[MAX_FIL][MAX_COL];
        char[][] tabActiv = null;

        int respuesta;

        do {
            System.out.println("EMPIEZA EL JUEGO");
            System.out.println("ELIGE TU TABLERO: 1.MINECRAFT / 2.STARWARS / 3.TERMINAR JUEGO -->");
            respuesta = lector.nextInt();

            switch (respuesta){
                case 1:
                    tabActiv = minecraft;
                    PERSONAJE = STEVE;
                    rellenarTablero(tabActiv);
                    imprimirTablero(tabActiv);
                    juegoTablero(tabActiv);
                    break;
                case 2:
                    tabActiv = starwars;
                    PERSONAJE = DW;
                    rellenarTablero(tabActiv);
                    imprimirTablero(tabActiv);
                    juegoTablero(tabActiv);
                    break;
                case 3:
                    System.out.println("GRACIAS POR JUGAR");
                    break;
                default:
                    System.out.println("OPCION NO VALIDA");
                    break;
            }
        }while (respuesta != 3);

    }
}