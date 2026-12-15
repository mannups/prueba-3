import java.util.Scanner;

public class Mes {

	public static void main(String[] args) {
		// TODO Auto-generated method stub

		String cadena;
		Scanner sc = new Scanner(System.in);

		System.out.println("digame su nombre de usuario: ");
		cadena = sc.next();

		if (cadena.matches("[1-9]|1[0-2]")){
			
			System.out.println("cumple requisito");
		} else {
			System.out.println("no cumple requisito");
		}}

}
