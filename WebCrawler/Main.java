/**
 * Code by: Diego Peña Sadornil
 * For: CS 5110 - Cloud Computing
 */

/**
 * io imports
 */
import java.io.IOException;

public class Main {

        public static void main(String[] args) {
		short maxArticles = (short) 250;
                String initialArticle = "Big_data";
		try {
			WebCrawler crawler = new WebCrawler(initialArticle, maxArticles);
		} catch (IOException e) {
			System.out.println("An IOException has occurred");
			e.printStackTrace();
		}
	}

}
