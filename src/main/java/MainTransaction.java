import java.net.ConnectException;
import java.sql.Connection;
import java.sql.DriverManager;
import java.sql.PreparedStatement;
import java.sql.SQLException;

public class MainTransaction {
    public static void main(String[] args) throws SQLException {
        try{
            Connection connection = DriverManager.getConnection("jdbc:mysql://localhost:3306/companie_db", "root", "Bebesebi2901!");
            connection.setAutoCommit(false);

            try{
                PreparedStatement preparedStatement1 = connection.prepareStatement("update angajati set salariu = salariu + ? where id = ?");
                PreparedStatement preparedStatement2 = connection.prepareStatement("update proiecte set buget = buget - ? where id = ?");

                preparedStatement1.setDouble(1, 3000);
                preparedStatement1.setInt(2,1);

                preparedStatement2.setDouble(1,500);
                preparedStatement2.setInt(2, 999);

                preparedStatement1.executeUpdate();
                preparedStatement2.executeUpdate();
                connection.commit();
            }catch(Exception e){
                connection.rollback(); // daca apare eroare se anuleaza toate modificarile
                throw e;
            }
            connection.setAutoCommit(true);

        } catch (SQLException e) {
            throw e;
        }
    }
}
