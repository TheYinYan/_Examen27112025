public class Operaciones {
    public static int suma(int num1, int num2) {
        return num1 + num2;
    }

    public static int inc(int num) {
        return suma(num, 1);
    }

    public static int resta(int num1, int num2) {
        return suma(num1, -num2);
    }

    public static int dec(int num) {
        return resta(num, 1);
    }

    public static boolean esMayor(int num1, int num2) {
        boolean mayor = (resta(num1, num2) > 0) ? true : false;
        return mayor;
    }

    public static boolean esMenor(int num1, int num2) {
        boolean menor = esMayor(num2, num1) ? true : false;
        return menor;
    }

    public static boolean esIgual(int num1, int num2) {
        boolean igual = esMayor(resta(num1, num2), 0) || esMenor(resta(num1, num2), 0) ? false : true;
        return igual;
    }

    public static int multiplica(int num1, int num2) {
        int aux1 = invierteSigno(num1, num1);
        int aux2 = invierteSigno(num2, num2);

        int multiplica = (esIgual(num1, 0) || esIgual(num2, 0)) ? 0 : aux1;

        for (int i = 1; esMenor(i, aux2); i = inc(i)) {
            multiplica = suma(multiplica, aux1);
        }
        multiplica = invierteSigno(num1, multiplica);
        multiplica = invierteSigno(num2, multiplica);
        return multiplica;
    }

    public static int divide(int num1, int num2) {
        int aux1 = invierteSigno(num1, num1);
        int aux2 = invierteSigno(num2, num2);

        int resultado = 0;
        for (int i = aux1; esMayor(i, 0); i = resta(i, aux2)) {
            resultado = inc(resultado);
        }
        resultado = invierteSigno(num1, resultado);
        resultado = invierteSigno(num2, resultado);

        return resultado;
    }

    public static int resto(int num1, int num2) {
        int aux1 = invierteSigno(num1, num1);
        int aux2 = invierteSigno(num2, num2);
        int resultado = aux1;
        for (int i = resultado; !esMenor(i, aux2); i = resta(i, aux2)) {
            resultado = resta(resultado, aux2);
        }
        resultado = invierteSigno(num1, resultado);
        return resultado;
    }

    public static int potencia(int base, int exponente) {
        int resultado = base;
        for (int i = 1; esMenor(i, exponente); i = inc(i)) {
            resultado = multiplica(base, resultado);
        }
        return (esIgual(exponente, 0) ? 1 : esIgual(exponente, 1) ? base : resultado);
    }

    public static int cuadrado(int num) {
        return potencia(num, 2);
    }

    public static int cubo(int num) {
        return potencia(num, 3);
    }

    public static boolean esMultiplo(int num1, int num2) {
        boolean multiplo = false;
        int aux1 = invierteSigno(num1, num1);
        int aux2 = invierteSigno(num2, num2);
        for (int i = 1; esMenor(i, 10); i = inc(i)) {
            if (esIgual(multiplica(aux2, i), aux1)) {
                multiplo = true;
            }
        }
        return (esIgual(num1, 0) || esIgual(num2, 1) ? true : multiplo);
    }

    public static boolean esDivisor(int num1, int num2) {
        int aux1 = invierteSigno(num1, num1);
        int aux2 = invierteSigno(num2, num2);

        return esIgual(num1, 0)?false:esIgual(resto(aux2, aux1), 0);

    }

    public static boolean esPrimo(int num) {
        
        boolean primo = true;
        int i = 2;
        if (esMenor(num, 2)) {
            primo = false;
        }

        while (primo != false && esMenor(i, num)) {
            if (esIgual(resto(num, i), 0)) {
                primo = false;
            } else {
                primo = true;
            }
            i = inc(i);
        }
        return primo;
    }

    private static int invierteSigno(int num, int numCambiarsigno) {
        return (esMenor(num, 0) ? -numCambiarsigno : numCambiarsigno);
    }
}
