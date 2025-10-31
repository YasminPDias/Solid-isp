package model;

// Interface para equipamentos de I/O 
public interface IODevice {

	void scanDocument(String content);

	void xeroxDocument(String content);
}