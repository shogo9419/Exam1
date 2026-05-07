package dao;

import java.sql.Connection;
import java.sql.PreparedStatement;
import java.sql.ResultSet;
import java.sql.SQLException;
import java.util.ArrayList;
import java.util.LinkedHashMap;
import java.util.List;
import java.util.Map;

import bean.School;
import bean.Subject;
import bean.TestListSubject;

public class TestListSubjectDao extends Dao {

    private String baseSql = "select t.student_no, st.name as student_name, t.class_num, st.ent_year, t.no, t.point from test t join student st on t.student_no = st.no where t.school_cd = ? and t.ent_year = ? and t.class_num = ? and t.subject_cd = ? order by t.student_no, t.no";

    private List<TestListSubject> postFilter(ResultSet rSet) throws Exception {
        Map<String, TestListSubject> map = new LinkedHashMap<>();
        while (rSet.next()) {
            String studentNo = rSet.getString("student_no");
            TestListSubject t = map.get(studentNo);
            if (t == null) {
                t = new TestListSubject();
                t.setStudentNo(studentNo);
                t.setStudentName(rSet.getString("student_name"));
                t.setClassNum(rSet.getString("class_num"));
                t.setEntYear(rSet.getInt("ent_year"));
                map.put(studentNo, t);
            }
            t.putPoint(rSet.getInt("no"), rSet.getInt("point"));
        }
        return new ArrayList<>(map.values());
    }

    public List<TestListSubject> filter(int entYear, String classNum, Subject subject, School school) throws Exception {
        List<TestListSubject> list = new ArrayList<>();
        Connection connection = getConnection();
        PreparedStatement statement = null;

        try {
            statement = connection.prepareStatement(baseSql);
            statement.setString(1, school.getCd());
            statement.setInt(2, entYear);
            statement.setString(3, classNum);
            statement.setString(4, subject.getCd());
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