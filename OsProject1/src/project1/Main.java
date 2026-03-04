package project1;
import java.util.Scanner;
public class Main {
	public static void main(String[] args) throws Exception {
	    double startTime1=System.nanoTime();
		String CVSValue="";
		int CVSColumn=-1 ;
		Scanner sc = new Scanner(System.in);
		System.out.println("choose from the following:");
		System.out.println("a.Region");
		System.out.println("b.Country");
		System.out.println("c.Item Type");
		System.out.println("d.Sales Channel");
		String choice =sc.nextLine();
		if(choice.equalsIgnoreCase("a")) {
			CVSColumn=0;//region
			System.out.println("Enter the region:");
			CVSValue=sc.nextLine();
			}
		else if (choice.equalsIgnoreCase("b")) {	
			CVSColumn=1;//country
			System.out.println("Enter the country:");
			CVSValue=sc.nextLine();
		}
		else if (choice.equalsIgnoreCase("c")) {
			CVSColumn=2;//item type
			System.out.println("Enter the Item Type:");
			CVSValue=sc.nextLine();
			}
		else if (choice.equalsIgnoreCase("d")) {
			CVSColumn=3;//sales channel
			System.out.println("Enter the Sales Channel:");
			CVSValue=sc.nextLine();
			
		}
		else {
            System.out.println("Invalid choice");
            return;
        }
	    double endTime1 = System.nanoTime();
	   /* MultiThreading.approachMultiThread(2,CVSColumn, CVSValue);
	    MultiThreading.approachMultiThread(4,CVSColumn, CVSValue);
	    MultiThreading.approachMultiThread(8,CVSColumn, CVSValue);
	    MultiThreading.approachMultiThread(16,CVSColumn, CVSValue);
		MultiThreading.approachMultiThread(20,CVSColumn, CVSValue);*/
	      Naive.approachNaive(CVSColumn, CVSValue);
		//Multiprocessing.approachMultiProcess(2,CVSColumn, CVSValue);
	  /* Multiprocessing.approachMultiProcess(2,CVSColumn, CVSValue);
	    Multiprocessing.approachMultiProcess(4,CVSColumn, CVSValue);
	    Multiprocessing.approachMultiProcess(8,CVSColumn, CVSValue);
	    Multiprocessing.approachMultiProcess(16,CVSColumn, CVSValue);
	    Multiprocessing.approachMultiProcess(20,CVSColumn, CVSValue);*/
		}}

