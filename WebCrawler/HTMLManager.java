/**
 * Code by: Diego Peña Sadornil
 * For: CS 5110 - Cloud Computing
 */

/**
 * util imports
 */
import java.util.Scanner;
import java.util.List;
import java.util.regex.Matcher;
import java.util.regex.Pattern;
import java.util.ArrayList;

/**
 * net imports
 */
import java.net.URL;
import java.net.URLConnection;

public class HTMLManager {

	private static final Pattern hrefMatch = Pattern.compile(
			"(<a((href\s*=\s*\"([^\"]*)\")|(?!href)[^>])*>)|(<!---((?!-->).)*-->)|(<[^>]*>)|([^<]+)");
	
	private static final Pattern titleMatch = Pattern.compile(
			"<title>((?!</title>).*)</title>");

	private List<String> urls;
	
	private String title;

	public HTMLManager(String url) {
		String htmlCode = getHTML(url);
		this.urls = parseURLS(htmlCode);
		this.title = parseArticleTitle(htmlCode);
	}

	private String getHTML(String url) {
		String content = null;
		URLConnection connection = null;
		try {
			connection = new URL(url).openConnection();
			connection.addRequestProperty("User-Agent",
					"Mozilla/4.0 (compatible; MSIE 6.0; Windows NT 5.0)");
			Scanner scanner = new Scanner(connection.getInputStream());
			scanner.useDelimiter("\\Z");
			content = scanner.next();
			scanner.close();
		} catch ( Exception ex ) {
			ex.printStackTrace();
		}
		return content;
	}

	private List<String> parseURLS(String HTML) {
		Matcher matcher = hrefMatch.matcher(HTML);
		List<String> list = new ArrayList<String>();
		String href;
		String wikiURLMatch = "https://en.wikipedia.org/wiki/";
		short matchLength = (short) wikiURLMatch.length();
		while (matcher.find()) {
			href = matcher.group(4);
			if (href != null && href.length() >= matchLength && 
					href.substring(0,matchLength).equals(wikiURLMatch)) {
				list.add(href);
			}
		}
		return list;
	}

	private String parseArticleTitle(String HTML) {
		Matcher matcher = titleMatch.matcher(HTML);
		matcher.find();
		return trimTitle(matcher.group(1));
	}

	private String trimTitle(String title){
		return title.substring(0, title.length() - 12);
	}

	public List<String> getURLS(){
		return this.urls;
	}

	public String getTitle(){
		return this.title;
	}

}
