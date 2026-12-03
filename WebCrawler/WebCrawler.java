/**
 * Code by: Diego Peña Sadornil
 * For: CS 5110 - Cloud Computing
 */

public class WebCrawler {
	
	private static final String wikiURLPrefix = "https://en.wikipedia.org/wiki/";

	public static void main(String[] args) {
		String initialArticle = "Big_data";
		HTMLManager manager = new HTMLManager(wikiURLPrefix + initialArticle);
		for (String url : manager.getURLS()){
			System.out.println(url);
		}
		System.out.println(manager.getTitle());
	}
}
