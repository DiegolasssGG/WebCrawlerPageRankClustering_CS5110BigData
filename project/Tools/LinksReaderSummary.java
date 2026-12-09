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
		String route = "../project/binFiles/";
		if (args.length > 0 && !args[0].equals("")){
			route = args[0];
		}
		System.out.println("Reading from:" + route);
		Reader linksReader = new Reader(route + "articleLinks.bin");
		short link = 0;
		int totalEdges = 0;
		int totalEdgesToNonLeafs = 0;
		short totalIds = 0;
		try {
			short id = linksReader.readShort();
			while (id != Short.MAX_VALUE){
				totalIds++;
				link = linksReader.readShort();
				while(link != Short.MIN_VALUE && link != Short.MAX_VALUE){
					link = linksReader.readShort();
					if(link < id && link != Short.MIN_VALUE){
						totalEdgesToNonLeafs++;
					}
					totalEdges++;
				}
				id = linksReader.readShort();
			}
		} catch (EOFException e) {
			System.out.println("Reading finalized");
		} catch (IOException e) {
			System.out.println("An error occurred while reading");
		} finally {
			System.out.println("Total non-leaf articles:" + totalIds);
			System.out.println("Total edges:" + totalEdges);
			System.out.println("Total edges to non leafs:" + totalEdgesToNonLeafs);
		}
	}

}
