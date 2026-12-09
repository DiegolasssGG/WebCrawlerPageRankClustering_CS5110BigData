/**
 * Code by: Diego Peña Sadornil
 * For: CS 5110 - Cloud Computing
 */
package project;

/**
 * explorer imports
 */
import project.Explorer.GraphExplorer;

/**
 * io imports
 */
import java.io.IOException;

public class ExecuteLinkAnalysis {

	public static void main(String[] args) throws IOException{
		String route = "../project/binFiles/";
		if (args.length > 0 && !args[0].equals("")) {
			route = args[0];
		}
		System.out.println("Route used for data:" + route);
		short timeDelay = 500;
		if (args.length > 1 && !args[1].equals("")) {
			try {
				timeDelay = Short.parseShort(args[1]);
			} catch (NumberFormatException e){
				timeDelay = 500;
			}
		}
		System.out.println("Time delay used (ms):" + timeDelay);
		boolean teleportation = true;
		if (args.length > 2 && !args[2].equals("")) {
			teleportation = args[2].toLowerCase().equals("true");
		}
		System.out.println("Teleportation activated:" + teleportation);
		try {	
			GraphExplorer explorer = new GraphExplorer(route, timeDelay, teleportation);
			explorer.explore();
		} catch (IOException e) {
			throw new IOException(e);
		}

	}

}
