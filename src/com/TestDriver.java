package com;

import java.util.ArrayList;

public class TestDriver {

	public static void main(String[] args) {
		
		Driver driver1 = new Driver(1,"car",111.11,"rajesh");
		Driver driver2 = new Driver(2,"auto",222.22,"suresh");
		Driver driver3 = new Driver(3,"bus",333.33,"ramesh");
		Driver driver4 = new Driver(4,"cycle",444.44,"yogesh");
		Driver driver5 = new Driver(5,"van",555.55,"mahesh");
		Driver driver6 = new Driver(6,"lorry",666,"tejesh");
		Driver driver7 = new Driver(7,"bike",777,"mukesh");
		Driver driver8 = new Driver(8,"bus",888.88,"nagesh");
		Driver driver9 = new Driver(9,"Car",9999,"viswesh");
		Driver driver10 = new Driver(10,"Auto",1000.10,"arjun");		
		
		ArrayList<Driver> arrayList = new ArrayList<>();
		
		arrayList.add(driver1);
		arrayList.add(driver2);
		arrayList.add(driver3);
		arrayList.add(driver4);
		arrayList.add(driver5);
		arrayList.add(driver6);
		arrayList.add(driver7);
		arrayList.add(driver8);
		arrayList.add(driver9);
		arrayList.add(driver10);
		
		System.out.println(Travel.isCarDriver(driver2));                            				// METHOD-->1
		
		System.out.println(Travel.retrivebyDriverId(arrayList, 1));	                 				// METHOD-->2
		
		System.out.println(Travel.retriveCountOfDriver(arrayList, "CAR"));		     				// METHOD-->3
		
		System.out.println(Travel.retriveDriver(arrayList, "car"));		                            // METHOD-->4
		
		System.out.println(Travel.retriveMaximunDistanceTravelledDriver(arrayList));                // METHOD-->5
		
		System.out.println(Travel.retriveMinimumDistanceTravelledDriver(arrayList));                // METHOD-->6
		
	}

}