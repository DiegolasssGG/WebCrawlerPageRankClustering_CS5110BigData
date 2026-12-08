package project.JGraphTSampleCode;

import org.jgrapht.Graph;
import org.jgrapht.alg.clustering.LabelPropagationClustering;
import org.jgrapht.alg.interfaces.ClusteringAlgorithm;
import org.jgrapht.graph.DefaultEdge;
import org.jgrapht.graph.SimpleGraph;
import org.jgrapht.nio.Attribute;
import org.jgrapht.nio.DefaultAttribute;
import org.jgrapht.nio.dot.DOTExporter;

import java.io.FileWriter;
import java.io.IOException;
import java.util.*;

public class VisualizarClusters {
    public static void main(String[] args) throws IOException {
        Graph<String, DefaultEdge> grafo = new SimpleGraph<>(DefaultEdge.class);
        // ... (Agrega tus vértices y aristas aquí) ...
        grafo.addVertex("A1"); grafo.addVertex("A2"); grafo.addEdge("A1", "A2");
        grafo.addVertex("B1"); grafo.addVertex("B2"); grafo.addEdge("B1", "B2");
        grafo.addEdge("A2", "B1");

        // 1. Ejecutar LabelPropagationClustering
        ClusteringAlgorithm.Clustering<String> clustering = 
            new LabelPropagationClustering<>(grafo).getClustering();

        // 2. Mapear cada nodo a un color según su cluster
        String[] paletaColores = {"lightblue", "lightgreen", "salmon", "gold", "violet"};
        Map<String, String> colorPorNodo = new HashMap<>();
        
        List<Set<String>> clusters = clustering.getClusters();
        for (int i = 0; i < clusters.size(); i++) {
            String color = paletaColores[i % paletaColores.length];
            for (String nodo : clusters.get(i)) {
                colorPorNodo.put(nodo, color);
            }
        }

        // 3. Configurar el exportador DOT con atributos visuales
        DOTExporter<String, DefaultEdge> exporter = new DOTExporter<>(v -> v);
        exporter.setVertexAttributeProvider(v -> {
            Map<String, Attribute> attrs = new LinkedHashMap<>();
            attrs.put("label", DefaultAttribute.createAttribute(v));
            attrs.put("style", DefaultAttribute.createAttribute("filled"));
            attrs.put("fillcolor", DefaultAttribute.createAttribute(colorPorNodo.getOrDefault(v, "white")));
            return attrs;
        });

        // 4. Guardar el archivo .dot
        exporter.exportGraph(grafo, new FileWriter("clusters.dot"));
        System.out.println("Archivo clusters.dot generado con éxito.");
    }
}
