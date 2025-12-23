import java.sql.*;
import java.sql.Date;
import  java.util.*;

class f2{

    public static Connection con;
    Scanner sc=new Scanner(System.in);
   
    public static void main(String[] args)throws  Exception {

        Scanner sc = new Scanner(System.in);

        String jdbcUrl = "jdbc:mysql://localhost:3306/h1";
        String username = "root";
        String password = "";

        // Load the MySQL JDBC driver
        Class.forName("com.mysql.cj.jdbc.Driver");

        // Establish the connection
        Connection connection = DriverManager.getConnection(jdbcUrl, username, password);

        if (connection != null) {
            System.out.println("Connected to the database!");
            connection.close();
        } else {
            System.out.println("Failed to connect to the database.");
        }


        f2 f=new f2();

        int ch;
        do{
            System.out.println("main menu");
            System.out.println("1. manage user");
            System.out.println("2. manage Elections");
            System.out.println("3. manage cadidates");
            System.out.println("4. cast vote");
            System.out.println("5. view result");
            System.out.println("6. exit");
            System.out.println("enter your choice");
            ch=sc.nextInt();

            switch(ch){
                case 1:
                        f.manageuser(con);
                break;
                case 2:
                        f.manageElections(con);
                break;
                case 3: 
                        f.managecadidates(con);
                break;
                case 4:
                        f.castvote(con);
                break;
                case 5:
                        f. viewresult(con);
                break;

                case 6:System.out.println("your exited");
                break;

                default:System.out.println("enter valid choice");
            }
            
        }while(ch !=6);
    
    } 

  
    void manageuser(Connection con) throws Exception{
        System.out.println("Manage Users");
        System.out.println("1. Add User");
        System.out.println("2. View Users");
        System.out.println("3. Update User");
        System.out.println("4. Delete User");

        int choice = sc.nextInt();
        sc.nextLine(); // Consume newline left-over

        switch (choice) {
            case 1:
                addUser();
                break;
            case 2:
                viewUsers();
                break;
            case 3:
                updateUser();
                break;
            case 4:
                deleteUser();
                break;
            default:
                System.out.println("Invalid choice");
        }  
    }


    void addUser() throws Exception{

        System.out.println("enter name");
        String username = sc.nextLine();
       
        System.out.println("enter password");
        int password = sc.nextInt();

        System.out.println("enter email");
        String email = sc.nextLine();
        sc.nextLine();

        System.out.println("enter first name");
        String  first_name = sc.nextLine();

        System.out.println("enter last name");
        String  last_name = sc.nextLine();
       

        System.out.println("enter role name");
        String  role = sc.nextLine();


        String insertUserSQL = "INSERT INTO users (username, password, email, first_name, last_name, role) VALUES (?, ?, ?, ?, ?, ?)";
        PreparedStatement pst = con.prepareStatement(insertUserSQL);
        pst.setString(1, username);
        pst.setInt(2, password);
        pst.setString(3, email);
        pst.setString(4, first_name);
        pst.setString(5, last_name);
        pst.setString(6, role);


        int r= pst.executeUpdate();
        if ( r> 0) {
          System.out.println("inserted user successfully");
        }else{
            System.out.println("not inserted");
        }

      
    }


    void updateUser()throws Exception{

        System.out.println("enter name");
        String username = sc.nextLine();
       
        System.out.println("enter password");
        int password = sc.nextInt();

        System.out.println("enter email");
        String email = sc.nextLine();

        System.out.println("enter first name");
        String  first_name = sc.nextLine();

        System.out.println("enter last name");
        String  last_name = sc.nextLine();

        System.out.println("enter last name");
        String  role = sc.nextLine();


        String insertUserSQL = "update users password=?,enail=?,frist_name=?,last_name=?,role=? where username=?";
        PreparedStatement pst = con.prepareStatement(insertUserSQL);
        pst.setString(1, username);
        pst.setInt(2, password);
        pst.setString(3, email);
        pst.setString(4, first_name);
        pst.setString(5, last_name);
        pst.setString(6, role);

        int r= pst.executeUpdate();
        if ( r> 0) {
          System.out.println("inserted user successfully");
        }else{
            System.out.println("not inserted");
        }

    }


