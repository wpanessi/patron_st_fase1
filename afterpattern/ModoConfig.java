package juego.afterpattern;

class ModoConfig implements ModoJuego {
    public void mostrar(JuegoP juego) {
        System.out.println();
        System.out.println("Preparacion. Cuantos esqueletos vas a enfrentar? (1-10)");
    }
    public void procesar(JuegoP juego, String op) {
        try {
            int n = Integer.parseInt(op);
            if (n < 1 || n > 10) {
                System.out.println("Ingresa un numero entre 1 y 10.");
            } else {
                juego.iniciarPartida(n);
                juego.setModo(new ModoExplorando());
            }
        } catch (NumberFormatException e) {
            System.out.println("Eso no es un numero valido.");
        }
    }
}
