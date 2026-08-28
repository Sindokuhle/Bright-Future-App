package com.mycompany.brightfutureapp;

// @sindokuhle
//Student Number: 25006471
 
import java.util.Scanner;

public class BrightFutureApp {

    /**
     * @param args the command line arguments
     */
    public static void main(String[] args) {
        Scanner keyboard = new Scanner(System.in);
        
        System.out.println("BRIGHT FUTURE TECHNOLOGIES APPLICATION");
        System.out.println("**************************************");
        while (true) {
        System.out.println("");
        System.out.print("Enter (1) to launch menu or any other key to exit ");
        String userResponse = keyboard.nextLine();
        System.out.println("");
        if("1".equals(userResponse.trim())){
            int menuOption = Products.DisplayMenu();
            switch(menuOption){
                case 1: Products.CaptureProduct();
                    break;
                case 2: Products.SearchProduct();
                    break;
                case 3: Products.UpdateProduct();
                    break;
                case 4: Products.DeleteProduct();
                    break;
                case 5: Products.PrintProductReport();
                    break;
                case 6: Products.ExitApplication();
                    break;
            }
        }
        else{  
            Products.ExitApplication();
        } 
            
        }
    
    }
    
}

/**
 *
 * @Sindokuhle
 */
class Products {
    
    static Scanner scanner = new Scanner(System.in);
    static ReportData[] productList = new ReportData[10]; 
        
    public static int DisplayMenu(){
        System.out.println("Please select one of the following menu items:");
        System.out.println("(1) Capture a new product.");
        System.out.println("(2) Search for a product.");
        System.out.println("(3) Update a product.");
        System.out.println("(4) Delete a product.");
        System.out.println("(5) Print report.");
        System.out.println("(6) Exit Application.");
        int choice = 0;
        System.out.print("choice >> ");
        while(true){
            choice = scanner.nextInt();
            scanner.nextLine();
            if(!(choice > 0 && choice < 7)){
                System.out.print("Choice must be between 1 and 6"); 
                continue;
            }
            System.out.println("");
            return choice;
        }
    }
    
    public static void CaptureProduct(){
        // Using static totalItems to check array capacity bounds smoothly
        if(ReportData.totalItems >= productList.length){
            System.out.println("Max number of products has been reached");
            return;
        }
        else{
            System.out.println("CAPTURE  NEW PRODUCT");
            System.out.println("**************************");
            
            System.out.print("Enter  product code:");
            String prodCode = scanner.nextLine();
            for(int i=0;i<ReportData.totalItems;i++){
                if(productList[i]!=null && productList[i].getProductCode().equalsIgnoreCase(prodCode)){
                    System.out.println("Product "+productList[i].getProductName()+" is already in the system");
                   
                    return;
                }
            }
            
            System.out.print("Enter product name:");
            String prodName = scanner.nextLine();
            
            System.out.println("");
            System.out.println("Select the product category:");
            System.out.println("Desktop Computer - 1");
            System.out.println("Laptop - 2");
            System.out.println("Tablet - 3");
            System.out.println("Printer - 4");
            System.out.println("Gaming Console - 5");
            System.out.print("Product category >> ");
            int category;
            while(true){
                category = scanner.nextInt();
                scanner.nextLine();
                if(category < 1 || category > 5){
                    System.out.println("Category has to be between 1 and 5");
                    continue;
                }
                break;
            }
            System.out.println("");
            System.out.print("Indicate the product warranty. Enter (1) for 6 months or any other key for 2 years. ");
            String warranty = scanner.nextLine();
            double warrantyMonths;
            if("1".equals(warranty.trim())){
                warrantyMonths = 6.0;
            }
            else{
                warrantyMonths = 24.0;
            }
            System.out.println("");
            System.out.print("Enter the price for " + prodName + " >> ");
            double price;
            while(true){
                price = scanner.nextDouble();
                scanner.nextLine();
                if(price < 0){
                    System.out.println("Price cannot be negative,Enter price again:");
                    continue;
                }
                break;
            }
            
            int stock;
            while(true){
                System.out.print("Enter Stock level for " + prodName + " >> ");
                stock = scanner.nextInt();
                scanner.nextLine();
                if(stock < 0){
                    System.out.println("Stock cannot be negative");
                    continue;
                }
                break;
            }
            
            System.out.print("Enter the supplier for " + prodName + " >> ");
            String supplier = scanner.nextLine();
            
            ReportData i1 = new ReportData(prodCode.trim(), prodName.trim(), warrantyMonths, category, price, stock, supplier);
            SaveProduct(i1);
        }
    }
   
    public static void SaveProduct(ReportData i1){
        // Save at current active totalItems tracking boundary position
        productList[ReportData.totalItems] = i1;  
        ReportData.totalItems++; // Counter ticks up exactly once per save
        System.out.println("Product details has been saved successfully!!!");
    }

