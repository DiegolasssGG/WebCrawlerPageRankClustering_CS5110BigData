/**
 * Code by: Diego Peña Sadornil
 * For: CS 5110 - Cloud Computing
 */
package project.Tools;

/**
 * io imports
 */
import java.io.IOException;

public class Loader {

	private Reader readerLinks;

	private Reader readerNumeration;

	private char[][] articles;

	private short currArticle;

	public Loader(String route) throws IOException{
		try {
			this.readerLinks = new Reader(route+"/articleLinks.bin");
			this.readerNumeration = new Reader(route+"/articleNumeration.bin");

			this.articles = new char[(Short.MAX_VALUE << 1) + 1][256];
			this.currArticle = Short.MIN_VALUE;

			loadArticles();

		} catch (IOException e) {
			throw new IOException(e);
		}
	}

	private void loadArticles() throws IOException{
		char length;
		String article = "";
		int id = 0;
		try {
                        short idArticle = readerNumeration.readShort();
                        while (idArticle != Short.MAX_VALUE){
                                length = (char) (readerNumeration.readByte() & 0xFF);
                                article = readerNumeration.readString(length);
                                article.getChars(0, article.length(), this.articles[id++], 0);
				idArticle = readerNumeration.readShort();
                        }
                } catch (IOException e) {
			throw new IOException(e);
                } finally {
			readerNumeration.closeFile();
		}
	}

	public short[] getNextLink() throws IOException{
		short[] returnValue = new short[2];
		try {
			short firstValue = readerLinks.readShort();
			if (this.currArticle == Short.MIN_VALUE) {
				returnValue[0] = firstValue;
				returnValue[1] = readerLinks.readShort();
			} else if (firstValue == Short.MIN_VALUE){
				returnValue[0] = readerLinks.readShort();
				returnValue[1] = readerLinks.readShort();
			} else {
				returnValue[0] = this.currArticle;
				returnValue[1] = firstValue;
			}
			this.currArticle = returnValue[0];
			return returnValue;
		} catch (IOException e) {
			throw new IOException(e);
		}

	}

	public char[][] getArticles(){
		return this.articles;
	}
}
