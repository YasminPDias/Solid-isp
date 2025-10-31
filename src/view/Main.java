package view;

import model.Fax;
import model.Flaxable;
import model.IODevice;
import model.MultiFunctionalPrinter;
import model.Print;
import model.StandardPrinter;

public class Main {
	
	public static void main(String[] args) {
		String content = "Conteúdo para operação de I/O";
		IODevice device = new MultiFunctionalPrinter();
		Flaxable fax = new Fax(); 
		Print print = new StandardPrinter();
		
		fax(fax, content);
		print(print,content);
		scann(device,content);
		xerox(device,content);
	}
	
	private static void fax(Flaxable device, String content) {
		device.faxDocument(content);
	}
	
	private static void print(Print device, String content) {
		device.printDocument(content);
	}
	
	private static void scann(IODevice device, String content) {
		device.scanDocument(content);
	}
	
	private static void xerox(IODevice device, String content) {
		device.xeroxDocument(content);
	}
}
