package juego.afterpattern;

class ModoMenu implements ModoJuego {
    public void mostrar(JuegoP juego) {
        System.out.println();
        System.out.println("=== LA MAZMORRA ===");
        System.out.println("[1] Nueva partida   [2] Salir");
    }

    public void procesar(JuegoP juego, String op) {
        if (op.equals("1")) juego.setModo(new ModoConfig());
        else if (op.equals("2")) juego.salir();
    }
}
