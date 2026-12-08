/**
 * Code by: Diego Peña Sadornil
 * For: CS 5110 - Cloud Computing
 */
package project.Tools;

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

	private static final String wikiLink = "https://en.wikipedia.org/wiki/";

	private static final Pattern hrefMatch = Pattern.compile(
			"(<a((href\\s*=\\s*\"" + wikiLink
			+ "([^\"]*)\")|(?!href)[^>])*>)|(<!---((?!-->).)*-->)|(<[^>]*>)|([^<]+)");
	
	private static final Pattern titleMatch = Pattern.compile(
			"<title>((?!</title>).*)</title>");

	private List<String> ids;
	
	private String articleID;

	public HTMLManager(String articleID) {
		String htmlCode = getHTML(wikiLink+articleID);
		this.ids = parseIDs(htmlCode);
		this.articleID = articleID;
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
		} catch (Exception ex ) {
			// ex.printStackTrace(); // articl not found
		}
		return content;
	}

	private List<String> parseIDs(String HTML) {
		if (HTML == null){
			return null;
		}
		Matcher matcher = hrefMatch.matcher(HTML);
		List<String> list = new ArrayList<String>();
		String href;
		while (matcher.find()) {
			href = matcher.group(4);
			if (href != null) {
				list.add(href);
			}
		}
		return list;
	}

	public List<String> getIDs(){
		return this.ids;
	}

	public String getArticleID(){
		return this.articleID;
	}

}
