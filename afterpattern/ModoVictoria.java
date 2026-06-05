package juego.afterpattern;

class ModoVictoria implements ModoJuego {
    public void mostrar(JuegoP juego) {
        System.out.println();
        System.out.println("VICTORIA! Encontraste la salida.");
        System.out.println("[1] Volver al menu   [2] Salir");
    }
    public void procesar(JuegoP juego, String op) {
        if (op.equals("1")) juego.setModo(new ModoMenu());
        else if (op.equals("2")) juego.salir();
    }
}

