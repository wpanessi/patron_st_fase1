package juego.afterpattern;

class ModoCombate implements ModoJuego {
    private final int esqFila, esqCol;
    private int vidaEsqueleto;                       // dato propio de ESTE combate

    public ModoCombate(JuegoP juego, int esqFila, int esqCol) {
        this.esqFila = esqFila;
        this.esqCol = esqCol;
        this.vidaEsqueleto = 20 + juego.getRnd().nextInt(16);   // 20-35
    }

    public void mostrar(JuegoP juego) {
        System.out.println();
        System.out.println("Un esqueleto te cierra el paso!");
        System.out.println("Tu vida: " + juego.getVida() + "   Vida del esqueleto: " + vidaEsqueleto);
        System.out.println("[1] Atacar   [2] Huir   [i] Inventario");
    }

    public void procesar(JuegoP juego, String op) {
        if (op.equals("1")) {
            int dmg = 8 + juego.getRnd().nextInt(13);           // 8-20
            vidaEsqueleto -= dmg;
            System.out.println("Atacas y haces " + dmg + " de dano.");
            if (vidaEsqueleto <= 0) {
                System.out.println("Derrotaste al esqueleto!");
                juego.quitarEsqueleto(esqFila, esqCol);
                juego.moverJugador(esqFila, esqCol);
                juego.setModo(new ModoExplorando());
            } else {
                recibirGolpe(juego);
            }
        } else if (op.equals("2")) {
            if (juego.getRnd().nextDouble() < 0.5) {
                System.out.println("Logras escapar.");
                juego.setModo(new ModoExplorando());
            } else {
                System.out.println("No pudiste huir.");
                recibirGolpe(juego);
            }
        } else if (op.equals("i")) {
            juego.setModo(new ModoInventario(this));   // se pasa a si mismo: al volver, el combate sigue intacto
        }
    }

    private void recibirGolpe(JuegoP juego) {
        int cont = 5 + juego.getRnd().nextInt(14);              // 5-18
        juego.setVida(juego.getVida() - cont);
        System.out.println("El esqueleto te hace " + cont + " de dano.");
        if (juego.getVida() <= 0) juego.setModo(new ModoGameOver());
    }

}