    void deleteUser()throws Exception {

        System.out.println("enter name");
        String username = sc.nextLine();

        String sql = "delete from user where username= ?";
        PreparedStatement pst1 = con.prepareStatement(sql);
        pst1.setString(1,username);

        int affectedRows = pst1.executeUpdate();
        if (affectedRows == 0) {
            System.out.println("delete user successfully");
        }else{
            System.out.println("not inserted");
        }
    }


    void viewUsers()throws Exception {

        String sql123="select * from user";
        PreparedStatement pst1 = con.prepareStatement(sql123);

        ResultSet rs = pst1.executeQuery();
        while (rs.next()) {

            String username=rs.getString("username");
            int password=rs.getInt("password");
            String  email=rs.getString(" email");
            String first_name =rs.getString("first_name");
            String last_name=rs.getString("last_name");
            String role=rs.getString("role");
           
            System.out.println("username: " + username + ", password: " + password + ",email: " + email + ", first_name: " + first_name +",last_name:" + last_name +",role:"+role);
        }
    }


    void manageElections(Connection con) throws Exception{
        System.out.println("Manage Elections");
        System.out.println("1. Add Election");
        System.out.println("2. View Elections");
        System.out.println("3. Update Election");
        System.out.println("4. Delete Election");

        int choice = sc.nextInt();
        sc.nextLine(); // Consume newline left-over

        switch (choice) {
            case 1:
                addElection();
                break;
            case 2:
                viewElections();
                break;
            case 3:
                updateElection();
                break;
            case 4:
                deleteElection();
                break;
            default:
                System.out.println("Invalid choice");
        }
    }


    void updateElection()throws Exception{
       
        System.out.println("enter electionName");
        String electionName = sc.nextLine();
       
        System.out.println("enter  description");
        String description = sc.nextLine();

        System.out.println("enter startDate");
        String startDate = sc.nextLine();

        System.out.println("enter endDate");
        String endDate = sc.nextLine();

        System.out.println("enter electionid");
        int election_id = sc.nextInt();

        String SQL = "update election set  electionName=?,description=?, start_date=?, end_date=? where election_id=?";
        PreparedStatement pst1 = con.prepareStatement(SQL);
        pst1.setString(1, electionName);
        pst1.setString(2, description);
        pst1.setString(3, startDate);
        pst1.setString(4, endDate);
        pst1.setInt(5, election_id);

        
        int affectedRows = pst1.executeUpdate();
        if (affectedRows == 0) {
            System.out.println("update user successfully");
        }else{
            System.out.println("not inserted");
        }


    }


    void deleteElection() throws Exception{

        System.out.println("enter electionid");
        int election_id = sc.nextInt();

        String sql = "delete from election where election_id = ?";
        PreparedStatement pst1 = con.prepareStatement(sql);
        pst1.setInt(1,election_id);

        int affectedRows = pst1.executeUpdate();
        if (affectedRows == 0) {
            System.out.println("delete user successfully");
        }else{
            System.out.println("not inserted");
        }

    }


    void viewElections()throws Exception {

    String sql11 = "select * from election";
    PreparedStatement pst1 = con.prepareStatement(sql11);

    ResultSet rs = pst1.executeQuery();
        while (rs.next()) {
            String election_name= rs.getString("election_name");
            String description  = rs.getString("description ");
            String startDate  = rs.getString("start_date");
            String endDate   = rs.getString(" end_date");
            int election_id  = rs.getInt("election_id ");

            System.out.println("election_name: " + election_name + ", description: " + description + ", start_date: " + startDate + ", endDate: " + endDate +",election_id:"+election_id);
        }
    }
    

