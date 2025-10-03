import java.io.BufferedReader;
import java.io.File;
import java.io.InputStreamReader;

public class procesos {
    public static void main(String[] args) throws Exception {
        ProcessBuilder listadoJava = new ProcessBuilder(
                "sh", "-c", "ps aux | grep java | grep -v grep"
        );
        listadoJava.redirectErrorStream(true);                       
        listadoJava.redirectOutput(new File("mis_procesos.txt"));    

        Process p1 = listadoJava.start();
        int exit1 = p1.waitFor();
        if (exit1 != 0) {
            System.err.println("El comando de listado terminó con código " + exit1);
        }

        ProcessBuilder contarLineas = new ProcessBuilder("wc", "-l", "mis_procesos.txt");
        contarLineas.redirectErrorStream(true);

        Process p2 = contarLineas.start();
        int numLineas = 0;
        try (var br = new BufferedReader(new InputStreamReader(p2.getInputStream()))) {
            String linea = br.readLine();
            if (linea != null) {
                String firstToken = linea.trim().split("\\s+")[0];
                numLineas = Integer.parseInt(firstToken);
            }
        }
        int exit2 = p2.waitFor();
        if (exit2 != 0) {
            System.err.println("El conteo de líneas terminó con código " + exit2);
        }

        System.out.println("Líneas en mis_procesos.txt: " + numLineas);
        if (numLineas > 3) {
            System.out.println("¡Muchos procesos de Java activos!");
        }
    }
}
