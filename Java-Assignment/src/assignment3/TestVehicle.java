package assignment3;

public class TestVehicle {

	public static void main(String[] args) {
		TwoWheeler v1 =new TwoWheeler("AZ1001","Hero","Vida V2",120000);

		System.out.println("Calling calculateInsurance() for Two Wheeler: "+v1.calculateInsurance());
		FourWheeler v2 =new FourWheeler("AZ123","Tata","Harrier",2000000);
		System.out.println("Calling calculateInsurance() for Four Wheeler: "+v2.calculateInsurance());
	}

}
