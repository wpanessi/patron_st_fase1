package juego.afterpattern;

class ModoInventario implements ModoJuego {

    private final ModoJuego anterior;     // a donde volver: lo resuelve el objeto, no un switch

    public ModoInventario(ModoJuego anterior) {
        this.anterior = anterior;
    }

    public void mostrar(JuegoP juego) {
        System.out.println();
        System.out.println("Inventario. Pociones: " + juego.getPociones());
        System.out.println("[u] Usar pocion   [v] Volver");
    }

    public void procesar(JuegoP juego, String op) {
        if (op.equals("u")) {
            if (juego.getPociones() > 0) {
                juego.setPociones(juego.getPociones() - 1);
                juego.setVida(juego.getVida() + 20);
                System.out.println("Usas una pocion. Vida: " + juego.getVida());
            } else {
                System.out.println("No te quedan pociones.");
            }
        } else if (op.equals("v")) {
            juego.setModo(anterior);
        }
    }
}
