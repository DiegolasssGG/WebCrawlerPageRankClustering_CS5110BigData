/**
 * Code by: Diego Peña Sadornil
 * For: CS 5110 - Cloud Computing
 */

/**
 * io imports
 */
import java.io.IOException;

/**
 * util imports
 */
import java.util.Scanner;
import java.util.Map;
import java.util.HashMap;

public class WebCrawler {
	
	private static final String wikiURLPrefix = "https://en.wikipedia.org/wiki/";

	private static String initialArticle;

	private static short maxArticles;

	private static Reader readerLinks;

	private static Reader readerNumeration;

	private static Writer writerLinks;

	private static Writer writerNumeration;

	private static Map<String, Short> idMap;

	private static short id;

	public WebCrawler(String initialArticle, short maxArticles) throws IOException{
		initialArticle = initialArticle;
		this.maxArticles = (short) (Short.MIN_VALUE + 
				((maxArticles > 0) ? maxArticles : 1));
		readerLinks = new Reader("articleLinks.bin");
		writerLinks = new Writer("articleLinks.bin");
		writerNumeration = new Writer("articleNumeration.bin");
		readerNumeration = new Reader("articleNumeration.bin");
		idMap = new HashMap<>();
		id = Short.MIN_VALUE + 1;		

		try {
			addArticle(initialArticle);
			crawlThroughArticles();
			closeFiles();
		} catch(IOException e){
			throw new IOException(e);
		}
	}

	private void crawlThroughArticles() throws IOException{
		try {
			String article;
			HTMLManager manager;
			while (id < Short.MAX_VALUE) {
				readerNumeration.readShort();
				byte length = readerNumeration.readByte();
				article = readerNumeration.readString(length);
				manager = new HTMLManager(article);
				checkMaxArticles();
				for (String idArticle : manager.getIDs()) {
					checkMaxArticles();
					addArticle(idArticle);
				}
			}
		} catch (IOException e) {
			System.out.println("An error occurred while crawling through articles");
			throw new IOException(e);
		} catch (MaxArticlesException e) {
			System.out.println("Max number of articles reached");
		}
	}

	private void addArticle(String article) {
		if (!idMap.containsKey(article)){
			writerNumeration.writeShort(id);
			writerNumeration.writeByte((byte) article.length());
			writerNumeration.writeString(article);
			idMap.put(article, id++);
		}
	}

	private void closeFiles() throws IOException{
		readerLinks.closeFile();
		readerNumeration.closeFile();
		writerLinks.closeFile();
		writerNumeration.closeFile();
	}

	private void checkMaxArticles() throws MaxArticlesException {
		if (id >= maxArticles){
			throw new MaxArticlesException("Max Number of Articles has been reached");
		}
	}
	
}
