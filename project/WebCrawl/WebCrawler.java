/**
 * Code by: Diego Peña Sadornil
 * For: CS 5110 - Cloud Computing
 */
package project.WebCrawl;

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

/**
 * tools import
 */
import project.Tools.Reader;
import project.Tools.Writer;
import project.Tools.Expander;
import project.Tools.HTMLManager;

/**
 * exceptions import
 */
import project.Exceptions.MaxArticlesException;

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

	public WebCrawler(String initialArticle, int maxArticlesParam, boolean expand)
		       	throws IOException{
		initialArticle = initialArticle;
		if (maxArticlesParam >= Short.MAX_VALUE) {
			maxArticlesParam = Short.MAX_VALUE * 2;
		} else if (maxArticlesParam <= 0) {
			maxArticlesParam = 1;
		}
		this.maxArticles = (short) (Short.MIN_VALUE + maxArticlesParam);
		readerLinks = new Reader("../project/binFiles/articleLinks.bin");
		writerLinks = new Writer("../project/binFiles/articleLinks.bin");
		writerNumeration = new Writer("../project/binFiles/articleNumeration.bin");
		readerNumeration = new Reader("../project/binFiles/articleNumeration.bin");
		idMap = new HashMap<>();
		id = Short.MIN_VALUE + 1;		
		Expander expander;

		try {
			addArticle(initialArticle);

			//First we crawl throught the articles
			crawlThroughArticles();

			//Then we connect the nodes
			if (expand) {
				expander = new Expander(idMap, readerNumeration, writerLinks);
				expander.expand();
			}
			

		} catch(IOException e){
			throw new IOException(e);
		} finally {
			closeFiles();
		}
	}

	private void crawlThroughArticles() throws IOException{
		try {
			String article;
			HTMLManager manager;
			char length;
			while (id < Short.MAX_VALUE - 1) {
				readerNumeration.readShort();
				length = (char) (readerNumeration.readByte() & 0xFF);
				article = readerNumeration.readString(length);
				addLink(article);
				manager = new HTMLManager(article);
				checkMaxArticles();
				if (manager.getIDs() != null){
					for (String idArticle : manager.getIDs()) {
						addArticle(idArticle);
						addLink(idArticle);
						checkMaxArticles();
					}
				}
				closeLinks();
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
		//else { System.out.println(article + " DUPLICATE ARTICLE!!!"); }
	}

	private void closeFiles() throws IOException{
		readerLinks.closeFile();
		readerNumeration.closeFile();
		writerLinks.closeFile();
		writerNumeration.closeFile();
	}

	private void checkMaxArticles() throws MaxArticlesException {
		if (id > maxArticles){
			throw new MaxArticlesException("Max Number of Articles has been reached");
		}
	}

	private void addLink(String idArticle) {
		writerLinks.writeShort(idMap.get(idArticle));
	}

	private void closeLinks() {
		writerLinks.writeShort(Short.MIN_VALUE);
	}
}
