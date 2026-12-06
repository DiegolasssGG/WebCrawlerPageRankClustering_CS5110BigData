/**
 * Code by: Diego Peña Sadornil
 * For: CS 5110 - Cloud Computing
 */

/**
 * io imports
 */
import java.io.DataOutputStream;
import java.io.FileOutputStream;
import java.io.IOException;

class Writer {

	private String documentName;

	private FileOutputStream file;

	private DataOutputStream writer;

	Writer(String document){
     		try {
			documentName = document;
			file = new FileOutputStream(document);
			writer = new DataOutputStream(file);
		} catch (IOException e) {
			System.out.println("An error occurred (Writer).");
			e.printStackTrace();
		}
	}

	void writeChar(char chr){
		try {
			writer.writeChar(chr);
		} catch(IOException e){
			System.out.println("An error occurred writing a char.");
			e.printStackTrace();
		}
	}

	void writeShort(short shrt){
		try {
			writer.writeShort(shrt);
		} catch(IOException e){
			System.out.println("An error occurred writing a short.");
			e.printStackTrace();
		}
	}

	void writeByte(byte bt){
		try {
			writer.writeByte(bt);
		} catch(IOException e){
			System.out.println("An error occurred writing a byte.");
			e.printStackTrace();
		}
	}

	void writeString(String str){
		try {
			writer.writeChars(str);
		} catch(IOException e){
			System.out.println("An error occurred writing a string.");
			e.printStackTrace();
		}
	}

	void closeFile(){
		try {
			file.close();
		} catch (IOException e){
			System.out.println("An error occurred closing "
					+ documentName + " (write).");
			e.printStackTrace();
		}
	}
}
