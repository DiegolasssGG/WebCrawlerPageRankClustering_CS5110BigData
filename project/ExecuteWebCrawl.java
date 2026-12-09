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
 * WebCrawl imports
 */
import project.WebCrawl.WebCrawler;

public class ExecuteWebCrawl {

        public static void main(String[] args) {
		int maxArticles = 100;
		if (args.length > 0){
			try {
				maxArticles = Integer.parseInt(args[0]);
			} catch (NumberFormatException e) {
				maxArticles = 100;
			}
		}
		System.out.println("Max articles:" + maxArticles);
                boolean expand = false;
		if (args.length > 1){
			expand = "true".equals(args[1].toLowerCase());
		}
		System.out.println("Expansion:" + expand);
		String initialArticle = "Big_data";
		double startTime, endTime, total;
		try {
			startTime = System.currentTimeMillis();
			WebCrawler crawler = new WebCrawler(initialArticle, maxArticles, expand);
			endTime = System.currentTimeMillis();
			total = ((endTime - startTime) / 1000d);
			System.out.println("That took " + total + " seconds");
		} catch (IOException e) {
			System.out.println("An IOException has occurred");
			e.printStackTrace();
		}
	}

}
