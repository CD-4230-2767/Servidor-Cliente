/*
 * Click nbfs://nbhost/SystemFileSystem/Templates/Licenses/license-default.txt to change this license
 * Click nbfs://nbhost/SystemFileSystem/Templates/Classes/Class.java to edit this template
 */
package socket;
import java.io.BufferedReader;
import java.io.IOException;
import java.io.InputStream;
import java.io.InputStreamReader;
import java.net.Socket;

/**
 *
 * @author user
 */
public class DateCliente {
	public static void main(String[] args){
		try{
			//creamos un socket y conectándose al puerto que ese
			//servidor esta escuchando
			Socket sock = new Socket("10.10.24.87", 6013);

			//recibe los datos del servidor
			InputStream in = sock.getInputStream();

			//leer tel texto de una secuencia de entrada como
			//un archivo o una entrada del tipo inputstream
			//almacenado en un búfer.
			BufferedReader bin = new BufferedReader
				(new InputStreamReader(in));

			//lee el dato desde el socket
			String line;
			while((line = bin.readLine()) != null)
				System.out.println(line);

			//cerramos la conexión

			//escuchar para detectar conexiones
			sock.close();
		}catch(IOException ex){
			System.err.println(ex);
		}//fin try-catch
	}//fin main
}//fin DataClient

