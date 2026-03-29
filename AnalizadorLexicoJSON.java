import java.io.*;

public class AnalizadorLexicoJSON {

    public static void main(String[] args) {
        String entrada = "entrada.json";
        String salida = "salida.txt";

        try {
            BufferedReader br = new BufferedReader(new FileReader(entrada));
            BufferedWriter bw = new BufferedWriter(new FileWriter(salida));

            String linea;
            int nroLinea = 0;

            while ((linea = br.readLine()) != null) {
                nroLinea++;
                bw.write(analizarLinea(linea, nroLinea));
                bw.newLine();
            }

            bw.write("EOF");
            bw.newLine();

            br.close();
            bw.close();

            System.out.println("El analisis lexico finalizo.");
        } catch (IOException e) {
            System.out.println("Error de archivo: " + e.getMessage());
        }
    }

    public static String analizarLinea(String linea, int nroLinea) {
        String resultado = "";
        int i = 0;

        while (i < linea.length()) {
            char c = linea.charAt(i);

            if (Character.isWhitespace(c)) {
                i++;
            } else if (c == '[') {
                resultado += "L_CORCHETE ";
                i++;
            } else if (c == ']') {
                resultado += "R_CORCHETE ";
                i++;
            } else if (c == '{') {
                resultado += "L_LLAVE ";
                i++;
            } else if (c == '}') {
                resultado += "R_LLAVE ";
                i++;
            } else if (c == ',') {
                resultado += "COMA ";
                i++;
            } else if (c == ':') {
                resultado += "DOS_PUNTOS ";
                i++;
            } else if (c == '"') {
                i++;
                while (i < linea.length() && linea.charAt(i) != '"') {
                    i++;
                }

                if (i < linea.length() && linea.charAt(i) == '"') {
                    resultado += "LITERAL_CADENA ";
                    i++;
                } else {
                    System.out.println("Tiene error lexico en la linea " + nroLinea + ": cadena no cerrada");
                    return "Error lexico";
                }
            } else if (Character.isDigit(c)) {
                String numero = "";

                while (i < linea.length()) {
                    c = linea.charAt(i);
                    if (Character.isDigit(c) || c == '.' || c == 'e' || c == 'E' || c == '+' || c == '-') {
                        numero += c;
                        i++;
                    } else {
                        break;
                    }
                }

                if (numero.matches("[0-9]+(\\.[0-9]+)?((e|E)(\\+|-)?[0-9]+)?")) {
                    resultado += "LITERAL_NUM ";
                } else {
                    System.out.println("Tiene un error lexico en la linea " + nroLinea + ": numero invalido -> " + numero);
                    return "Error lexico";
                }
            } else if (Character.isLetter(c)) {
                String palabra = "";

                while (i < linea.length() && Character.isLetter(linea.charAt(i))) {
                    palabra += linea.charAt(i);
                    i++;
                }

                if (palabra.equals("true") || palabra.equals("TRUE")) {
                    resultado += "PR_TRUE ";
                } else if (palabra.equals("false") || palabra.equals("FALSE")) {
                    resultado += "PR_FALSE ";
                } else if (palabra.equals("null") || palabra.equals("NULL")) {
                    resultado += "PR_NULL ";
                } else {
                    System.out.println("Tiene un error lexico en la linea " + nroLinea + ": palabra invalida -> " + palabra);
                    return "Error lexico";
                }
            } else {
                System.out.println("Tiene un error lexico en la linea " + nroLinea + ": simbolo invalido -> " + c);
                return "Error lexico";
            }
        }

        return resultado.trim();
    }
}