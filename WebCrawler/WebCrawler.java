/**
 * Code by: Diego Peña Sadornil
 * For: CS 5110 - Cloud Computing
 */

public class WebCrawler {
	public static void main(String[] args) {
		HTMLManager manager = new HTMLManager();
		String htmlCode = manager.getHTML("https://en.wikipedia.org/wiki/Big_data");
		System.out.println(manager.getURLS(htmlCode));
	}
}
