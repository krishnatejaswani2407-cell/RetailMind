package main;

import java.util.Scanner;
import service.SegmentTreeService;

import model.Product;
import service.InventoryService;
import model.Bill;
import model.Customer;

import service.CustomerService;
import service.BillingService;
import service.BillingReportService;

import datastructures.Graph;
import datastructures.MST;
import service.DeliveryService;

import algorithms.Dijkstra;
import algorithms.BellmanFord;
import algorithms.FloydWarshall;
import algorithms.TopologicalSort;

import service.RouteAnalysisService;

import datastructures.SegmentTree;
import datastructures.FenwickTree;

import algorithms.MergeSortDemo;
import algorithms.QuickSortDemo;
import algorithms.HeapSortDemo;

import service.AnalyticsService;

import algorithms.ActivitySelection;
import algorithms.FractionalKnapsack;
import algorithms.ZeroOneKnapsack;
import algorithms.LIS;

import service.DemandPrediction;
import service.RouteOptimizationService;
import service.DijkstraService;
import service.ReportService;
import service.ProductRankingService;
import service.DemandPredictionService;
import service.MSTService;

public class RetailMindApp {

    public static void main(String[] args) {

    	Scanner sc = new Scanner(System.in);

    	InventoryService inventory =
    	        new InventoryService();
    	inventory.loadInventory();

    	CustomerService customerService =
    	        new CustomerService();

    	BillingService billingService =
    	        new BillingService();

    	BillingReportService report =
    	        new BillingReportService();
    	
    	Graph graph =
    	        new Graph(5);

    	MST mst =
    	        new MST();

    	DeliveryService delivery =
    	        new DeliveryService();
    	
    	Dijkstra dijkstra =
    	        new Dijkstra();

    	BellmanFord bellmanFord =
    	        new BellmanFord();

    	FloydWarshall floyd =
    	        new FloydWarshall();

    	TopologicalSort topo =
    	        new TopologicalSort();

    	RouteAnalysisService route =
    	        new RouteAnalysisService();
    	
    	

    	FenwickTree fenwick =
    	        new FenwickTree();

    	MergeSortDemo merge =
    	        new MergeSortDemo();

    	QuickSortDemo quick =
    	        new QuickSortDemo();

    	HeapSortDemo heap =
    	        new HeapSortDemo();

    	AnalyticsService analytics =
    	        new AnalyticsService();
    	
    	ActivitySelection activity =
    	        new ActivitySelection();

    	FractionalKnapsack fractional =
    	        new FractionalKnapsack();

    	ZeroOneKnapsack zeroOne =
    	        new ZeroOneKnapsack();

    	LIS lis =
    	        new LIS();

    	DemandPrediction prediction =
    	        new DemandPrediction();
    	
    	SegmentTreeService segmentService =
    	        new SegmentTreeService();
    	
    	RouteOptimizationService routeOpt =
    	        new RouteOptimizationService();
    	
    	DijkstraService dijkstraService =
    	        new DijkstraService();
    	
    	ReportService reportService =
    	        new ReportService();
    	
    	ProductRankingService ranking =
    	        new ProductRankingService();
    	
    	DemandPredictionService demand =
    	        new DemandPredictionService();
    	
    	MSTService mstService =
    	        new MSTService();
    	
    	graph.addEdge(0,1);
    	graph.addEdge(0,2);
    	graph.addEdge(1,3);
    	graph.addEdge(2,4);

        while(true) {

        	System.out.println("\n================================");
        	System.out.println("       RETAILMIND SYSTEM");
        	System.out.println("================================");

        	System.out.println("1. Product Management");
        	System.out.println("2. Customer Management");
        	System.out.println("3. Billing & Revenue");
        	System.out.println("4. Inventory Control");
        	System.out.println("5. Supplier Network");
        	System.out.println("6. Route Optimization");
        	System.out.println("7. Sales Analytics");
        	System.out.println("8. Business Optimization");
        	System.out.println("9. Reports & Insights");
        	System.out.println("10. Advanced Analytics");

        	System.out.println("\n38. Exit");
        	System.out.println("================================");
            System.out.print(
                    "Enter Choice : ");

            int choice =
                    sc.nextInt();

            switch(choice) {

            case 1:

                while(true) {

                    productMenu();

                    int productChoice =
                            sc.nextInt();

                    switch(productChoice) {

                    case 1:

                        System.out.print("Product ID : ");
                        int productId = sc.nextInt();
                        sc.nextLine();

                        System.out.print("Product Name : ");
                        String productName = sc.nextLine();

                        System.out.print("Price : ");
                        double price = sc.nextDouble();

                        System.out.print("Quantity : ");
                        int quantity = sc.nextInt();

                        Product product =
                                new Product(
                                        productId,
                                        productName,
                                        price,
                                        quantity);

                        inventory.addProduct(product);

                        break;

                        case 2:

                            inventory.displayProducts();

                            break;

                        case 3:

                            System.out.print(
                                    "Enter Product ID : ");

                            int searchId =
                                    sc.nextInt();

                            inventory.searchProduct(
                                    searchId);

                            break;

                        case 4:

                            System.out.print(
                                    "Enter Product ID : ");

                            int deleteId =
                                    sc.nextInt();

                            inventory.deleteProduct(
                                    deleteId);

                            break;

                        case 5:

                            break;

                        default:

                            System.out.println(
                                    "Invalid Choice");
                    }

                    if(productChoice == 5)
                        break;
                }

                
            

                break;

            case 2:

                while(true) {

                    customerMenu();

                    int customerChoice =
                            sc.nextInt();

                    switch(customerChoice) {

                        case 1:

                            System.out.print(
                                    "Customer ID : ");

                            int cid =
                                    sc.nextInt();

                            sc.nextLine();

                            System.out.print(
                                    "Customer Name : ");

                            String cname =
                                    sc.nextLine();

                            customerService.addCustomer(
                                    new Customer(
                                            cid,
                                            cname));

                            break;

                        case 2:

                            customerService.displayCustomers();

                            break;

                        case 3:

                            break;

                        default:

                            System.out.println(
                                    "Invalid Choice");
                    }

                    if(customerChoice == 3)
                        break;
                }

                break;
                    
            case 3:

                while(true) {

                    billingMenu();

                    int billingChoice =
                            sc.nextInt();

                    switch(billingChoice) {

                        case 1:

                            System.out.print(
                                    "Bill ID : ");

                            int bid =
                                    sc.nextInt();

                            sc.nextLine();

                            System.out.print(
                                    "Customer Name : ");

                            String customer =
                                    sc.nextLine();

                            System.out.print(
                                    "Amount : ");

                            double amount =
                                    sc.nextDouble();

                            Bill bill =
                                    new Bill(
                                            bid,
                                            customer,
                                            amount);

                            billingService.addBill(
                                    bill);

                            report.addRevenue(
                                    amount);

                            System.out.print("Product ID : ");
                            int pid = sc.nextInt();

                            System.out.print("Quantity : ");
                            int quantityPurchased = sc.nextInt();

                            boolean stockUpdated =
                                    inventory.reduceStock(
                                            pid,
                                            quantityPurchased);

                            if(!stockUpdated) {

                                System.out.println(
                                        "Invalid Product ID / Insufficient Stock");

                                break;
                            }

                            System.out.println(
                                    "Stock Updated Successfully");

                            break;

                        case 2:

                            billingService.processBill();

                            break;

                        case 3:

                            report.generateReport();

                            break;

                        case 4:

                            report.generateReport();

                            break;

                        case 5:

                            break;

                        default:

                            System.out.println(
                                    "Invalid Choice");
                    }

                    if(billingChoice == 5)
                        break;
                }

                break;

            case 4:

                while(true) {

                    inventoryControlMenu();

                    int inventoryChoice =
                            sc.nextInt();

                    switch(inventoryChoice) {

                        case 1:

                            inventory.checkLowStock();

                            break;

                        case 2:

                            zeroOne.optimizeStock();

                            break;

                        case 3:

                            break;

                        default:

                            System.out.println(
                                    "Invalid Choice");
                    }

                    if(inventoryChoice == 3)
                        break;
                }

                break;
                    
            case 5:

                while(true) {

                    supplierMenu();

                    int supplierChoice =
                            sc.nextInt();

                    switch(supplierChoice) {

                        case 1:

                            delivery.displayNetwork();

                            break;

                        case 2:

                            graph.bfs(0);

                            break;

                        case 3:

                            graph.dfs(0);

                            break;

                        case 4:

                            mstService.generateMST();

                            break;

                        case 5:

                            break;

                        default:

                            System.out.println(
                                    "Invalid Choice");
                    }

                    if(supplierChoice == 5)
                        break;
                }

                break;
                    
            case 6:

                while(true) {

                    routeMenu();

                    int routeChoice =
                            sc.nextInt();

                    switch(routeChoice) {

                        case 1:

                            dijkstra.shortestPath();

                            break;

                        case 2:

                            bellmanFord.shortestPath();

                            break;

                        case 3:

                            floyd.allPairsShortestPath();

                            break;

                        case 4:

                            topo.displayOrder();

                            break;

                        case 5:

                            route.analyzeRoutes();

                            break;

                        case 6:

                            routeOpt.showRoutes();

                            break;

                        case 7:

                            dijkstraService.shortestRoute();

                            break;

                        case 8:

                            break;

                        default:

                            System.out.println(
                                    "Invalid Choice");
                    }

                    if(routeChoice == 8)
                        break;
                }

                break;
                    
            case 7:

                while(true) {

                    analyticsMenu();

                    int analyticsChoice =
                            sc.nextInt();

                    switch(analyticsChoice) {

                        case 1:

                            segmentService.revenueQuery();

                            break;

                        case 2:

                            fenwick.cumulativeRevenue();

                            break;

                        case 3:

                            analytics.salesAnalytics();

                            break;

                        case 4:

                            merge.display();

                            break;

                        case 5:

                            quick.rankProducts();

                            break;

                        case 6:

                            heap.topSellingProducts();

                            break;

                        case 7:

                            ranking.showRanking();

                            break;

                        case 8:

                            break;

                        default:

                            System.out.println(
                                    "Invalid Choice");
                    }

                    if(analyticsChoice == 8)
                        break;
                }

                break;
                    
            case 8:

                while(true) {

                    optimizationMenu();

                    int optimizationChoice =
                            sc.nextInt();

                    switch(optimizationChoice) {

                        case 1:

                            activity.selectActivities();

                            break;

                        case 2:

                            fractional.optimizeShelfSpace();

                            break;

                        case 3:

                            zeroOne.optimizeStock();

                            break;

                        case 4:

                            lis.salesTrend();

                            break;

                        case 5:

                            prediction.predictDemand();

                            break;

                        case 6:

                            demand.predictNextMonth();

                            break;

                        case 7:

                            break;

                        default:

                            System.out.println(
                                    "Invalid Choice");
                    }

                    if(optimizationChoice == 7)
                        break;
                }

                break;
                    
            case 9:

                while(true) {

                    reportsMenu();

                    int reportChoice =
                            sc.nextInt();

                    switch(reportChoice) {

                        case 1:

                            reportService.generateSystemReport();

                            break;

                        case 2:

                            segmentService.revenueQuery();

                            break;

                        case 3:

                            break;

                        default:

                            System.out.println(
                                    "Invalid Choice");
                    }

                    if(reportChoice == 3)
                        break;
                }

                break;
                    
            case 10:

                while(true) {

                    advancedAnalyticsMenu();

                    int advancedChoice =
                            sc.nextInt();

                    switch(advancedChoice) {

                        case 1:

                            segmentService.revenueQuery();

                            break;

                        case 2:

                            fenwick.cumulativeRevenue();

                            break;

                        case 3:

                            ranking.showRanking();

                            break;

                        case 4:

                            demand.predictNextMonth();

                            break;

                        case 5:

                            mstService.generateMST();

                            break;

                        case 6:

                            break;

                        default:

                            System.out.println(
                                    "Invalid Choice");
                    }

                    if(advancedChoice == 6)
                        break;
                }

                break;    
                    
                case 11:

                    graph.dfs(0);

                    break;
                    
                case 12:

                    mst.displayMST();

                    break;
                    
                case 13:

                    dijkstra.shortestPath();

                    break;
                    
                case 14:

                    bellmanFord.shortestPath();

                    break;
                    
                case 15:

                    floyd.allPairsShortestPath();

                    break;
                    
                case 16:

                    topo.displayOrder();

                    break;
                    
                case 17:

                    route.analyzeRoutes();

                    break;
                    
                case 18:

                    segmentService.revenueQuery();

                    break;

                    
                    
                case 19:

                    fenwick.cumulativeRevenue();

                    break;
                    
                case 20:

                    analytics.salesAnalytics();

                    break;
                    
                case 21:

                    merge.display();

                    break;
                    
                case 22:

                    quick.rankProducts();

                    break;
                    
                case 23:

                    heap.topSellingProducts();

                    break;
                    
                case 24:

                    activity.selectActivities();

                    break;
                    
                case 25:

                    fractional.optimizeShelfSpace();

                    break;
                    
                case 26:

                    zeroOne.optimizeStock();

                    break;
                    
                case 27:

                    lis.salesTrend();

                    break;
                    
                case 28:

                    prediction.predictDemand();

                    break;
                    
                case 29:

                    segmentService.revenueQuery();

                    break;
                    
                case 30:

                    routeOpt.showRoutes();

                    break;
                    
                case 31:

                    dijkstraService.shortestRoute();

                    break;
                    
                case 32:

                    reportService.generateSystemReport();

                    break;
                    
                case 33:

                    ranking.showRanking();

                    break;
                    
                case 34:

                    demand.predictNextMonth();

                    break;
                    
                case 35:

                    mstService.generateMST();

                    break;
                    
                case 36:

                    System.out.print(
                            "Enter Product ID : ");

                    int deleteId =
                            sc.nextInt();

                    inventory.deleteProduct(
                            deleteId);

                    break;
                    
                case 37:

                    inventory.checkLowStock();

                    break;
                    
                case 38:
                	
                	System.out.println("ThankYou");

                    System.exit(0);
                default:

                    System.out.println(
                            "Invalid Choice");
            }
        }
    }
    
