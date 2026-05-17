// Take input From User on one line and seperate it(string tokenizer)

import java.io.*;
import java.util.*;

class stringdemo{

	public static void main(String[] args) throws IOException {

		BufferedReader br = new BufferedReader(new InputStreamReader(System.in));


			System.out.println("enter player name,avg,runs.grade");
			
				String cricinfo= br.readLine();

			StringTokenizer athu = new StringTokenizer(cricinfo," ");

			String Token1 = athu.nextToken();
			String Token2 = athu.nextToken();
			String Token3 = athu.nextToken();
			String Token4 = athu.nextToken();

			System.out.println("player name ="+Token1);
			System.out.println("average ="+Token2);
			System.out.println("match runs ="+Token3);
			System.out.println("Grade ="+Token4);

			//string Playername= br.readLine(Token1);
			float  average= Float.parseFloat(Token2);
			int    runs  =  Integer.parseInt(Token3);
			char   grade =  Token4.charAt(0);
	}
}
