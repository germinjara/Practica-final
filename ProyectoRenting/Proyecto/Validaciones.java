import java.util.Scanner;

public class Validaciones {

    
    public static class CancelacionException extends RuntimeException {
        public CancelacionException() {
            super("Operacion cancelada por el usuario");
        }
    }

    private final Scanner sc;

    public Validaciones(Scanner sc) {
        this.sc = sc;
    }

    
    public String leerSoloLetras(String etiqueta) {
        System.out.print("  " + etiqueta + ": ");
        String valor = sc.nextLine().trim();
        if (valor.equals("0")) throw new CancelacionException();
        if (valor.isEmpty() || !valor.matches("[a-zA-ZáéíóúÁÉÍÓÚñÑ ]+")) {
            System.out.println("***Solo se permiten letras y espacios, intente de nuevo");
            return leerSoloLetras(etiqueta);
        }
        if (valor.length() > 20) {
            System.out.println("***Maximo 20 caracteres permitidos, intente de nuevo");
            return leerSoloLetras(etiqueta);
        }
        return valor;
    }

    public int leerEnteroPositivo(String etiqueta) {
        System.out.print("  " + etiqueta + ": ");
        String entrada = sc.nextLine().trim();
        if (entrada.equals("0")) throw new CancelacionException();
        try {
            int valor = Integer.parseInt(entrada);
            if (valor <= 0) {
                System.out.println("***El valor debe ser mayor a cero, intente de nuevo");
                return leerEnteroPositivo(etiqueta);
            }
            return valor;
        } catch (NumberFormatException e) {
            System.out.println("***Ingrese un numero entero positivo valido, intente de nuevo");
            return leerEnteroPositivo(etiqueta);
        }
    }

    public int leerModelo(String etiqueta) {
        System.out.print("  " + etiqueta + ": ");
        String entrada = sc.nextLine().trim();
        if (entrada.equals("0")) throw new CancelacionException();
        if (!entrada.matches("\\d+") || entrada.isEmpty()) {
            System.out.println("***El modelo solo puede contener numeros enteros, intente de nuevo");
            return leerModelo(etiqueta);
        }
        if (entrada.length() > 4) {
            System.out.println("***El modelo no puede tener mas de 4 digitos, intente de nuevo");
            return leerModelo(etiqueta);
        }
        int valor = Integer.parseInt(entrada);
        if (valor <= 0) {
            System.out.println("***El modelo debe ser un año valido, intente de nuevo");
            return leerModelo(etiqueta);
        }
        return valor;
    }

    public double leerDoublePositivo(String etiqueta) {
        System.out.print("  " + etiqueta + ": ");
        String entrada = sc.nextLine().trim();
        if (entrada.equals("0")) throw new CancelacionException();
        try {
            double valor = Double.parseDouble(entrada);
            if (valor <= 0) {
                System.out.println("***El valor debe ser mayor a cero, intente de nuevo");
                return leerDoublePositivo(etiqueta);
            }
            return valor;
        } catch (NumberFormatException e) {
            System.out.println("***Ingrese un numero positivo valido, intente de nuevo");
            return leerDoublePositivo(etiqueta);
        }
    }

    public String leerSoloDigitos(String etiqueta) {
        System.out.print("  " + etiqueta + ": ");
        String valor = sc.nextLine().trim();
        if (valor.equals("0")) throw new CancelacionException();
        if (valor.isEmpty() || !valor.matches("\\d+")) {
            System.out.println("***Solo se permiten numeros, intente de nuevo");
            return leerSoloDigitos(etiqueta);
        }
        return valor;
    }

    public String leerTelefono(String etiqueta) {
        System.out.print("  " + etiqueta + ": ");
        String valor = sc.nextLine().trim();
        if (valor.equals("0")) throw new CancelacionException();
        if (valor.isEmpty() || !valor.matches("\\d+")) {
            System.out.println("***El telefono solo puede contener numeros enteros, intente de nuevo");
            return leerTelefono(etiqueta);
        }
        if (valor.length() > 10) {
            System.out.println("***El telefono no puede tener mas de 10 digitos, intente de nuevo");
            return leerTelefono(etiqueta);
        }
        return valor;
    }

