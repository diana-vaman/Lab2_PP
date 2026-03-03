package org.example;
import org.graalvm.polyglot.Context;
import org.graalvm.polyglot.Value;

import java.util.*;

public class Main {
    //suma de control in Python
    private static int SumCRC(String token)
    {
        if(token==null || token.length()<2)
            return 0;
        Context polyglot = Context.newBuilder().allowAllAccess(true).build();
        String sir = token.substring(1,token.length()-1);//fara prima si ultima litera
        Value result =polyglot.eval("python","sum(ord(ch)*(i**4+i**2+1) for i, ch in enumerate (' " +sir+" '))");
        return result.asInt();
    }

    public static void main(String[] args) {
        //un context pentru evaluare elemente JS
        Context polyglot = Context.create();
        //array de string -uri
        Value array = polyglot.eval("js","[\"If\",\"we\",\"run\",\"the\",\"java\",\"avaj\",\"If\"]");

        Map<Integer, List<String>> perechi=new HashMap<>();
        for(int i=0; i<array.getArraySize();i++)
        {
            String element=array.getArrayElement(i).asString();
            //Java
            String result=element.toUpperCase();
            //Python
            int crc=SumCRC(result);
            //se construieste HashMap-ul, se adauga elementul in lista corespunzatoare
            //key are aceeasi valoare cu crc, construieste lista
            perechi.computeIfAbsent(crc,key->new ArrayList<>()).add(result);

        }
        for(Map.Entry<Integer,List<String>> entry: perechi.entrySet())
        {
            System.out.println(entry.getKey()+":"+entry.getValue());
        }

    }
}