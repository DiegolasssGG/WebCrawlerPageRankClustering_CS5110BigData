/**
 * Code by: Diego Peña Sadornil
 * For: CS 5110 - Cloud Computing
 */
package project.Tools;

/**
 * io imports
 */
import java.io.FileInputStream;
import java.io.DataInputStream;
import java.io.IOException;
import java.io.EOFException;

public class Reader {

	private FileInputStream file;

	private DataInputStream reader;

	private String documentName;

	public Reader(String document){
		try {
			documentName = document;
			file = new FileInputStream(document);
			reader = new DataInputStream(file);
		} catch (IOException e){
			System.out.println("An error ocurred (Reader).");
			e.printStackTrace();
		}
	}

	public short readUShort() throws IOException{
		try {
			return (short) reader.readUnsignedShort();
		} catch(EOFException eofe) {
			return 0;
		} catch(IOException e) {
			throw new IOException(e);
		}
	}

	public short readShort() throws IOException{
		try {
			return reader.readShort();
		} catch(EOFException eofe) {
			return Short.MAX_VALUE;
		} catch(IOException e) {
			throw new IOException(e);
		}
	}

	public char readChar() throws IOException{
		try {
			return reader.readChar();
		} catch(EOFException eofe) {
			return 0;
		} catch(IOException e) {
			throw new IOException(e);
		}
	}

	public byte readByte() throws IOException{
		try {
			return reader.readByte();
		} catch(EOFException eofe) {
			return 0;
		} catch(IOException e) {
			throw new IOException(e);
		}
	}

	public String readString(int length) throws IOException{
		try {
			StringBuilder builder = new StringBuilder(length);
			for (short i = 0; i < length; i++){
				builder.append(readChar());
			}
			return new String(builder);
		} catch(EOFException eofe) {
			return null;
		} catch (IOException e){
			throw new IOException(e);
		}
	}

	public void closeFile() {
		try {
			file.close();
		} catch (IOException e){
			System.out.println("An error occurred closing "
					+ documentName + " (read).");
			e.printStackTrace();
		}
	}
}
