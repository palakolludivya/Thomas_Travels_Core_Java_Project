package com;

import java.util.ArrayList;

public class Travel {
	

//------------------------------------METHOD-->1------------------------------------------------------------------------------//
	
	public static boolean isCarDriver(Driver driver) { //checks weather the given input driver category belongs to car or not
		
		if(driver.getCategory().equalsIgnoreCase("car")) {  
			return true;
		}
		return false;

	}	
	
//------------------------------------METHOD-->2------------------------------------------------------------------------------//

	public static String retrivebyDriverId(ArrayList<Driver> drivers, int driverId) { // gives the entire data of the driver takes id as input
	   
		for(Driver driver:drivers) { 
			if(driver.getDriverId()==driverId) {
				return "Driver name is " + driver.getDriverName() + " Belonging to the category " + driver.getCategory() + " travelled " + driver.getTotalDistance() + " KM so far.";
			}
		}
		return "NO such ID";

	}
	
//-----------------------------------METHOD-->3----------------------------------------------------------------------------//

	public static int retriveCountOfDriver(ArrayList<Driver> drivers , String cat) { // gives the count of the drivers belongs to particular category
		
		int count=0;
		for(Driver driver:drivers) {
			if(driver.getCategory().equalsIgnoreCase(cat)) {
				count++;
			}
			
		}
		return count;
		
	}
	
//-----------------------------------METHOD-->4----------------------------------------------------------------------------//

    public static ArrayList<Driver> retriveDriver(ArrayList<Driver> drivers, String cat) { //gives the entire data of the drivers of that category
    	
    	ArrayList <Driver> arrayList = new ArrayList<>();
    	
        for(Driver driver:drivers) {
        	if(driver.getCategory().equalsIgnoreCase(cat)) {
        		arrayList.add(driver);
        	}
        }
    	
		return arrayList;
			
	}
    
//-----------------------------------METHOD-->5----------------------------------------------------------------------------//
    
    public static Driver retriveMaximunDistanceTravelledDriver(ArrayList<Driver> drivers) { //gets maximum distance travelled by the driver
    	
    	double maxDistance = 0;
    	
    	Driver maxDriver = null;
    	
    	for(Driver driver:drivers) {
    		if(driver.getTotalDistance()>maxDistance) {
    			maxDistance = driver.getTotalDistance();
    			maxDriver = driver;
    		}
    	}
    	
		return maxDriver;
	
    }
    
//-----------------------------------METHOD-->6----------------------------------------------------------------------------//
    
    public static Driver retriveMinimumDistanceTravelledDriver(ArrayList<Driver> drivers) { //gets minimum distance travelled by the driver
    	
        double minDistance = 999999;
    	
    	Driver minDriver = null;
    	
    	for(Driver driver:drivers) {
    		if(driver.getTotalDistance()<minDistance) {
    			minDistance = driver.getTotalDistance();
    			minDriver = driver;
    		}
    	}
    	
		return minDriver;
 	
    }   
}
