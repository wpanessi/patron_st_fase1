package juego.afterpattern;

class ModoExplorando implements ModoJuego {

    public void mostrar(JuegoP juego) {
        System.out.println();
        juego.dibujarMapa();
        System.out.println("Vida: " + juego.getVida() + "   Pociones: " + juego.getPociones()
                + "   Esqueletos restantes: " + juego.getEsqueletosRestantes());
        System.out.println("[w/a/s/d] Mover   [i] Inventario");
    }
    public void procesar(JuegoP juego, String op) {
        if (op.equals("i")) {
            juego.setModo(new ModoInventario(this));
            return;
        }
        int nf = juego.getJugFila();
        int nc = juego.getJugCol();
        switch (op) {                       // switch sobre la TECLA, no sobre el estado
            case "w": nf--; break;
            case "s": nf++; break;
            case "a": nc--; break;
            case "d": nc++; break;
            default:
                System.out.println("Tecla no valida.");
                return;
        }
        if (juego.celda(nf, nc) == '#') {
            System.out.println("Hay una pared en esa direccion.");
        } else if (juego.hayEsqueletoEn(nf, nc)) {
            juego.setModo(new ModoCombate(juego, nf, nc));
        } else if (juego.celda(nf, nc) == 'X') {
            juego.setModo(new ModoVictoria());
        } else {
            juego.moverJugador(nf, nc);
        }
    }
}
