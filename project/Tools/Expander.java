/**
 * Code by: Diego Peña Sadornil
 * For: CS 5110 - Cloud Computing
 */
package project.Tools;

/**
 * util imports
 */
import java.util.Map;
import java.util.HashMap;

/**
 * io imports
 */
import java.io.IOException;

public class Expander {

	private Reader reader;

	private Writer writer;

	private Map<String, Short> map;

	public Expander(Map<String, Short> idMap, Reader readerNumeration, Writer writerLinks) {
		this.map = idMap;
		this.reader = readerNumeration;
		this.writer = writerLinks;
	}

	public void expand() throws IOException{
		try {
                        String article;
                        HTMLManager manager;
			char length;
			short fatherID = this.reader.readShort()
				, childID;
                        while (fatherID != Short.MAX_VALUE) {
                                length = (char) (this.reader.readByte() & 0xFF);
                                article = this.reader.readString(length);
                                addLink(fatherID);
                                manager = new HTMLManager(article);
                                if (manager.getIDs() != null){
                                        for (String idArticle : manager.getIDs()) {
                                                childID = map.getOrDefault(
								idArticle, Short.MIN_VALUE);
						if (childID != Short.MIN_VALUE) {
							addLink(childID);
						}
                                        }
                                }
                                addLink(Short.MIN_VALUE);
                                fatherID = this.reader.readShort();
                        }
                } catch (IOException e) {
                        System.out.println("An error occurred while crawling through articles");
                        throw new IOException(e);
                }
	}

	private void addLink(short idArticle) {
		writer.writeShort(idArticle);
	}
}
