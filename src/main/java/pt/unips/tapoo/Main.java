package pt.unips.tapoo;

import javafx.application.Application;
import pt.unips.tapoo.Model.Customer;
import pt.unips.tapoo.Model.Generator;
import pt.unips.tapoo.Model.Substation;
import pt.unips.tapoo.Model.Tension;

import java.util.List;

public class Main {
    // Doesn't extend Application so it also launches from the plain classpath
    public static void main(String[] args)
    {
        Application.launch(GraphAppTests.class, args);
        //Testes de estrutura
        Generator g1 = new Generator(Tension.KV_15, 50);
        Customer c1 = new Customer(Tension.KV_0_4, 2);
        Customer c2 = new Customer(Tension.KV_0_4, 3);

        Substation s1 = new Substation(List.of(Tension.KV_15, Tension.KV_0_4), 100);

        System.out.println("IDs:");
        System.out.println(g1.getId());
        System.out.println(c1.getId());
        System.out.println(c2.getId());
        System.out.println(s1.getId());
        System.out.println("Tensões");
        System.out.println(g1.supportsTension(Tension.KV_15));
        System.out.println(g1.supportsTension(Tension.KV_60));
        System.out.println(s1.supportsTension(Tension.KV_0_4));
    }
}