    public static void productMenu() {

        System.out.println("\n===== PRODUCT MANAGEMENT =====");

        System.out.println("1. Add Product");
        System.out.println("2. View Products");
        System.out.println("3. Search Product");
        System.out.println("4. Delete Product");
        System.out.println("5. Back");

        System.out.print("Enter Choice : ");
    }
    
    public static void customerMenu() {

        System.out.println("\n===== CUSTOMER MANAGEMENT =====");

        System.out.println("1. Add Customer");
        System.out.println("2. View Customers");
        System.out.println("3. Back");

        System.out.print("Enter Choice : ");
    }
    
    public static void billingMenu() {

        System.out.println("\n===== BILLING & REVENUE =====");

        System.out.println("1. Generate Bill");
        System.out.println("2. Process Bill");
        System.out.println("3. Billing Report");
        System.out.println("4. Revenue Summary");
        System.out.println("5. Back");

        System.out.print("Enter Choice : ");
    }
    
    public static void inventoryControlMenu() {

        System.out.println("\n===== INVENTORY CONTROL =====");

        System.out.println("1. Low Stock Alert");
        System.out.println("2. Inventory Optimization");
        System.out.println("3. Back");

        System.out.print("Enter Choice : ");
    }
    
    public static void supplierMenu() {

        System.out.println("\n===== SUPPLIER NETWORK =====");

        System.out.println("1. View Supplier Network");
        System.out.println("2. BFS Traversal");
        System.out.println("3. DFS Traversal");
        System.out.println("4. Supplier MST");
        System.out.println("5. Back");

        System.out.print("Enter Choice : ");
    }
    
