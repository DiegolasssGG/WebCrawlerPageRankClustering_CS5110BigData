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

/**
 * util imports
 */
import java.util.List;
import java.util.ArrayList;

class LinksReader{

	public static void main(String[] args){

		Reader linksReader = new Reader("project/binFiles/articleLinks.bin");
		short link = 0;
		List<Short> list;
		int totalEdgesToNonLeafs = 0;
		try {
			short id = linksReader.readShort();
			while (id != Short.MAX_VALUE){
				list = new ArrayList<>();
				System.out.print("" + id + "->");
				link = linksReader.readShort();
				while(link != Short.MIN_VALUE && link != Short.MAX_VALUE){
					System.out.print(link+",");
					link = linksReader.readShort();
					if(link < id && link != Short.MIN_VALUE){
						list.add(link);
						totalEdgesToNonLeafs++;
					}
				}
				System.out.println(list);
				System.out.println('\n');
				id = linksReader.readShort();
			}
		} catch (EOFException e) {
			System.out.println("Reading finalized");
		} catch (IOException e) {
			System.out.println("An error occurred while reading");
		} finally {
			System.out.println("Total edges to non leafs:" + totalEdgesToNonLeafs);
		}
	}

}
