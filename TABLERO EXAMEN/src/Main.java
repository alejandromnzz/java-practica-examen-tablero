import java.util.Random;
import java.util.Scanner;

public class Main {

    static void rellenarTablero(char[][] tablero, char RELLENO){
        for (int i = 0; i < 10; i++) {
            for (int j = 0; j < 10; j++) {
                tablero[i][j] = RELLENO;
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

    static void randomElemento(char[][] tablero,char ELEMENTO, char LIBRE){
        int n1,n2;
        Random aleatorio = new Random();
        do {
            n1 = aleatorio.nextInt(10);
            n2 = aleatorio.nextInt(10);
        }while (tablero[n1][n2] != LIBRE);
        tablero[n1][n2] = ELEMENTO;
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

            }

        }while(vidas != 0);
    }

    public static void main(String[] args){
        char[][] mapa = new char[10][10];
        char[][] minecraft = new char[10][10];

        char PERSONAJE = 'S';
        char LIBRE = 'L';
        char MURO = 'B';
        char ENEMIGOS = 'G';
        char CURACION = 'P';

        rellenarTablero(mapa,LIBRE);
        randomElemento(mapa,PERSONAJE,LIBRE);

        for (int i = 0; i < 10; i++) {
            randomElemento(mapa,MURO,LIBRE);
        }

        for (int i = 0; i < 7; i++) {
            randomElemento(mapa,ENEMIGOS,LIBRE);
        }

        for (int i = 0; i < 5; i++) {
            randomElemento(mapa,CURACION,LIBRE);
        }

        imprimirTablero(mapa);
        juegoTablero();





    }
}