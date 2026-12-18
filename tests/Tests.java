/*
 * CC-232 G02 Rol C - Ejecutor de las pruebas del Rol C.
 *   java -cp out Tests               todas las pruebas del Rol C
 *   java -cp out Tests --case S07    una sola (S05, S07, S10, S13, CS166C, BORDES)
 * Código de salida: 0 si todas las aserciones pasan, 1 si alguna falla, 2 si el caso no existe.
 * Es el ejecutor común del grupo reducido a los casos del Rol C; en el repositorio
 * global, el mismo ejecutor reparte además los casos de los roles A y B.
 */
public class Tests {
    static final String[] CASES = {"S05", "S07", "S10", "S13", "CS166C", "BORDES"};

    public static void main(String[] args) {
        String only = (args.length >= 2 && args[0].equals("--case")) ? args[1].toUpperCase() : null;
        int ran = 0;
        for (String c : CASES) {
            if (only == null || only.equals(c)) {
                runCase(c);
                ran++;
            }
        }
        if (ran == 0) {
            System.err.println("caso desconocido: " + only);
            System.exit(2);
        }
        System.out.println();
        System.out.println("Resultado: " + Check.passed + " aserciones correctas, " + Check.failed + " fallidas.");
        System.exit(Check.failed == 0 ? 0 : 1);
    }

    static void runCase(String c) {
        try {
            if (c.equals("S05")) TestsC.s05();
            else if (c.equals("S07")) TestsC.s07();
            else if (c.equals("S10")) TestsC.s10();
            else if (c.equals("S13")) TestsC.s13();
            else if (c.equals("CS166C")) TestsC.cs166();
            else if (c.equals("BORDES")) TestsC.edges();
        } catch (RuntimeException e) {
            Check.isTrue(false, c + ": excepción inesperada " + e);
        }
    }
}
