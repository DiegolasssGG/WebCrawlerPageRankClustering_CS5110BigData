/**
 * Code by: Diego Peña Sadornil
 * For: CS 5110 - Cloud Computing
 */
package project.Tools;

/**
 * util imports
 */
import java.util.List;
import java.util.Set;

/**
 * io imports
 */
import java.io.FileWriter;
import java.io.IOException;

public class Drawer{

	private String[] colors;

	private List<Set<String>> clusters;

	public Drawer(List<Set<String>> clustersParam) {
		this.colors = new String[]{
			"lightblue",
			"lightgoldenrod1",
			"lightpink",
			"lightgreen",
			"plum"
		};
		this.clusters = clustersParam;
	}

	public void draw() throws IOException{
		try (FileWriter writer = new FileWriter("project/drawings/clusters.dot")) {
			writer.write("graph G {\n");

			writer.write(" layout=neato;\n");
			writer.write(" overlap=false;\n");
			writer.write(" spline=true;\n");
			writer.write("  node [shape=ellipse, style=filled, "
					+ "fontname=\"Arial\", fontsize=12];\n");
            		writer.write("  edge [color=gray50, penwidth=1.5];\n");
	
			for (int i = 0; i < clusters.size(); i++) {

        		        String color = this.colors[i % this.colors.length];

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
			writer.write("}\n");
            	}
		System.out.println("\nArchivo clusters.dot generado.");
	}
}
