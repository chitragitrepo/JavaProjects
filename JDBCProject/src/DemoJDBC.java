import java.sql.*; // imported the package

public class DemoJDBC {
    public static void main(String[] args) throws Exception{
        /*
        JDBC --> java database connection
for connecting to the database we need to follow the below steps: ----
1. import the packages (java packages)
2. Load the Driver(load and register)
3. Register Driver
4. Create Connection
5. Create Statement
6. Execute Statement and process the results
7. Close the connection
         */

        //for PreparedStatement
        int sid = 101;
        String sname = "Max";
        int smarks = 67;

                // if u use mySQL or any other then we can use jdbc:mySQL:ur_database_name
        String url = "jdbc:postgresql://localhost:5432/myprojectdatabase";// u should give the database address here
        String userName = "postgres";
        String password = "Chitra@447";
        //String sqlQuery = "select studname from student where studid = 1"; // using this query we execute the statement
         //String sqlQuery = "select * from student";

        // CRUD operations --> create, read, update, delete
        // insert
        //String sqlQuery = "insert into student values (7, 'jonh', 56)";
        //update
        //String sqlQuery = "update student set studname='max' where studid=7";
        //delete
        //String sqlQuery = "delete from student where studid=7";

        // for preparedStatements
        String sqlQuery = "insert into student values (?,?,?)";

        // loading the driver
        try
        {
            Class.forName("org.postgresql.Driver");
        }catch (ClassNotFoundException e){
            System.out.println(e);
        }
        Connection connection = DriverManager.getConnection(url,userName,password); // connection is created
        System.out.println("Connection Established");
        Statement st = connection.createStatement(); // statement is created
        //ResultSet rs = st.executeQuery(sqlQuery);// we are storing data in result set
        //System.out.println(rs.next());
//        String name = rs.getString("studname");
//        System.out.println("Name of the student is : "+ name);// -- this both lines are used to get a single coloum value

        // the below code is used get the whole table data
//        while (rs.next()){
//            System.out.print(rs.getInt(1) + " - ");
//            System.out.print(rs.getString(2) + " - ");
//            System.out.println(rs.getInt(3));
//        }
        Connection con = DriverManager.getConnection(url, userName, password);
        Statement stj = con.createStatement();

        // for CRUD operations
//        boolean status = st.execute(sqlQuery);
//        System.out.println("the status is : "+status);


        //PreparedStatements are used when we get the input from the user so for example if we have data which is mentioned like above sname, sid, smarks
        PreparedStatement pst = connection.prepareStatement(sqlQuery);
        pst.setInt(1, sid);
        pst.setString(2, sname);
        pst.setInt(3, smarks);

        pst.execute();


        connection.close();
        System.out.println("Connection Closed");

    }
}
