import java.sql.*;

public class Main {
    public static void main(String[] args) throws SQLException {

        Connection connection = DriverManager.getConnection("jdbc:mysql://localhost:3306/companie_db", "root", "Bebesebi2901!");


        //select cu functie
        Statement statement = connection.createStatement();
        String sqlQuerySelect = "select nume, prenume, salariu, salariu_anual(salariu) as salariu_pe_an from angajati";
        ResultSet resultSet = statement.executeQuery(sqlQuerySelect);
        while (resultSet.next()) {
            String nume = resultSet.getString("nume");
            String prenume = resultSet.getString("prenume");
            Double salariu = resultSet.getDouble("salariu");
            Double salariu_an = resultSet.getDouble("salariu_pe_an");
            System.out.println(nume + " " + prenume + " " + salariu + " " + salariu_an);
        }
        // update
        String queryUpdate = "update angajati set salariu = 999 where id = 3";
        int resultUpdate = statement.executeUpdate(queryUpdate);
        if (resultUpdate == 1) {
            System.out.println("update successful");
        } else {
            System.out.println("error in update");
        }

        // insert
        String insertQuery = "insert into angajatiProiecte values (null, 4,1,100)";
        int resultInsert = statement.executeUpdate(insertQuery);
        if(resultInsert == 1){
            System.out.println("insert successful");
        } else{
            System.out.println("error in insert");
        }

        // delete
        String deleteQuery = "delete from angajatiProiecte where id = 10";
        int resultDelete = statement.executeUpdate(deleteQuery);
        if(resultDelete == 1){
            System.out.println("delete successful");
        }else {
            System.out.println("error in delete");
        }

        //prepared statement
        String sqlPreparedStatement = "update angajati set salariu = ? where id = ?;";
        PreparedStatement statementPrepared = connection.prepareStatement(sqlPreparedStatement);

        //trimiterea parametrilor
        statementPrepared.setDouble(1,99);
        statementPrepared.setInt(2,3);

        int resultStatementPreparedUpdate = statementPrepared.executeUpdate();
        if (resultStatementPreparedUpdate == 1){
            System.out.println("actualizare cu succes");
        } else {
            System.out.println("update failed");
        }

        //apel la procedura stocata

        String call = "{call listaAngajati()}";
        CallableStatement cs = connection.prepareCall(call);
        ResultSet rs = cs.executeQuery();
        while(rs.next()){
            System.out.println(rs.getString("nume") + " " + rs.getString("prenume"));
        }

        //apel procedura sticata cu parametru OUT

        String callOut = "{call numar_angajati(?)}";
        CallableStatement cs2 = connection.prepareCall(callOut);
        cs2.registerOutParameter(1, Types.INTEGER);
        cs2.execute();
        int resultCallOut = cs2.getInt(1);
        System.out.println("total angajati = " + resultCallOut);

    }
}

