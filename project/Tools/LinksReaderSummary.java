/**
 * Code by: Diego Peña Sadornil
 * For: CS 5110 - Cloud Computing
 */
package project.Tools;

/**
 * io imports
 */
import java.io.EOFException;
import java.io.IOException;

class LinksReaderSummary{

	public static void main(String[] args){

		Reader linksReader = new Reader("project/binFiles/articleLinks.bin");
		short link = 0;
		int totalEdgesToNonLeafs = 0;
		short totalIds = 1;
		try {
			short id = linksReader.readShort();
			while (id != Short.MAX_VALUE){
				link = linksReader.readShort();
				while(link != Short.MIN_VALUE && link != Short.MAX_VALUE){
					link = linksReader.readShort();
					if(link < id && link != Short.MIN_VALUE){
						totalEdgesToNonLeafs++;
					}
				}
				id = linksReader.readShort();
				totalIds += 1;
			}
		} catch (EOFException e) {
			System.out.println("Reading finalized");
		} catch (IOException e) {
			System.out.println("An error occurred while reading");
		} finally {
			System.out.println("Total articles:" + totalIds);
			System.out.println("Total edges to non leafs:" + totalEdgesToNonLeafs);
		}
	}

}
