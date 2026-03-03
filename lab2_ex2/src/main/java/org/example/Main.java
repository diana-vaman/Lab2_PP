package org.example;
import org.graalvm.polyglot.Context;
import org.graalvm.polyglot.Value;

import java.io.File;
import java.io.IOException;
import java.nio.file.Files;
import java.nio.file.Paths;
import java.util.ArrayList;
import java.util.List;
import java.util.Scanner;

public class Main {
    public static void main(String[] args) throws IOException {
        Scanner scanner = new Scanner(System.in);
        List<Double> x = new ArrayList<>();
        List<Double> y = new ArrayList<>();
        List<String> lines = Files.readAllLines(Paths.get("dataset.txt"));
        for (String line : lines) {
            String[] parts = line.split(",");
            //split conduce la existenta lui parts
            //trim sterge spatiile in plus
            x.add(Double.parseDouble(parts[0].trim()));
            y.add(Double.parseDouble(parts[1].trim()));
        }
        System.out.println(System.getProperty("java.home"));
        System.out.print("Numele imaginii:");
        String nume = scanner.nextLine();

        System.out.print("Calea de salvare:");
        String path = scanner.nextLine();

        System.out.print("Culoarea punctelor:");
        String culoare = scanner.nextLine();

        File output = new File(path, nume);
        String caleAbsoluta = output.getAbsolutePath();

        Context polyglot = Context.newBuilder().allowAllAccess(true).build();

        //transmiterea datelor in Python
        Value bindings = polyglot.getBindings("python");
        bindings.putMember("x", x);
        bindings.putMember("y", y);
        bindings.putMember("path", caleAbsoluta);
        bindings.putMember("culoare", culoare);

        //partea de python
        //datele
        String date = "import matplotlib.pyplot as plt\n" +
                "import numpy as np\n"+
                "x=np.array(x)\n"+
                "y=np.array(y)\n";
        //regreasia liniara ->ord 1 y=m*x+b
        String regresie="m, b = np.polyfit(x,y,1)\n";
        //crearea graficului
        String plot =
                "plt.scatter(x,y,color=culoare, label='Date dataset')\n"+
                "plt.plot(x,m*x+b,color='red', label='Linie de regresie')\n"+
                "plt.legend()\n"+
                "plt.savefig(save_path)\n" +
                "plt.close()\n";

        polyglot.eval("python",date);
        polyglot.eval("python",regresie);
        polyglot.eval("python",plot);

        //functia de afisare
        try {
            Runtime.getRuntime().exec(new String[]{"xdg-open", caleAbsoluta});
        }catch(IOException e) {
            System.out.println("Nu s-a putut deschide.");
        }
    }
}
