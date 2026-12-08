/**
 * Code by: Diego Peña Sadornil
 * For: CS 5110 - Cloud Computing
 */
package project.Tools;

/**
 * io imports
 */
import java.io.DataOutputStream;
import java.io.FileOutputStream;
import java.io.IOException;

public class Writer {

	private String documentName;

	private FileOutputStream file;

	private DataOutputStream writer;

	public Writer(String document){
     		try {
			documentName = document;
			file = new FileOutputStream(document);
			writer = new DataOutputStream(file);
		} catch (IOException e) {
			System.out.println("An error occurred (Writer).");
			e.printStackTrace();
		}
	}

	public void writeChar(char chr){
		try {
			writer.writeChar(chr);
		} catch(IOException e){
			System.out.println("An error occurred writing a char.");
			e.printStackTrace();
		}
	}

	public void writeShort(short shrt){
		try {
			writer.writeShort(shrt);
		} catch(IOException e){
			System.out.println("An error occurred writing a short.");
			e.printStackTrace();
		}
	}

	public void writeByte(byte bt){
		try {
			writer.writeByte(bt);
		} catch(IOException e){
			System.out.println("An error occurred writing a byte.");
			e.printStackTrace();
		}
	}

	public void writeString(String str){
		try {
			writer.writeChars(str);
		} catch(IOException e){
			System.out.println("An error occurred writing a string.");
			e.printStackTrace();
		}
	}

	public void closeFile(){
		try {
			file.close();
		} catch (IOException e){
			System.out.println("An error occurred closing "
					+ documentName + " (write).");
			e.printStackTrace();
		}
	}
}
