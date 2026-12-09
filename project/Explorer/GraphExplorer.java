/**
 * Code by: Diego Peña Sadornil
 * For: CS 5110 - Cloud Computing
 */
package project.Explorer;

/**
 * tools imports
 */
import project.Tools.Loader;

/**
 * util imports
 */
import java.util.List;
import java.util.ArrayList;
import java.util.Map;
import java.util.HashMap;
import java.util.concurrent.TimeUnit;
import java.util.Random;

/**
 * io imports
 */
import java.io.IOException;

public class GraphExplorer {

	private String route;

	private short timeDelay;

	private Loader loader;

	private Map<Short, ArticleNode> articlesMap;

	private ArticleNode head;

	private boolean teleportation;

	private final float beta = 0.9f;

	public GraphExplorer(String routeParam, short timeDelayParam, boolean teleportationParam)
		       	throws IOException{
		try {
			this.route = routeParam;
			this.timeDelay = timeDelayParam;
			this.teleportation = teleportationParam;
			loader = new Loader(this.route);
			createMap(this.loader.getArticles());
			head = this.articlesMap.get(Short.MIN_VALUE + 1);
			createGraph();
			System.out.println(this.articlesMap.size());
		} catch (IOException e) {
			throw new IOException(e);
		}
	}

	private void createMap(char[][] cArray) {
		this.articlesMap = new HashMap<>();
                int length;
		short id = Short.MIN_VALUE+1;
                String article;
		for (char[] chrarr : cArray) {
                        length = chrarr.length;
                        while(length > 0 && chrarr[length - 1] == '\0') {
                                length--;
                        }
			article = new String(chrarr, 0, length);
			if (article.equals("")){
				break;
			}
			articlesMap.put(id++, new ArticleNode(article));
                }
	}

	private void createGraph() throws IOException{
		try {
			short[] link = loader.getNextLink();
			while (link[1] != Short.MAX_VALUE) {
				if(link[1] != Short.MIN_VALUE) {
					addEdge(link[0], link[1]);
				}
				link = this.loader.getNextLink();
			}
		} catch (IOException e) {
			throw new IOException(e);
		}	
	}

	private void addEdge(short id1, short id2){
		ArticleNode node1 = this.articlesMap.get(id1);
		node1.addDescendant(this.articlesMap.get(id2));
	}

	public void explore() {
		short articleID = Short.MIN_VALUE+1;
		ArticleNode node = this.articlesMap.get(articleID);
		Random rand = new Random();
		int index;
		try {
			while (node.getNumberOfDescendants() != 0) {
				System.out.println(node.getName());
				TimeUnit.MILLISECONDS.sleep(this.timeDelay);
				index = rand.nextInt(node.getNumberOfDescendants());
				node = node.getDescendant(index);
				if (this.teleportation) {
					node = randomize(rand, node);
				}
			}
		} catch (InterruptedException e) {
			System.out.println("An error occurred");
			e.printStackTrace();
		}
		System.out.println("We arrived to a dead end");
	}

	private ArticleNode randomize(Random rand, ArticleNode node){
		if (rand.nextFloat() > this.beta) {
		       System.out.println("Teleportation occurred!");
		       short key = (short) (
				       (Short.MIN_VALUE + 1) + rand.nextInt(this.articlesMap.size()));
		       return this.articlesMap.get(key);
		}
		return node;		
	}


	private class ArticleNode {

		private String name;

		private List<ArticleNode> descendants;

		public ArticleNode(String article){
			this.name = article;
			this.descendants = new ArrayList<>();
		}

		public void addDescendant(ArticleNode node){
			this.descendants.add(node);
		}

		public ArticleNode getDescendant(int index) {
			return this.descendants.get(index);
		}

		public int getNumberOfDescendants() {
			return this.descendants.size();
		}

		public String getName() {
			return this.name;
		}
		
	}
}
