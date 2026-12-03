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
	
	public String getHTML(String url) {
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
		System.out.println(content.substring(50000, 60000));
		return content;
	}

	public List<String> getURLS(String HTML) {
		Matcher matcher = hrefMatch.matcher(HTML);
		while (matcher.find()) {
			if (matcher.group(4) != null) {
				System.out.println(matcher.group(4));
			}
		}
		return null;
	}
}
