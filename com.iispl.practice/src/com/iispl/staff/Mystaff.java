package com.iispl.staff;

interface SoftwareProgramme{
	default void attandanceExcess() {
		
	}
}

interface SoftwareDeveloper{
	default void projectExcess() {
		
	}
}

interface HR{
	default void hiring() {
		
	}
}


interface TeamLead extends SoftwareDeveloper,SoftwareProgramme{
	
}

interface Manager extends HR,SoftwareDeveloper{
	
	
}

interface Management extends Manager,SoftwareDeveloper,SoftwareProgramme{
	
}

public class Mystaff implements SoftwareProgramme,SoftwareDeveloper,HR,TeamLead,Manager,Management{
	
	public static void main(String[] args) {
		
		Mystaff ms=new Mystaff();
		
		HR hr=ms;
		Manager mg=new Mystaff();
		
		mg.hiring();
		mg.projectExcess();
		
	}
}
