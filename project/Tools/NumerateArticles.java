/**
 * Code by: Diego Peña Sadornil
 * For: CS 5110 - Cloud Computing
 */
package project.Tools;

/**
 * io imports
 */
import java.io.IOException;

class NumerateArticles {

	public static void main(String[] args){
                Reader allArticlesReader = new Reader("project/binFiles/articleNumeration.bin");
                byte length;
                String article = "";
                try {
                	short idArticle = allArticlesReader.readShort();
                        while (idArticle != Short.MAX_VALUE){
                                length = allArticlesReader.readByte();
                                article = allArticlesReader.readString(length);
                                System.out.println("" + idArticle + "-" + article);
                                idArticle = allArticlesReader.readShort();
                        }
                } catch (IOException e) {
                	System.out.println("An error occurred");
			e.printStackTrace();
		}
	}

}
