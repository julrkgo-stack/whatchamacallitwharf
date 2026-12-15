package com.whatchamacallitwharf.bootstrap;

import com.whatchamacallitwharf.model.Vessel;
import com.whatchamacallitwharf.service.VesselService;

public class DataSeeder {
    
    private final VesselService vesselService;

    // Dependency Injection: Pass the Service via the constructor
    public DataSeeder(VesselService vesselService) {
        this.vesselService = vesselService;
    }

    public void seedDatabase() {

        Vessel seedVesselOne = new Vessel("vs34", "Flowerplunk", 33.33, "vase", "glass", "red", "smooth", 14, false);  
        Vessel seedVesselTwo = new Vessel(null, "Rustico", 15.00, "gourd", "wood", "brown", "wood grain", 6, false);  
        Vessel seedVesselThree = new Vessel("ss3345345", "Sal", 5.00, "salt shaker", "glass", "none", "smooth", 14, false);  

        vesselService.addVessel(seedVesselOne);
        vesselService.addVessel(seedVesselTwo);
        vesselService.addVessel(seedVesselThree);

    }
}