package juego.beforepattern;

import java.util.ArrayList;
import java.util.Collections;
import java.util.List;
import java.util.Random;
import java.util.Scanner;

/**
 * Codigo de PARTIDA del laboratorio (version "problema").
 * Mantiene a proposito el doble switch sobre el enum Estado:
 * uno en mostrar() y otro en procesar(). Ese es el smell que
 * los estudiantes deben identificar y resolver.
 */
public class Juego {

    enum Estado { MENU, CONFIG, EXPLORANDO, COMBATE, INVENTARIO, GAME_OVER, VICTORIA }

    private static final String[] PLANTILLA = {
            "#########",
            "#S..#...#",
            "#.#.#.#.#",
            "#.#...#.#",
            "#.#####.#",
            "#......X#",
            "#########"
    };

    private Estado estado = Estado.MENU;
    private final Random rnd = new Random();
    private final Scanner sc = new Scanner(System.in);

    private char[][] mapa;
    private boolean[][] hayEsqueleto;
    private int jugFila, jugCol;
    private int vida;
    private int pociones;
    private int esqueletosTotales;
    private int esqueletosRestantes;

    // Estos campos solo tienen sentido durante el combate,
    // pero viven aca como campos globales del juego. Otro smell.
    private int vidaEsqueleto;
    private int esqFila, esqCol;

    public void jugar() {
        while (true) {
            mostrar();                        // <-- switch #1
            procesar(sc.nextLine().trim());   // <-- switch #2
        }
    }

    private void mostrar() {
        System.out.println();
        switch (estado) {
            case MENU:
                System.out.println("=== LA MAZMORRA ===");
                System.out.println("[1] Nueva partida   [2] Salir");
                break;
            case CONFIG:
                System.out.print("Preparacion. Cuantos esqueletos vas a enfrentar? (1-10): ");
                break;
            case EXPLORANDO:
                dibujarMapa();
                System.out.println("Vida: " + vida + "   Pociones: " + pociones
                        + "   Esqueletos restantes: " + esqueletosRestantes);
                System.out.println("[w/a/s/d] Mover   [i] Inventario");
                break;
            case COMBATE:
                System.out.println("Un esqueleto te cierra el paso!");
                System.out.println("Tu vida: " + vida + "   Vida del esqueleto: " + vidaEsqueleto);
                System.out.println("[1] Atacar   [2] Huir   [i] Inventario");
                break;
            case INVENTARIO:
                System.out.println("Inventario. Pociones: " + pociones);
                System.out.println("[u] Usar pocion   [v] Volver");
                break;
            case GAME_OVER:
                System.out.println("GAME OVER. Caiste en la mazmorra.");
                System.out.println("[1] Volver al menu   [2] Salir");
                break;
            case VICTORIA:
                System.out.println("VICTORIA! Encontraste la salida.");
                System.out.println("[1] Volver al menu   [2] Salir");
                break;
        }
        System.out.print("> ");
    }

