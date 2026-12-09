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
                String route = "../project/binFiles/";
		if (args.length != 0 && !args[0].equals("")){
			route = args[0];
		}	
		System.out.println("Reading from:" + route);
		Reader allArticlesReader = new Reader(route + "articleNumeration.bin");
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
