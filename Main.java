  centre.completeVehicleService("V001");
        centre.completeVehicleService("V002");
        centre.completeVehicleService("V003");

        // Try adding cost after service completion
        centre.addCostToService("V001", 100);

        // Display vehicles awaiting service
        centre.displayVehiclesAwaitingService();

        // Calculate total service revenue
        System.out.println("\nTOTAL SERVICE REVENUE");

        System.out.println("Total Revenue: GHC "
                + centre.calculateTotalServiceRevenue());

        // Display all vehicles again
        centre.displayAllVehicles();
    }
}