    private void procesar(String op) {
        switch (estado) {
            case MENU:
                if (op.equals("1")) estado = Estado.CONFIG;
                else if (op.equals("2")) salir();
                break;
            case CONFIG:
                try {
                    int n = Integer.parseInt(op);
                    if (n < 1 || n > 10) {
                        System.out.println("Ingresa un numero entre 1 y 10.");
                    } else {
                        iniciarPartida(n);
                        estado = Estado.EXPLORANDO;
                    }
                } catch (NumberFormatException e) {
                    System.out.println("Eso no es un numero valido.");
                }
                break;
            case EXPLORANDO: {
                if (op.equals("i")) { estado = Estado.INVENTARIO; break; }
                int nf = jugFila, nc = jugCol;
                switch (op) {
                    case "w": nf--; break;
                    case "s": nf++; break;
                    case "a": nc--; break;
                    case "d": nc++; break;
                    default:
                        System.out.println("Tecla no valida.");
                        return;
                }
                if (mapa[nf][nc] == '#') {
                    System.out.println("Hay una pared en esa direccion.");
                } else if (hayEsqueleto[nf][nc]) {
                    esqFila = nf; esqCol = nc;
                    vidaEsqueleto = 20 + rnd.nextInt(16);   // 20-35
                    estado = Estado.COMBATE;
                } else if (mapa[nf][nc] == 'X') {
                    estado = Estado.VICTORIA;
                } else {
                    jugFila = nf; jugCol = nc;
                }
                break;
            }
            case COMBATE:
                if (op.equals("1")) {
                    int dmg = 8 + rnd.nextInt(13);          // 8-20
                    vidaEsqueleto -= dmg;
                    System.out.println("Atacas y haces " + dmg + " de dano.");
                    if (vidaEsqueleto <= 0) {
                        System.out.println("Derrotaste al esqueleto!");
                        hayEsqueleto[esqFila][esqCol] = false;
                        esqueletosRestantes--;
                        jugFila = esqFila; jugCol = esqCol;
                        estado = Estado.EXPLORANDO;
                    } else {
                        recibirGolpe();
                    }
                } else if (op.equals("2")) {
                    if (rnd.nextDouble() < 0.5) {
                        System.out.println("Logras escapar.");
                        estado = Estado.EXPLORANDO;
                    } else {
                        System.out.println("No pudiste huir.");
                        recibirGolpe();
                    }
                } else if (op.equals("i")) {
                    estado = Estado.INVENTARIO;
                }
                break;
            case INVENTARIO:
                if (op.equals("u")) {
                    if (pociones > 0) {
                        pociones--;
                        vida += 20;
                        System.out.println("Usas una pocion. Vida: " + vida);
                    } else {
                        System.out.println("No te quedan pociones.");
                    }
                } else if (op.equals("v")) {
                    estado = Estado.EXPLORANDO;   // bug latente: y si veniamos del combate?
                }
                break;
            case GAME_OVER:
            case VICTORIA:
                if (op.equals("1")) estado = Estado.MENU;
                else if (op.equals("2")) salir();
                break;
        }
    }

    private void recibirGolpe() {
        int cont = 5 + rnd.nextInt(14);   // 5-18
        vida -= cont;
        System.out.println("El esqueleto te hace " + cont + " de dano.");
        if (vida <= 0) estado = Estado.GAME_OVER;
    }

    private void iniciarPartida(int n) {
        int filas = PLANTILLA.length;
        int cols = PLANTILLA[0].length();
        mapa = new char[filas][cols];
        hayEsqueleto = new boolean[filas][cols];
        List<int[]> libres = new ArrayList<>();
        for (int r = 0; r < filas; r++) {
            for (int c = 0; c < cols; c++) {
                char ch = PLANTILLA[r].charAt(c);
                if (ch == 'S') {
                    jugFila = r; jugCol = c; mapa[r][c] = '.';
                } else if (ch == 'X') {
                    mapa[r][c] = 'X';
                } else {
                    mapa[r][c] = ch;
                    if (ch == '.') libres.add(new int[]{r, c});
                }
            }
        }
        Collections.shuffle(libres, rnd);
        esqueletosTotales = Math.min(n, libres.size());
        for (int i = 0; i < esqueletosTotales; i++) {
            int[] celda = libres.get(i);
            hayEsqueleto[celda[0]][celda[1]] = true;
        }
        esqueletosRestantes = esqueletosTotales;
        vida = 100;
        pociones = 2;
    }

    private void dibujarMapa() {
        for (int r = 0; r < mapa.length; r++) {
            StringBuilder sb = new StringBuilder();
            for (int c = 0; c < mapa[0].length; c++) {
                if (r == jugFila && c == jugCol) sb.append('@');
                else if (hayEsqueleto[r][c]) sb.append('E');
                else sb.append(mapa[r][c]);
            }
            System.out.println(sb);
        }
    }

    private void salir() {
        System.out.println("Hasta la proxima.");
        System.exit(0);
    }

}