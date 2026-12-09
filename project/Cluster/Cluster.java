/**
 * Code by: Diego Peña Sadornil
 * For: CS 5110 - Cloud Computing
 */
package project.Cluster;

/**
 * jgrapht imports
 */
import org.jgrapht.Graph;
import org.jgrapht.alg.clustering.LabelPropagationClustering;
import org.jgrapht.alg.interfaces.ClusteringAlgorithm;
import org.jgrapht.graph.DefaultEdge;
import org.jgrapht.graph.Pseudograph;

/**
 * util imports
 */
import java.util.List;
import java.util.ArrayList;
import java.util.Set;

public class Cluster {

	private List<String> articles;
	
	private Graph<String, DefaultEdge> graph;

	private ClusteringAlgorithm.Clustering<String> clustering;

	private List<Set<String>> clusters;

	public Cluster(char[][] cArray) {
		this.articles = new ArrayList<>(cArray.length);
		int length;
		for (char[] chrarr : cArray) {
			length = chrarr.length;
			while(length > 0 && chrarr[length - 1] == '\0') {
				length--;
			}
			articles.add(new String(chrarr, 0, length));
		}
		this.graph = new Pseudograph<>(DefaultEdge.class);
		for (String str : this.articles) {
			graph.addVertex(str);
		}
	}

	public void addEdge(short id1, short id2) {
		this.graph.addEdge(
				this.articles.get(id1 - Short.MIN_VALUE),
			       	this.articles.get(id2 - Short.MIN_VALUE));
	}

	public void cluster(){
		this.clustering = new LabelPropagationClustering<>(graph).getClustering();
		this.clusters = clustering.getClusters();
	}

	public void showClusterResults() {
		System.out.println("Number of nodes: " + (graph.vertexSet().size() - 1));
		System.out.println("Number of edges: " + graph.edgeSet().size());
		System.out.println("Number of clusters: " + clusters.size());
	}

	public List<String> getArticles() {
		return this.articles;
	}

	public List<Set<String>> getClusters() {
		return this.clusters;
	}

}
