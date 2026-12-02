import java.util.Scanner;
import java.net.URL;
import java.net.URLConnection;

public class HTMLGetter {
	public void getHTML(String url) {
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
		System.out.println(content);
	}
}
