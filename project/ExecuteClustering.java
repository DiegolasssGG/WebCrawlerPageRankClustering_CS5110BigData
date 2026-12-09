/**
 * Code by: Diego Peña Sadornil
 * For: CS 5110 - Cloud Computing
 */
package project;

/**
 * io imports
 */
import java.io.IOException;

/**
 * tools imports
 */
import project.Tools.Loader;
import project.Tools.Drawer;
import project.Cluster.Cluster;

public class ExecuteClustering {
	
	public static void main(String[] args) throws IOException{
		try {
			Loader loader = new Loader("project/binCopies/500SampleExpanded");
			Cluster cluster = new Cluster(loader.getArticles());
			addLinksToCluster(loader, cluster);
			cluster.cluster();
			cluster.showClusterResults();
			Drawer drawer = new Drawer(cluster.getClusters());
			drawer.draw();
		} catch (IOException e) {
			throw new IOException(e);
		}
	}

	private static void addLinksToCluster(Loader loader, Cluster cluster) throws IOException{
		try {
			short[] link = loader.getNextLink();
			while (link[1] != Short.MAX_VALUE){
				if (link[1] != Short.MIN_VALUE) {
					cluster.addEdge(link[0], link[1]);
				}
				link = loader.getNextLink();
			}
		} catch (IOException e) {
			throw new IOException(e);
		}
	}
}
