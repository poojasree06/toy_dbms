import java.io.File;
import java.io.FileWriter; 
import java.util.Scanner;
import java.util.ArrayList;
import java.io.FileNotFoundException;
import java.io.IOException;  

public class cs20b002_parser {

  static void generate_code(ArrayList<String> instructions,String[]intermediate_code){
      int no_of_attr=0;
      String curr_table_name="";
      for(int i=0;i<instructions.size();i++){
        String ins=instructions.get(i);
        String parts[] =ins.split(" ");
        String code="";
        if(parts.length==4 && parts[0].equals("create") && parts[1].equals("table")){
          curr_table_name=parts[2];
          no_of_attr=Integer.parseInt(parts[3]);
          code+="create_table ";
          code+=parts[2];
        }
        if(parts.length==2){
          code+="add_attribute ";
          code+=curr_table_name;
          code+=" ";
          code+=parts[0];
          code+=" ";
          code+=parts[1];
        }
        if(parts.length==4  && parts[0].equals("insert") && parts[1].equals("into")){
          code+="insert_into ";
          code+=parts[2];
          code+=" ";
          code+=parts[3];
        }
        intermediate_code[i]=code;
      }
  }


  static void create_file(){
      try {
        File myObj = new File("cs20b002.query.code");
        if (myObj.createNewFile()) {
          System.out.println("File created: " + myObj.getName());
        } else {
          System.out.println("File already exists.");
        }
     } 
      catch (IOException e) {
        System.out.println("An error occurred.");
        e.printStackTrace();
      }
  }

  public static void main(String[] args) {
   try {
      // Scanner sc=new Scanner(System.in);  
      // System.out.println("Enter File Name: ");
      // String file_name= sc.nextLine(); 
			// Scanner scanner = new Scanner(new File(file_name));
      Scanner scanner = new Scanner(new File("cs20b002.query"));
      ArrayList<String> instructions = new ArrayList<String>(); 
			while (scanner.hasNextLine()) {
        String ins=scanner.nextLine();  
        if(ins!=""){
          instructions.add(ins);        
        }
			}
			scanner.close();
      String[] intermediate_code=new String[instructions.size()];
      create_file();
      generate_code(instructions,intermediate_code);
  
      try{

        FileWriter f0 = new FileWriter("cs20b002.query.code");
        String newLine = System.getProperty("line.separator");
        for(int i=0;i<intermediate_code.length;i++)
        {
            f0.write(intermediate_code[i]+  newLine);
        }
        f0.close();
      }
      catch (IOException e) {
        System.out.println("An error occurred.");
        e.printStackTrace();
      }

		} 
    catch (FileNotFoundException e) {
      System.out.println("No such file exists!!!");
			e.printStackTrace();
		}
  }
}