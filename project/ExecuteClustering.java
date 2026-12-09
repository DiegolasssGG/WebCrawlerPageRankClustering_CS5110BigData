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
		double startTime, endTime, total;
		try {
			startTime = System.currentTimeMillis();
			String route = "../project/binFiles";
			if (args.length > 0 && !args[0].equals("")) {
				route = args[0];
			}
			System.out.println("Clustering files from:" + route);
			Loader loader = new Loader(route);
			Cluster cluster = new Cluster(loader.getArticles());
			addLinksToCluster(loader, cluster);
			cluster.cluster();
			cluster.showClusterResults();
			Drawer drawer = new Drawer(cluster.getClusters());
			drawer.draw();
			endTime = System.currentTimeMillis();
			total = ((endTime - startTime) / 1000d);
			System.out.println("That took " + total + " seconds.");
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