    public static void SearchProduct(){
        System.out.print("Please enter the product code to search: ");
        String prodCode = scanner.nextLine();
        
        for(int i = 0; i < ReportData.totalItems; i++){
            if(productList[i] != null && productList[i].getProductCode().equals(prodCode)){
                System.out.println("*************************************************");
                System.out.println("PRODUCT SEARCH RESULTS");
                System.out.println("*************************************************");
                System.out.println("PRODUCT CODE: " + productList[i].getProductCode());
                System.out.println("PRODUCT NAME: " + productList[i].getProductName());
                System.out.println("PRODUCT WARRANTY: " + (productList[i].getWarranty() / 12) + " years");
                System.out.println("PRODUCT CATEGORY: " + CategName(productList[i].getCategory()));
                System.out.println("PRODUCT PRICE: R" + productList[i].getPrice());
                System.out.println("PRODUCT STOCK LEVELS: " + productList[i].getstockLevels());
                System.out.println("PRODUCT SUPPLIER: " + productList[i].getSupplier());
                return;
            }   
        }
        System.out.println("The product cannot be located. Invalid Product");
        return;
    }
    
    public static void DeleteProduct(){
        System.out.print("Please enter the product code to delete: ");
        String prodCode = scanner.nextLine();
        boolean found = false;
        
        for(int i = 0; i < ReportData.totalItems; i++){//loop condition is designed to avoid going out of bounds
            if(productList[i] != null && productList[i].getProductCode().equals(prodCode)){//check if the index we on is not null helps avoid outOfBounds error
                found = true;
                System.out.println("Are you sure that you want to delete? (y) for yes, any other key to cancel");
                String confirm = scanner.nextLine();
                if("y".equalsIgnoreCase(confirm.trim())){
                    
                    //loop for shifting things left 
                    for (int j = i; j < ReportData.totalItems - 1; j++) {//we minusing coz sure, < will stop at the last totalItems but we wanna delete and leave last totalItems empty,hence this
                        productList[j] = productList[j + 1];//replaces item on the current index with item from next totalItems
                    }
                    //deleting the last totalItems duplicate so it can be reused for another product
                    productList[ReportData.totalItems - 1] = null;
                    
                    ReportData.totalItems--; // Static variable for tracking number of objects in ReportData class is reduced by 1
                    System.out.println("Deletion was successful");
                    break;
                }
                else{//this block will be executed when any other key is entered
                    System.out.println("Cancellation successful");
                }
            } 
        } 
        if(!found){//will only be true  if variable found is still false meaning when product was not found
            System.out.println("The product was not found in the system");
        }
        
    }
    public static void UpdateProduct(){
    System.out.print("Please enter the product code to update: ");
    String prodCod = scanner.nextLine().trim();
    boolean code = false;
    
    for(int i = 0; i < ReportData.totalItems; i++){
        if(productList[i] != null && productList[i].getProductCode().equals(prodCod)){
            code = true;
            
            // updating the product name section
            System.out.print("Update the warranty? (y) Yes, (n) No ");
            while(true){
                String warrInput = scanner.nextLine().trim().toLowerCase();
                if(warrInput.isEmpty()){
                    System.out.print("Please enter 'y' or 'n': ");
                    continue;
                }
                char warr = warrInput.charAt(0);
                
                if(warr == 'y'){
                    System.out.print("Indicate the new product warranty. Enter (1) for 6 months or any other key for 2 years. ");
                    String warranty = scanner.nextLine();
                    if("1".equals(warranty.trim())){
                        productList[i].setWarranty(6);
                    }
                    else{
                        productList[i].setWarranty(24);
                    }
                    break;
                }
                else if(warr == 'n'){
                    System.out.println("It won't be changed then");//change the message to be more user friendly
                    break;
                }
                else{
                    System.out.print("Invalid character entered! Try again (y/n): ");
                }
            }
            
            // updating the price section
            System.out.print("Update the price? (y) Yes, (n) No ");
            while(true){
                String costInput = scanner.nextLine().trim().toLowerCase();
                if(costInput.isEmpty()){
                    System.out.print("Please enter 'y' or 'n': ");
                    continue;
                }
                char cost = costInput.charAt(0);
                
                if(cost == 'y'){
                    while(true){
                        System.out.print("Enter the new price for >> " + productList[i].getProductName() + " ");
                        double p = scanner.nextDouble();
                        scanner.nextLine();
                        productList[i].setPrice(p);
                        break;
                    } 
                    break;
                }
                else if(cost == 'n'){
                    System.out.println("Okay, Moving on");//change the message to be more user friendly
                    break;
                }
                else{
                    System.out.print("Invalid character entered! Try again (y/n): ");
                }
            }
            
            // updating the stock level section
            System.out.print("Update the stock level? (y) Yes, (n) No ");
            while(true){
                String choiceInput = scanner.nextLine().trim().toLowerCase();
                
                if (choiceInput.isEmpty()) {
                    System.out.print("Please enter 'y' or 'n': ");
                    continue;
                }
                choiceInput = choiceInput.toLowerCase();//making sure
                char stok = choiceInput.charAt(0);
                
                if(stok == 'y'){
                    while(true){
                        System.out.print("Enter the new stock level for " + productList[i].getProductName() + " >> ");
                        int st = scanner.nextInt();
                        scanner.nextLine();
                        
                        if(st >= 0){
                            productList[i].setStockLevels(st);//changing stock level
                            break; 
                        }
                        else{
                            System.out.println("Stock cannot be negative.");
                        }
                    }
                    break; 
                }
                else if(stok == 'n'){
                    System.out.println("Stock level left unchanged.");
                    break; 
                }
                else{
                    System.out.print("Invalid character entered! Enter (y) for Yes or (n) for No: ");
                } 
            }
            
            // Successful completion path inside the match block
            System.out.println("Product details updated successfully.");
            
            return; 
        }
    } 
    
    
    if(!code){//message to be displayed if the loop doesn't find any products in the system
        System.out.println("Product not found");//message to the user
        
    }
}
    public static void PrintProductReport(){
        System.out.println("PRODUCT REPORT");
        System.out.println("=====================================================================================");
        
        if(ReportData.totalItems == 0){//this if statement is to ensure that the array isn't empty,if condition true then we return nothing
            System.out.println("No products available.");
            System.out.println("");
            
            return;
        }
        double total = 0;
        for(int i = 0; i < ReportData.totalItems; i++){
            total += productList[i].getPrice() * productList[i].getstockLevels();
            System.out.println("PRODUCT " + (i + 1));
            System.out.println("-------------------------------------------------------------------------------------");
            System.out.println("PRODUCT CODE >> " + productList[i].getProductCode());
            System.out.println("PRODUCT NAME >> " + productList[i].getProductName());
            double warranty = productList[i].getWarranty() / 12;
            System.out.println("PRODUCT WARRANTY >> " + warranty+ " years");
            System.out.println("PRODUCT CATEGORY >> " + CategName(productList[i].getCategory()));
            System.out.println("PRODUCT PRICE >> " + productList[i].getPrice());
            System.out.println("PRODUCT STOCK LEVELS >> " + productList[i].getstockLevels());
            System.out.println("PRODUCT SUPPLIER >> " + productList[i].getSupplier());
            System.out.println("-------------------------------------------------------------------------------------");  
        }
        System.out.println("==================================================================================");
        System.out.println("TOTAL PRODUCT COUNT: " + ReportData.totalItems);
        System.out.println("TOTAL PRODUCT VALUE: R " + total);
        double average = total / ReportData.totalItems;
        System.out.println("AVERAGE PRODUCT VALUE: R " + average);
        System.out.println("==================================================================================");
        
    }
    public static String CategName(int category){
        switch (category) {
            case 1:
                return "Desktop Computer";
            case 2:
                return "Laptop";
            case 3:
                return "Tablet";
            case 4:
                return "Printer";
            case 5:
                return "Gaming Console";
            default:
                break;
        }
        return "";
    }
    public static void ExitApplication(){
        System.exit(0);
    }
}

