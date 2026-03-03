package org.example;
import org.graalvm.polyglot.*;

import java.util.ArrayList;
import java.util.HashMap;
import java.util.List;

class Main {
    private static String PythonDouaNumere() {
        Context polyglot = Context.newBuilder().allowAllAccess(true).build();
        String formula = """
                a = int(input("Introduceti nr de aruncari:"))
                b = int(input("Introduceti nr de pajuri:"))
                a,b""";
        Value result = polyglot.eval("python", formula);
        String resultString = result.toString();
        polyglot.close();
        return resultString;
    }

    private static void PythonBinomial(Integer n, Integer x) {
        Context polyglot = Context.newBuilder().allowAllAccess(true).build();
        //adaugarea valorilor in python
        polyglot.getBindings("python").putMember("n", n);
        polyglot.getBindings("python").putMember("x", x);
        String formula = """
                import math
                p = 0.5
                distributie = []
                
                for k in range(x + 1):
                    # Formula probabilitatii binomiale
                    prob = math.comb(n, k) * (p**k) * ((1-p)**(n-k))
                    distributie.append(prob)
                    print(f"P(X = {k}) = {prob}")
                
                # Suma probabilitatilor de la 0 la x (echivalent cu bino.cdf)
                prob_x = sum(distributie[:x + 1])
                print(f"Probabilitatea totala este: {prob_x}")
                """;
        Value result = polyglot.eval("python", formula);
        polyglot.close();
    }

    public static void main(String[] args) {
        Context polyglot = Context.create();
        String nr = PythonDouaNumere();
        System.out.println(nr);
        nr = nr.replaceAll("[(,)]", "");//editeaza tuplul pentru a ramane doar 2 nr
        String[] a = nr.split(" ");
        PythonBinomial(Integer.parseInt(a[0]), Integer.parseInt(a[1]));
        polyglot.close();
    }
}