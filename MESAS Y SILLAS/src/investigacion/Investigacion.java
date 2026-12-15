package investigacion;

public class Investigacion {

	public static void main(String[] args) {
		// TODO Auto-generated method stub
//beneficios
		int beneficioMesa=60;
		int beneficioSilla=35;
		int beneficioTotal;

//contadores 

		int horas=6;
		int mesas=0;
		int sillas=0;

//prueba 
		int posibilidades = 1;
		int max=0;

		
		
		
		for (int s = 1; s <= 30; s++) {
			
			for (int m = 1; m <= 20; m++) {
				
			
			if (m *4 + s*2 >100) {
				
				}else {
				
				beneficioTotal=s *beneficioSilla + m * beneficioMesa;
				
				if (beneficioTotal>max) {
					max=beneficioTotal;
					mesas=m;
					sillas=s;
					}
				
			
			}
			
		}

		
		
		}
		System.out.println("la combinacion mas rentable da: " + max + " euros de beneficio y es con:" + mesas + " mesas y " + sillas + " sillas" );
	}

}
