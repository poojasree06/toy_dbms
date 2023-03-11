import java.io.*;
import java.util.*;

// class table
class Table {
    // create a table 
    public static void create_table(String tabname) throws IOException {
        File tableFile = new File(tabname + ".txt");
        if (tableFile.createNewFile()) {
            System.out.println("Table created: " + tableFile.getName());
        } else {
            System.out.println("Table already exists.");
        }
    }
   // add an attribute to the table
    public static void add_attribute(String tabname, String attr_type, String attr_name) throws IOException {
        FileWriter writer = new FileWriter(tabname + ".txt", true);
        writer.write(attr_name + ":" + attr_type + ",");
        writer.close();
    }
    // insert a row into a table
    public static void insert_into(String tabname, String datarow) throws IOException {
        FileWriter writer = new FileWriter(tabname + ".txt", true);
        String newLine = System.getProperty("line.separator");
        writer.write(newLine+datarow);
        writer.close();
    }
    // load table - to load a table from disk
    public static List<String[]> load_table(String tabname) throws IOException {
        List<String[]> tableData = new ArrayList<>();
        BufferedReader reader = new BufferedReader(new FileReader(tabname + ".txt"));
        String line;
        while ((line = reader.readLine()) != null) {
            String[] dataRow = line.split(",");
            tableData.add(dataRow);
        }
        reader.close();
        return tableData;
    }
    
    // save table function to save table in disk
    public static void save_table(String tabname,List<String[]> tableData) throws IOException {
        FileWriter writer = new FileWriter(tabname + ".txt");
        for (String[] dataRow : tableData) {
            String row = String.join(",", dataRow);
            String newLine = System.getProperty("line.separator");
            writer.write(row +newLine);
        }
        writer.close();
    }
    // select * from table
    public void display_table(String tabname) throws IOException {
        List<String[]> tableData = new ArrayList<>();
        BufferedReader reader = new BufferedReader(new FileReader(tabname + ".txt"));
        String line;
        while ((line = reader.readLine()) != null) {
            String[] dataRow = line.split(",");
            for (int i=0;i<dataRow.length;i++){
                System.out.print(dataRow[i]+" ");
            }
            System.out.println();
        }
        reader.close();
        // return tableData;
    }
    
}

public class cs20b002_dbengine{
    public static void main(String[] args) throws IOException {
        try {
            // take input from user
            // Scanner sc=new Scanner(System.in);  
            // System.out.println("Enter File Name: ");
            // String file_name= sc.nextLine(); 
            // Scanner scanner = new Scanner(new File(file_name));
            Scanner scanner = new Scanner(new File("cs20b002.query.code"));
            ArrayList<String> instructions = new ArrayList<String>(); 
            while (scanner.hasNextLine()) {
                String ins=scanner.nextLine();  
                if(ins!=""){
                    instructions.add(ins);      
                }
            }
            scanner.close();
            String attributelist="";
            Table table_obj=new Table();
            for(int i=0;i<instructions.size();i++){
                String ins=instructions.get(i);
                String parts[] =ins.split(" ");
                String execute="";
                if(parts[0].equals("create_table")){
                    attributelist="";
                    // create table
                    table_obj.create_table(parts[1]);
                }
                if(parts[0].equals("add_attribute")){
                    attributelist+=parts[3];
                    attributelist+=" ";
                    //add attribute to table
                    table_obj.add_attribute(parts[1],parts[2],parts[3]);
                }
                if(parts[0].equals("insert_into")){
                    table_obj.insert_into(parts[1],parts[2]);
                    //load table from disk
                    List<String[]> tableData = table_obj.load_table(parts[1]);
                    // System.out.println("display table\n");
                    // table_obj.display_table(parts[1]);
                    // save table to disk
                    table_obj.save_table(parts[1],tableData);
                }
            }
        }catch (FileNotFoundException e) {
            System.out.println("No such file exists!!!");
                e.printStackTrace();
        }
    }
}