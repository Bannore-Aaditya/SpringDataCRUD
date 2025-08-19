package College1.Database.Service.JDBCTeacherService;

import College1.Database.Entity.Teacher;
import College1.Database.Repository.JDBCTeacher.TeacherRepo;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.jdbc.core.JdbcTemplate;
import org.springframework.stereotype.Repository;
import org.springframework.stereotype.Service;

import java.sql.*;
import java.util.List;
import java.util.Optional;

@Repository
public class TeacherService implements TeacherRepo {

    //Using Mannual Connection
//    public Optional<Teacher> delete(int id){
//        Connection con = null;
//        PreparedStatement ps = null;
//        PreparedStatement ps1 = null;
//        ResultSet result = null;
//        ResultSet result1 = null;
//        Teacher teacher1 = null;
//        try {
//            con = DriverManager.getConnection("jdbc:mysql://localhost:3306/testdb","root","root");
//
//            ps1 = con.prepareStatement("Select id, name, address, position1 from teacher Where id =?");
//            ps1.setInt(1,id);
//            result1 = ps1.executeQuery();
//
//            if (result1.next()){
//                teacher1 = new Teacher(
//                        result1.getInt("id"),
//                        result1.getString("name"),
//                        result1.getString("address"),
//                        result1.getString("position1")
//                );
//            }
//
//
//            ps = con.prepareStatement("Delete from Teacher where id = ?");
//            ps.setInt(1, id);
//            result = ps.executeQuery();
//
//
//        } catch (SQLException e) {
//            throw new RuntimeException(e);
//        }finally {
//            if (result != null) {
//                try {
//                    result.close();
//                } catch (SQLException e) {}
//            }
//            if (result1 != null) {
//                try {
//                    result1.close();
//                } catch (SQLException e) {}
//            }
//            if (ps != null) {
//                try {
//                    ps.close();
//                } catch (SQLException e) {}
//            }
//            if (ps1 != null) {
//                try {
//                    ps1.close();
//                } catch (SQLException e) {}
//            }
//            if (con != null) {
//                try {
//                    con.close();
//                } catch (SQLException e) {}
//            }
//        }
//
//        if(teacher1 != null){ return Optional.of(teacher1);}
//        return Optional.empty();
//    }

    //Using JDBC Template
    private JdbcTemplate jdbcTemplate;

//    public JdbcTemplate getJdbcTemplate() {
//        return jdbcTemplate;
//    }
//    @Autowired
//    public void setJdbcTemplate(JdbcTemplate jdbcTemplate) {
//        this.jdbcTemplate = jdbcTemplate;
//    }

    @Autowired
    public TeacherService(JdbcTemplate jdbcTemplate){
        this.jdbcTemplate = jdbcTemplate;
       // jdbcTemplate.execute("create table if not exists Teacher (id VARCHAR(20) PRIMARY,name VARCHAR(20),address VARCHAR(50),position1 VARCHAR(10) );");
    }

    private Teacher mapRowToIngredient(ResultSet row, int rowNum)
            throws SQLException {
        return new Teacher(
                row.getInt ("id"),
                row.getString("name"),
                row.getString("address"),
                row.getString("position1")
        );
    }
    @Override
    public List<Teacher> findAll(){
        return jdbcTemplate.query(
                "select id, name, address, position1 from Teacher",
                this::mapRowToIngredient);
    }

    @Override
    public Optional<Teacher> findById(int id) {
        List<Teacher> result = jdbcTemplate.query(
                "Select id, name, address, position1 from Teacher where id = ?",
                this::mapRowToIngredient,
                id
        );
        return result.size() ==0?
                Optional.empty():
                Optional.of(result.get(0));
    }

    @Override
    public Teacher save(Teacher teacher) {
        jdbcTemplate.update(
                "insert into Teacher (id, name, address, position1) values (?,?,?,?);",
                teacher.getId(),
                teacher.getName(),
                teacher.getAddress(),
                teacher.getPosition1()        );
        return teacher;
    }

    public Teacher update(Teacher teacher, int id){
        jdbcTemplate.update(
                "Update Teacher Set position1 = ? Where id = ?",
                teacher.getPosition1(),
                id
        );
        return teacher;
    }

    public Optional<Teacher> delete(int id) {
        List<Teacher> result = jdbcTemplate.query(
                "Select id, name, address, position1 from Teacher where id = ?",
                this::mapRowToIngredient,
                id
        );
        jdbcTemplate.update("Delete From Teacher Where id = ?", id);
        return result.size() ==0?
                Optional.empty():
                Optional.of(result.get(0));
    }



}
