public class LibraryWelcome implements WelcomeMessage
{
    @Override
    public void displayWelcome()
    {
        // Create array to hold object
        AddSysFeature[] FeatureArray = new AddSysFeature[3];

        // Add object to array
        FeatureArray[0] = new AddSysFeature("Login");
        FeatureArray[1] = new AddSysFeature("Admin");
        FeatureArray[2] = new AddSysFeature("Exit");
        
        // WELCOMING //
        System.out.println("\n--------------------------------------------------------");
        System.out.println("\tWelcome to Library Management System");
        System.out.println("--------------------------------------------------------");
        System.out.println("Following Functionalities are available: \n");
    
        System.out.println("1- " + FeatureArray[0].getSysFeature());
        System.out.println("2- " + FeatureArray[1].getSysFeature()); // Administration has access only 
        System.out.println("3- " + FeatureArray[2].getSysFeature());
                
        System.out.println("--------------------------------------------------------\n");
    }
}