    void addElection() throws Exception {
        
        System.out.println("enter electionName");
        String electionName = sc.nextLine();
       
        System.out.println("enter  description");
        String description = sc.nextLine();

        System.out.println("enter startDate");
        String startDate = sc.nextLine();

        System.out.println("enter endDate");
        String endDate = sc.nextLine();

        System.out.println("enter electionid");
        int election_id = sc.nextInt();

        String insertElectionSQL = "INSERT INTO elections (election_name, description, start_date, end_date,election_id) VALUES (?, ?, ?, ?,?)";
        PreparedStatement pst1 = con.prepareStatement(insertElectionSQL);
        pst1.setString(1, electionName);
        pst1.setString(2, description);
        pst1.setDate(3, Date.valueOf(startDate));
        pst1.setDate(4, Date.valueOf(endDate));
        pst1.setInt(5, election_id);

        int affectedRows = pst1.executeUpdate();
        if (affectedRows == 0) {
            System.out.println("inserted user successfully");
        }else{
            System.out.println("not inserted");
        }
     
    }


    void  managecadidates(Connection con)throws Exception {
        System.out.println("Manage Candidates");
        System.out.println("1. Add Candidate");
        System.out.println("2. View Candidates");
        System.out.println("3. Update Candidate");
        System.out.println("4. Delete Candidate");

        int choice = sc.nextInt();
        sc.nextLine(); // Consume newline left-over

        switch (choice) {
            case 1:
                addCandidate();
                break;
            case 2:
                viewCandidates();
                break;
            case 3:
                updateCandidate();
                break;
            case 4:
                deleteCandidate();
                break;
            default:
                System.out.println("Invalid choice");
        }
    }


    void addCandidate() throws Exception {

        String insertCandidateSQL = "INSERT INTO candidates (user_id, election_id) VALUES (?, ?)";
 
        System.out.println("enter userid of candidate");
        int userId = sc.nextInt();

        System.out.println("enter electtionid of candidate");
        int  electionId = sc.nextInt();
    
        PreparedStatement p = con.prepareStatement(insertCandidateSQL);
        p.setInt(1, userId);
        p.setInt(2, electionId);

        int affectedRows = preparedStatement.executeUpdate();
        if (affectedRows == 0) {
           System.out.println("Registering candidate failed, no rows affected.");
        } else {
            System.out.println("Candidate registered successfully.");
        }

    }
    void updateCandidate()throws Exception {

        System.out.println("update userid of candidate");
        int userId = sc.nextInt();

        System.out.println("update electtionid of candidate");
        int  electionId = sc.nextInt();
      
        String SQL = "update candidate set electtionid=? where userid=?";
        PreparedStatement pst1 = con.prepareStatement(SQL);
        pst1.setInt(1, userId);
        pst1.setInt(2, electionId);
        

        int affectedRows = pst1.executeUpdate();
        if (affectedRows == 0) {
            System.out.println("update user successfully");
        }else{
            System.out.println("not inserted");
        }

    }

  
    void deleteCandidate()throws Exception {

        System.out.println("update userid of candidate");
        int userId = sc.nextInt();

        System.out.println("update electtionid of candidate");
        int  electionId = sc.nextInt();

        String sql = "delete from candidate where userId= ?, electtionid=?";
        PreparedStatement pst1 = con.prepareStatement(sql);
        pst1.setInt(1,userId);
        pst1.setInt(2, electionId);
        

        int affectedRows = pst1.executeUpdate();
        if (affectedRows == 0) {
            System.out.println("delete user successfully");
        }else{
            System.out.println("not inserted");
        }
    }

    void viewCandidates()throws Exception {

        String sql123="select * from user";
        PreparedStatement pst1 = con.prepareStatement(sql123);

        ResultSet rs = pst1.executeQuery();
        while (rs.next()) {
           
            int  userId=rs.getInt("userId");
            int electionId=rs.getInt("electionId");

           
            System.out.println("userId: " + userId + ", electionId: " + electionId );
        }
    }


    void castvote(Connection con){
        System.out.println("Cast Vote");
        System.out.println("Select Election:");
        // Display available elections
        int electionId = sc.nextInt();
        sc.nextLine(); // Consume newline left-over

        System.out.println("Select Candidate:");
        // Display available candidates for selected election
        int candidateId = sc.nextInt();
        sc.nextLine(); // Consume newline left-over

        // Cast vote logic
    }

    void  viewresult(Connection con){
        System.out.println("View Results");
        System.out.println("Select Election:");
        // Display available elections
        int electionId = sc.nextInt();
        sc.nextLine(); // Consume newline left-over

        // Display results for selected election
    }

}