import java.sql.Connection;
import java.sql.PreparedStatement;
import java.sql.ResultSet;
import java.sql.SQLException;
import java.util.ArrayList;
import java.util.List;

public class AngajatRepo {

    public List<Angajat> getAll() {
        String sql = "select * from angajati;";
        List<Angajat> angajatList = new ArrayList<>();

        try {
            Connection connection = DataBase.getConnection();
            PreparedStatement preparedStatement = connection.prepareStatement(sql);
            ResultSet rs = preparedStatement.executeQuery();


            while (rs.next()) {
                Angajat a = new Angajat();
                a.setId(rs.getInt("id"));
                a.setNume(rs.getString("nume"));
                a.setPrenume(rs.getString("prenume"));
                a.setSalariu(rs.getDouble("salariu"));

                angajatList.add(a);
            }

        } catch (SQLException e) {
            e.printStackTrace();
        }
        return angajatList;
    }

    public List<AngajatViewRow> getAngajatiCuDepartamentSiSupervizor() {
        String sql = "select a.id, a.nume, a.prenume, a.salariu, d.nume as departament, s.nume as manager_nume, s.prenume as manager_prenume from angajati a left join departamente d on d.id = a.dep_id left join angajati s on s.id = a.manager_id;";
        List<AngajatViewRow> angajatList = new ArrayList<>();
        try {
            Connection connection = DataBase.getConnection();
            PreparedStatement ps = connection.prepareStatement(sql);
            ResultSet rs = ps.executeQuery();
            while (rs.next()) {
                AngajatViewRow a = new AngajatViewRow();
                a.setId(rs.getInt("id"));
                a.setNume(rs.getString("nume"));
                a.setPrenume(rs.getString("prenume"));
                a.setSalariu(rs.getDouble("salariu"));
                a.setDepartament(rs.getString("departament"));
                a.setNumeManager(rs.getString("manager_nume"));
                a.setPrenumeManager(rs.getString("manager_prenume"));
                angajatList.add(a);

            }

        } catch (SQLException e) {
            e.printStackTrace();
        }

        return angajatList;

    }

    public void insertAngajat(String nume, String prenume, String cnp, double salariu, int departamentId, int supervizorId) {
        String sql = "insert into angajati (id, nume, prenume, cnp, salariu, dep_id, manager_id) values (null, ?,?,?,?,?,?)";
        try {
            Connection connection = DataBase.getConnection();
            PreparedStatement ps = connection.prepareStatement(sql);
            ps.setString(1, nume);
            ps.setString(2, prenume);
            ps.setString(3, cnp);
            ps.setDouble(4, salariu);
            ps.setInt(5, departamentId);
            ps.setInt(6, supervizorId);
            int result = ps.executeUpdate();
            if (result != 0) {
                System.out.println("insert cu succes al angajatului");
            } else {
                System.out.println("insert failed");
            }
        } catch (SQLException e) {
            e.printStackTrace();
        }
    }


    public void updateSalariu(int angajatId, double salariuNou) {
        String sql = "update angajati set salariu = ? where id = ?";
        try {
            Connection connection = DataBase.getConnection();
            PreparedStatement ps = connection.prepareStatement(sql);
            ps.setDouble(1, salariuNou);
            ps.setInt(2, angajatId);
            int result = ps.executeUpdate();
            if (result != 0) {
                System.out.println("update cu succes al angajatului");
            } else {
                System.out.println("update failed");
            }

        } catch (SQLException e) {
            e.printStackTrace();
        }
    }

    public void deleteAngajat(int angajatId){
        String sql = "delete angajati where id = ?";
        try{
            Connection connection = DataBase.getConnection();
            PreparedStatement ps = connection.prepareStatement(sql);
            ps.setInt(1, angajatId);
            int result = ps.executeUpdate();
            if (result != 0) {
                System.out.println("delete cu succes al angajatului");
            } else {
                System.out.println("delete failed");
            }

        } catch (SQLException e) {
            e.printStackTrace();
        }
    }

    public void countAngajati(){
        String sql = "select count(*) as total from angajati";
        try{
            Connection connection = DataBase.getConnection();
            PreparedStatement ps = connection.prepareStatement(sql);
            ResultSet rs= ps.executeQuery();
            rs.next();
            System.out.println("total angajati = " + rs.getInt("total"));

        } catch (SQLException throwables) {
            throwables.printStackTrace();
        }
    }
    public void avgSalariu(){
        String sql = "select avg(salariu) as medie from angajati";
        try{
            Connection connection = DataBase.getConnection();
            PreparedStatement ps = connection.prepareStatement(sql);
            ResultSet rs= ps.executeQuery();
            rs.next();
            System.out.println("medie salariu = " + rs.getInt("medie"));

        } catch (SQLException throwables) {
            throwables.printStackTrace();
        }
    }

}

