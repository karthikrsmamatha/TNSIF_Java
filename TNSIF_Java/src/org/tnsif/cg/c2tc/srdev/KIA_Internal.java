package org.tnsif.cg.c2tc.srdev;

public class KIA_Internal {

	public static void main(String[] args) {
		org.tnsif.cg.c2tc.jrdev.KIA_AirBags bag=new org.tnsif.cg.c2tc.jrdev.KIA_AirBags();
		bag.disp_airBag();
		
		org.tnsif.cg.c2tc.jrdev.KIA_SpeedLimit speed=new org.tnsif.cg.c2tc.jrdev.KIA_SpeedLimit();
		speed.disp_speedLimit();

	}

}
