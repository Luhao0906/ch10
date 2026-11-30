public class EstimatingPi{
	
	public static void main(String[] args){
		int denom = 1;
		int num = 3;
		Fraction MILU = new Fraction(355,113); 
		final double EPSILON = Math.abs(Math.PI - MILU.toDouble());
		while (true){
			Fraction MILUplus = new Fraction(num, denom); 
			if (Math.PI > MILUplus.toDouble() ){
				num++;
			}
			if (Math.PI<MILUplus.toDouble() ){
				denom++;
			}
			if (Math.abs( Math.PI - MILUplus.toDouble()) < EPSILON){
				System.out.println(MILUplus);
				break;
			}
		}
		
	
}
}
