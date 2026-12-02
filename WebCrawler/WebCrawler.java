public class WebCrawler {
	public static void main(String[] args) {
		HTMLGetter getter = new HTMLGetter();
		getter.getHTML("https://en.wikipedia.org/wiki/Big_data");
	}
}
