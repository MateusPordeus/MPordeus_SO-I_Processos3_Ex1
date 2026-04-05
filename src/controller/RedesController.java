package controller;

import java.io.BufferedReader;
import java.io.InputStream;
import java.io.InputStreamReader;

import java.util.regex.*;

public class RedesController {

	public RedesController() {
		super();
	}

	private String os() {
		String so = System.getProperty("os.name");
		return so;
	}

	public void ip() {

		String so = os();
		String proc = ("");
		String norma = ("");

		if (so.contains("Windows")) {
			//System.out.println(so);
			proc = ("ipconfig");
			norma = ("CP850");
		} else {
			proc = ("ifconfig");
			norma = ("ISO-8859-1");
		}

		String[] procArr = proc.split(" ");
		try {
			Process p = Runtime.getRuntime().exec(procArr);
			InputStream fluxo = p.getInputStream();
			InputStreamReader leitor = new InputStreamReader(fluxo, norma);
			BufferedReader buffer = new BufferedReader(leitor);
			String linha;

			String adaptador = ("");
			while ((linha = buffer.readLine()) != null) {
				if (linha.contains("Adaptador")) {
					adaptador = linha;
				}
				if (linha.contains("IPv4") && !adaptador.isEmpty()) {
					System.out.println(adaptador);
					System.out.println(linha);
				}
			}

			buffer.close();
			leitor.close();
			fluxo.close();
		} catch (Exception e) {
			System.err.println(e.getMessage());
		}
	}

	public void ping() {
		String so = os();
		String proc = ("");
		String norma = ("");

		if (so.contains("Windows")) {
			System.out.println(so);
			proc = ("ping -4 -n 10 www.google.com.br");
			norma = ("CP850");

		} else {
			proc = ("ping -4 -c 10 www.google.com.br");
			norma = ("ISO-8859-1");
		}

		String[] procArr = proc.split(" ");

		try {
			Process p = Runtime.getRuntime().exec(procArr);
			InputStream fluxo = p.getInputStream();
			InputStreamReader leitor = new InputStreamReader(fluxo, norma);// norma = de acordo com a norma do so
			BufferedReader buffer = new BufferedReader(leitor);
			String linha;

			while ((linha = buffer.readLine()) != null) {

				// System.out.println(linha);
//================================================================================================================				
				/*
				 * Exibe a linha por completo // Windows if (linha.contains("Média") &&
				 * linha.contains("=") && linha.contains("ms")) { System.out.println(linha); }
				 * else { // Linux if (linha.contains("min/avg/max")) {
				 * System.out.println(linha); } }
				 */
//================================================================================================================	
				// Exibe apenas a média
				if (linha.contains("Média") && linha.contains("=") && linha.contains("ms")) {

					Pattern ptn = Pattern.compile("(\\d+)ms");
					Matcher matcher = ptn.matcher(linha);

					int count = 0;
					String media = "";

					while (matcher.find()) {
						count++;
						if (count == 3) { // terceiro valor = Média
							media = matcher.group(1);
							break;
						}
					}

					System.out.println("Média: " + media + " ms");
				}

				else {
					// Linux/Mac
					if (linha.contains("min/avg/max")) {

						Pattern ptn = Pattern.compile("=(.*)ms");
						Matcher matcher = ptn.matcher(linha);

						if (matcher.find()) {
							String[] valores = matcher.group(1).trim().split("/");

							if (valores.length >= 2) {
								String media = valores[1];
								System.out.println("Média: " + media + " ms");
							}
						}
					}
				}
			}

			//int exit = p.waitFor();
			//System.out.println("Ping exit code: " + exit);

			buffer.close();
			leitor.close();
			fluxo.close();
		} catch (Exception e) {
			System.err.println(e.getMessage());
		}
	}

}
