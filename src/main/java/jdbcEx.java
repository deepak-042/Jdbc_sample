    import java.sql.*;

    public class jdbcEx {
        static final String DB_URL = "jdbc:mysql://localhost:3306/{$DATABASE NAME}";
        static final String QUERY = "SELECT id, first, last, age FROM Employees";
        static final String JDBC_DRIVER = "com.mysql.cj.jdbc.Driver";
        static final String username = " "; //username
        static final String password = ""; //password

        public static void main(String[] args) {
            try{
                Class.forName(JDBC_DRIVER);
                //creating a connection
                Connection conn = DriverManager.getConnection(DB_URL,username,password);

                //executing query through statement
                Statement smt = conn.createStatement();
                ResultSet res = smt.executeQuery(QUERY);

                //through prepared statement
                //String prep_query = "SELECT id , first , last, age FROM Employees where age = ?";

                //query for inserting into table
                String sql_query = "INSERT INTO Employees value(103,56,'d','k')";

                //query for updating records into table
                String sql_update = "UPDATE Employees" + " SET age = 56 where id is 101";

                //query for deleting records
                String sql_del = "DELETE FROM Employees" + " where id = 103";

                //PreparedStatement psmt = conn.prepareStatement(prep_query);
                //Statement update_smt = conn.createStatement();
                //psmt.setInt(1 , 18);
                //update_smt.executeUpdate(sql_query);
                //update_smt.executeUpdate(sql_update);
                //update_smt.executeUpdate(sql_del);
                //ResultSet res = psmt.executeQuery();

                while(res.next()){
                    int id = res.getInt("id");
                    String first = res.getString("first");
                    String last = res.getString("last");
                    int age = res.getInt("age");
                    System.out.print("ID: " + id);
                    System.out.print(", First: " + first);
                    System.out.print(", Last: " + last);
                    System.out.println(", Age: " + age);

                }
                res.close();
                smt.close();
                //psmt.close();
                //update_smt.close();
                conn.close();
            } catch (ClassNotFoundException e) {
                System.out.println("unable to load driver class");
            } catch (SQLException e) {
                throw new RuntimeException(e);
                //System.out.println("cannot open connection");
            }
        }
    }
