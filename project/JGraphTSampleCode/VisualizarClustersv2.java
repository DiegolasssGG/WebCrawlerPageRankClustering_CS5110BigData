package project.JGraphTSampleCode;

import org.jgrapht.Graph;
import org.jgrapht.alg.clustering.LabelPropagationClustering;
import org.jgrapht.alg.interfaces.ClusteringAlgorithm;
import org.jgrapht.graph.DefaultEdge;
import org.jgrapht.graph.SimpleGraph;

import java.io.FileWriter;
import java.io.IOException;
import java.util.*;

public class VisualizarClustersv2 {

    public static void main(String[] args) throws IOException {

        // 1. Crear grafo
        Graph<String, DefaultEdge> grafo =
            new SimpleGraph<>(DefaultEdge.class);

        // Primera comunidad
        String[] grupoA = {"A1", "A2", "A3", "A4", "A5"};

        // Segunda comunidad
        String[] grupoB = {"B1", "B2", "B3", "B4", "B5"};

        // Añadir vértices
        for (String nodo : grupoA) {
            grafo.addVertex(nodo);
        }

        for (String nodo : grupoB) {
            grafo.addVertex(nodo);
        }

        // 2. Crear conexiones internas densas
        // Cada nodo de una comunidad se conecta
        // con todos los demás nodos de esa comunidad.

        crearComunidad(grafo, grupoA);
        crearComunidad(grafo, grupoB);

        // 3. Conectar las dos comunidades
        // Una única conexión entre ambos grupos.
        grafo.addEdge("A3", "B3");

        // 4. Ejecutar Label Propagation
        ClusteringAlgorithm.Clustering<String> clustering =
            new LabelPropagationClustering<>(grafo).getClustering();

        List<Set<String>> clusters = clustering.getClusters();

        // 5. Mostrar resultados
        System.out.println("================================");
        System.out.println("RESULTADO DEL CLUSTERING");
        System.out.println("================================");

        System.out.println("Número de nodos: " + grafo.vertexSet().size());
        System.out.println("Número de aristas: " + grafo.edgeSet().size());
        System.out.println("Número de clusters: " + clusters.size());

        Map<String, Integer> clusterPorNodo = new HashMap<>();

        for (int i = 0; i < clusters.size(); i++) {

            System.out.println(
                "Cluster " + (i + 1) + ": " + clusters.get(i)
            );

            for (String nodo : clusters.get(i)) {
                clusterPorNodo.put(nodo, i);
            }
        }

        // 6. Generar archivo DOT
        String[] colores = {
            "lightblue",
            "lightgoldenrod1",
            "lightpink",
            "lightgreen",
            "plum"
        };

        try (FileWriter writer = new FileWriter("clusters.dot")) {

            writer.write("graph G {\n");

            writer.write("  layout=neato;\n");
            writer.write("  overlap=false;\n");
            writer.write("  splines=true;\n");
            writer.write("  node [shape=ellipse, style=filled, "
                + "fontname=\"Arial\", fontsize=12];\n");
            writer.write("  edge [color=gray50, penwidth=1.5];\n");

            // Crear una región visual por cada cluster
            for (int i = 0; i < clusters.size(); i++) {

                String color = colores[i % colores.length];

                writer.write("\n  subgraph cluster_" + i + " {\n");

                writer.write("    label=\"Cluster " + (i + 1) + "\";\n");
                writer.write("    style=filled;\n");
                writer.write("    color=\"" + color + "\";\n");
                writer.write("    fillcolor=\"" + color + "\";\n");
                writer.write("    penwidth=2;\n");

                for (String nodo : clusters.get(i)) {

                    writer.write(
                        "    \"" + nodo + "\" "
                        + "[fillcolor=\"" + color + "\"];\n"
                    );
                }

                writer.write("  }\n");
            }

            // Dibujar todas las conexiones del grafo
            for (DefaultEdge edge : grafo.edgeSet()) {

                String origen = grafo.getEdgeSource(edge);
                String destino = grafo.getEdgeTarget(edge);

                boolean interCluster =
                    !Objects.equals(
                        clusterPorNodo.get(origen),
                        clusterPorNodo.get(destino)
                    );

                if (interCluster) {
                    writer.write(
                        "  \"" + origen + "\" -- \"" + destino
                        + "\" [color=red, penwidth=3];\n"
                    );
                } else {
                    writer.write(
                        "  \"" + origen + "\" -- \"" + destino + "\";\n"
                    );
                }
            }

            writer.write("}\n");
        }

        System.out.println("\nArchivo clusters.dot generado.");
    }

    // Crear una comunidad completamente conectada
    private static void crearComunidad(
        Graph<String, DefaultEdge> grafo,
        String[] nodos
    ) {

        for (int i = 0; i < nodos.length; i++) {

            for (int j = i + 1; j < nodos.length; j++) {

                grafo.addEdge(nodos[i], nodos[j]);
            }
        }
    }
}

