import java.util.Scanner;
import java.util.ArrayList;
public class Lab3 {
    public static void main(String[] args) {
    Scanner myScan=new Scanner(System.in);

    int loop=1;
    ArrayList<String[]> phonebook=new ArrayList<>();
    System.out.println("[Phonebook]");
    while (loop>0){
        System.out.println("1. Add contact");
        System.out.println("2. Remove contact ");
        System.out.println("3. List contacts");
        System.out.println("4. Search contacts");
        System.out.println("5. Quit");
		System.out.println("6. Delete all contacts");
        System.out.print("Enter option: ");
        int choice=myScan.nextInt();

        if (choice==1){
            System.out.print("Enter the contact's name: ");
            myScan.nextLine();
            String contact_name=myScan.nextLine();
            System.out.print("Enter the contact's phone number: ");
            String contact_phonenum=myScan.nextLine();
            String[] contact_info=new String[2];
            contact_info[0]=contact_name;
            contact_info[1]=contact_phonenum;
            phonebook.add(contact_info);
            System.out.println("Contact added.");
            System.out.println();
            }

        if (choice==2){
            System.out.print("Enter contact to remove: ");
            myScan.nextLine();
            String contact_remove=myScan.nextLine();
            boolean removed=false;
            for (int i=0; i< phonebook.size(); i++){
                String[] search=phonebook.get(i);
                if (search[0].equals(contact_remove)){
                    phonebook.remove(search);
                    removed=true;
                    break;
                }
            }
            if (removed==true){
                System.out.println("Contact deleted.");
            }else{
                System.out.println("No contact with that name");
            }
            System.out.println();
        }

        if (choice==3){
            if (phonebook.size()==0){
                System.out.println("The phonebook is empty.");
            }else{
                System.out.println("Listing all contacts...");
                for (int i=0; i< phonebook.size(); i++){
                    String[] find=phonebook.get(i);
                    System.out.println("Name: "+find[0]+" | Phone: "+find[1]);
                }
                System.out.println("Done listing contacts.");
            }
            System.out.println();
        }

        if (choice==4){
            boolean empty=true;
            System.out.print("Enter keyword to search: ");
            myScan.nextLine();
            String contact_keyword=myScan.nextLine();
            System.out.println("Searching all contacts for keyword...");
            for (int i=0; i< phonebook.size(); i++){
                String[] find=phonebook.get(i);
                if (find[0].contains(contact_keyword)){
                    System.out.println("Name: "+find[0]+" | Phone: "+find[1]);
                    empty=false;
                }
            }
            if (empty==true){
                System.out.println("No contacts contained the keyword.");
            }
            System.out.println();
        }

        if (choice==5){
            System.out.print("Shutting off...");
            break;
        }
		
		if (choice==6){
			System.out.print("Clearing all contacts");
			myScan.nextLine();
			phonebook.clear();
		}
        }

    }
    }

