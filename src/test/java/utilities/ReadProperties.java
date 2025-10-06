package utilities;

import java.io.FileInputStream;
import java.io.FileNotFoundException;
import java.io.IOException;
import java.util.Properties;

import baseclass.Baseclass;


public class ReadProperties extends Baseclass {
	FileInputStream fis;
public String fetchProperties(String key)  {
	try {
	 fis=new FileInputStream("./Data/PropertyFile.properties");
	}
	catch(FileNotFoundException e) {
		e.printStackTrace();
	}
	Properties pobj=new Properties();
	try {
		pobj.load(fis);
	}
	catch(IOException e){
		e.printStackTrace();
	}
 	
 	String data=pobj.getProperty(key);
	return data;
}
public static void main(String args[]) {
	ReadProperties read=new ReadProperties();
	//read.fetchProperties("URL");
	System.out.println(read.fetchProperties("Password"));
}
}