/**
 *
 * @Sindokuhle
 */
class ReportData {
    static int totalItems = 0;//keeping track of the number of objects already made and belongs to the class
    
    private String prodCode;
    private String prodName;
    private double warrantyPeriod;
    private int prodCategory;
    private double prodPrice;
    private int stockQuantity;
    private String prodSupplier;
    
    
    public ReportData(String productCode, String productName, double warranty, int category,
            double price, int stockLevels, String supplier){
        this.prodCode = productCode;
        this.prodName = productName;
        this.warrantyPeriod = warranty;
        this.prodCategory = category;
        this.prodPrice = price;
        this.stockQuantity = stockLevels;
        this.prodSupplier = supplier;    
    }
    
    //getters
    public String getProductCode(){
        return this.prodCode;
    }
    public String getProductName(){
        return this.prodName;
    }
    public double getWarranty(){
        return this.warrantyPeriod;
    }
    public int getCategory(){
        return this.prodCategory;
    }
    public double getPrice(){
        return this.prodPrice;
    }
    public int getstockLevels(){   
        return this.stockQuantity;
    }
    public String getSupplier(){
        return this.prodSupplier;
    }
    
    //setters
    public void setProductCode(String code){
        this.prodCode = code;
    }
    public void setProductName(String prodName){
        this.prodName = prodName;
    }
    public void setWarranty(int warranty){
        this.warrantyPeriod = warranty;
    }
    public void setCategory(int cat){
        this.prodCategory = cat;
    }
    public void setPrice(double p){
        this.prodPrice = p;
    }
    public void setStockLevels(int stock){
        this.stockQuantity = stock;
    }
    public void setSupplier(String supp){
        this.prodSupplier = supp;
    }
}