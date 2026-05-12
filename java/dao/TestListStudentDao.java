package dao;

import java.sql.Connection;
import java.sql.PreparedStatement;
import java.sql.ResultSet;
import java.sql.SQLException;
import java.util.ArrayList;
import java.util.List;

import bean.Student;
import bean.TestListStudent;

public class TestListStudentDao extends Dao {

    private String baseSql = "select t.no, t.point, s.name as subject_name, t.subject_cd from test t join subject s on t.subject_cd = s.cd and t.school_cd = s.school_cd where t.student_no = ? and t.school_cd = ? order by t.subject_cd, t.no";

    private List<TestListStudent> postFilter(ResultSet rSet) throws Exception {
        List<TestListStudent> list = new ArrayList<>();
        while (rSet.next()) {
            TestListStudent t = new TestListStudent();
            t.setSubjectName(rSet.getString("subject_name"));
            t.setSubjectCd(rSet.getString("subject_cd"));
            t.setNum(rSet.getInt("no"));
            t.setPoint(rSet.getInt("point"));
            list.add(t);
        }
        return list;
    }

    public List<TestListStudent> filter(Student student) throws Exception {
        List<TestListStudent> list = new ArrayList<>();
        Connection connection = getConnection();
        PreparedStatement statement = null;

        try {
            statement = connection.prepareStatement(baseSql);
            statement.setString(1, student.getNo());
            statement.setString(2, student.getSchool().getCd());
            ResultSet rSet = statement.executeQuery();
            list = postFilter(rSet);
        } catch (Exception e) {
            throw e;
        } finally {
            if (statement != null) {
                try { statement.close(); } catch (SQLException sqle) { throw sqle; }
            }
            if (connection != null) {
                try { connection.close(); } catch (SQLException sqle) { throw sqle; }
            }
        }
        return list;
    }
}