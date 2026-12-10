package pt.unips.tapoo;

import com.brunomnsilva.smartgraph.graph.Graph;
import com.brunomnsilva.smartgraph.graph.GraphEdgeList;
import com.brunomnsilva.smartgraph.graph.Vertex;
import com.brunomnsilva.smartgraph.graphview.SmartCircularSortedPlacementStrategy;
import com.brunomnsilva.smartgraph.graphview.SmartGraphPanel;
import javafx.application.Application;
import javafx.scene.Scene;
import javafx.scene.control.Button;
import javafx.scene.control.ToolBar;
import javafx.scene.layout.BorderPane;
import javafx.stage.Stage;
import pt.unips.tapoo.Model.*;

import java.util.List;

public class GraphAppTests extends Application {

    @Override
    public void start(Stage stage) {
        /*
        Generator g1 = new Generator(Tension.KV_15, 50);
        Customer c1 = new Customer(Tension.KV_0_4, 2);
        Substation s1 = new Substation(List.of(Tension.KV_15, Tension.KV_0_4), 100);

        Graph<ElectricalComponent, PowerLine<String, ElectricalComponent>> graph =
                new GraphEdgeList<>();

        Vertex<ElectricalComponent> vg = graph.insertVertex(g1);
        Vertex<ElectricalComponent> vs = graph.insertVertex(s1);
        Vertex<ElectricalComponent> vc = graph.insertVertex(c1);

        PowerLine<String, ElectricalComponent> l1 = new PowerLine<>("L1", vg, vs);
        PowerLine<String, ElectricalComponent> l2 = new PowerLine<>("L2", vs, vc);

        graph.insertEdge(vg, vs, l1);
        graph.insertEdge(vs, vc, l2);

        runTests(g1, c1, s1, l1, vg, vc);

        SmartGraphPanel<ElectricalComponent, PowerLine<String, ElectricalComponent>> graphView =
                new SmartGraphPanel<>(graph, new SmartCircularSortedPlacementStrategy());

        Button addCustomerButton = new Button("Novo consumidor");
        addCustomerButton.setOnAction(event -> {
            // valores fixos, só para teste: 0,4 kV e 1 MW
            graph.insertVertex(new Customer(Tension.KV_0_4, 1));
            graphView.update();
        });

        ToolBar bottomBar = new ToolBar(addCustomerButton);

        BorderPane root = new BorderPane();
        root.setCenter(graphView);
        root.setBottom(bottomBar);

        stage.setTitle("Rede elétrica - testes");
        stage.setScene(new Scene(root, 800, 600));
        stage.show();

        // tem de ser chamado depois de a janela estar visível
        graphView.init();

        // Descomentar para o layout automático
        //graphView.setAutomaticLayout(true);
    }

    private void runTests(Generator g1, Customer c1, Substation s1,
                          PowerLine<String, ElectricalComponent> line,
                          Vertex<ElectricalComponent> vg,
                          Vertex<ElectricalComponent> vc) {
        System.out.println("--- IDs ---");
        System.out.println(g1 + " " + c1 + " " + s1); // G1 C1 S1

        System.out.println("--- Tensões ---");
        System.out.println(g1.supportsTension(Tension.KV_15));  // true
        System.out.println(g1.supportsTension(Tension.KV_60));  // false
        System.out.println(s1.supportsTension(Tension.KV_0_4)); // true

        s1.addSupportedTension(Tension.KV_60);
        System.out.println(s1.supportsTension(Tension.KV_60));  // true

        System.out.println("--- Valores inválidos ---");
        try {
            new Generator(Tension.KV_15, -5);
            System.out.println("FALHOU: aceitou potência negativa");
        } catch (IllegalArgumentException e) {
            System.out.println("OK: " + e.getMessage());
        }
        System.out.println(new Generator(Tension.KV_60, 10)); // G2

        System.out.println("--- Linha ---");
        System.out.println(line);              // L1
        System.out.println(line.contains(vg)); // true
        System.out.println(line.contains(vc)); // false
        System.out.println(line.vertices()[1].element()); // S1

         */
    }


}