    public String leerCedula(String etiqueta) {
        System.out.print("  " + etiqueta + ": ");
        String valor = sc.nextLine().trim();
        if (valor.equals("0")) throw new CancelacionException();
        if (valor.isEmpty() || !valor.matches("\\d+")) {
            System.out.println("***La cedula solo puede contener numeros, sin caracteres especiales, intente de nuevo");
            return leerCedula(etiqueta);
        }
        if (valor.length() > 10) {
            System.out.println("***La cedula no puede tener mas de 10 digitos, intente de nuevo");
            return leerCedula(etiqueta);
        }
        return valor;
    }

    public String leerLicencia(String etiqueta) {
        System.out.print("  " + etiqueta + ": ");
        String valor = sc.nextLine().trim();
        if (valor.equals("0")) throw new CancelacionException();
        if (valor.isEmpty() || !valor.matches("\\d+")) {
            System.out.println("***La licencia solo puede contener numeros, intente de nuevo");
            return leerLicencia(etiqueta);
        }
        if (valor.length() > 15) {
            System.out.println("***La licencia no puede tener mas de 15 digitos, intente de nuevo");
            return leerLicencia(etiqueta);
        }
        return valor;
    }

    public String leerAlfanumerico(String etiqueta) {
        System.out.print("  " + etiqueta + ": ");
        String valor = sc.nextLine().trim();
        if (valor.equals("0")) throw new CancelacionException();
        if (valor.isEmpty() || !valor.matches("[a-zA-Z0-9 áéíóúÁÉÍÓÚñÑ#°.,-]+")) {
            System.out.println("***Sin caracteres especiales, intente de nuevo");
            return leerAlfanumerico(etiqueta);
        }
        return valor;
    }

    public int leerOpcionMenu(int min, int max) {
        System.out.print("  Ingrese una opcion: ");
        String entrada = sc.nextLine().trim();
        try {
            int opcion = Integer.parseInt(entrada);
            if (opcion < min || opcion > max) {
                System.out.println("***Opcion fuera de rango, ingrese entre " + min + " y " + max);
                return leerOpcionMenu(min, max);
            }
            return opcion;
        } catch (NumberFormatException e) {
            System.out.println("***Ingrese un numero entre " + min + " y " + max);
            return leerOpcionMenu(min, max);
        }
    }

    public String leerDeOpciones(String etiqueta, String[] opciones) {
        System.out.print("  " + etiqueta + " " + java.util.Arrays.toString(opciones) + ": ");
        String valor = sc.nextLine().trim().toLowerCase();
        if (valor.equals("0")) throw new CancelacionException();
        for (String op : opciones) {
            if (op.equalsIgnoreCase(valor)) return op;
        }
        System.out.println("***Valor no valido, seleccione una de las opciones mostradas");
        return leerDeOpciones(etiqueta, opciones);
    }

    public String leerFecha(String etiqueta) {
        System.out.print("  " + etiqueta + " (DD/MM/AAAA): ");
        String valor = sc.nextLine().trim();
        if (valor.equals("0")) throw new CancelacionException();
        if (!valor.matches("\\d{2}/\\d{2}/\\d{4}")) {
            System.out.println("***Formato invalido, use DD/MM/AAAA");
            return leerFecha(etiqueta);
        }
        return valor;
    }

    public String leerPlaca(String etiqueta) {
        System.out.print("  " + etiqueta + " (ej: ABC123): ");
        String valor = sc.nextLine().trim().toUpperCase();
        if (valor.equals("0")) throw new CancelacionException();
        if (valor.isEmpty() || !valor.matches("[A-Z0-9]+")) {
            System.out.println("***Placa invalida, solo se permiten letras y numeros sin caracteres especiales");
            return leerPlaca(etiqueta);
        }
        if (!valor.matches("[A-Z]{3}\\d{3}")) {
            System.out.println("***Formato incorrecto, use el formato colombiano, intente de nuevo");
            return leerPlaca(etiqueta);
        }
        return valor;
    }
}
