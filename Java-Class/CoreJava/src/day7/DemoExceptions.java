package day7;

public class DemoExceptions {

	public static void main(String[] args) {
		;
		try{
		int dividend=Integer.parseInt(args[0]); 
		int divisor=Integer.parseInt(args[1]);
		
		int result=dividend/divisor;
		System.out.println(result);
		}
		catch(ArrayIndexOutOfBoundsException e){
			e.printStackTrace();
		}
		catch(ArithmeticException e){
//			System.out.println(e);
			e.printStackTrace();
		}
		catch(NumberFormatException e){
			e.printStackTrace();	
		}
		catch (Exception e) {
			e.printStackTrace();
		}

	}

}