    public static void routeMenu() {

        System.out.println("\n===== ROUTE OPTIMIZATION =====");

        System.out.println("1. Shortest Route (Dijkstra)");
        System.out.println("2. Alternative Route (Bellman Ford)");
        System.out.println("3. Multi-Store Analysis (Floyd Warshall)");
        System.out.println("4. Supply Scheduling");
        System.out.println("5. Route Analysis");
        System.out.println("6. View Delivery Routes");
        System.out.println("7. Optimal Route");
        System.out.println("8. Back");

        System.out.print("Enter Choice : ");
    }
    
    public static void analyticsMenu() {

        System.out.println("\n===== SALES ANALYTICS =====");

        System.out.println("1. Revenue Analysis");
        System.out.println("2. Revenue Summary");
        System.out.println("3. Sales Analytics Dashboard");
        System.out.println("4. Sales Report Sorting");
        System.out.println("5. Product Ranking");
        System.out.println("6. Top Selling Products");
        System.out.println("7. Product Sales Ranking");
        System.out.println("8. Back");

        System.out.print("Enter Choice : ");
    }
    
    public static void optimizationMenu() {

        System.out.println("\n===== BUSINESS OPTIMIZATION =====");

        System.out.println("1. Promotion Scheduling");
        System.out.println("2. Shelf Space Optimization");
        System.out.println("3. Inventory Optimization");
        System.out.println("4. Sales Trend Analysis");
        System.out.println("5. Demand Prediction");
        System.out.println("6. Advanced Demand Prediction");
        System.out.println("7. Back");

        System.out.print("Enter Choice : ");
    }
    
    public static void reportsMenu() {

        System.out.println("\n===== REPORTS & INSIGHTS =====");

        System.out.println("1. System Report");
        System.out.println("2. Revenue Query");
        System.out.println("3. Back");

        System.out.print("Enter Choice : ");
    }
    
    public static void advancedAnalyticsMenu() {

        System.out.println("\n===== ADVANCED ANALYTICS =====");

        System.out.println("1. Revenue Query");
        System.out.println("2. Revenue Summary");
        System.out.println("3. Product Sales Ranking");
        System.out.println("4. Advanced Demand Prediction");
        System.out.println("5. Supplier Cost Optimization");
        System.out.println("6. Back");

        System.out.print("Enter Choice : ");
    }
}