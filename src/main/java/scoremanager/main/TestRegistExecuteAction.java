package scoremanager.main;

import java.util.ArrayList;
import java.util.List;

import bean.School;
import bean.Student;
import bean.Subject;
import bean.Teacher;
import bean.Test;
import dao.StudentDao;
import dao.SubjectDao;
import dao.TestDao;
import jakarta.servlet.http.HttpServletRequest;
import jakarta.servlet.http.HttpServletResponse;
import jakarta.servlet.http.HttpSession;
import tool.Action;

public class TestRegistExecuteAction extends Action {
    public void execute(HttpServletRequest req, HttpServletResponse res) throws Exception {

        HttpSession session = req.getSession();
        Teacher teacher = (Teacher) session.getAttribute("user");
        School school = teacher.getSchool();

        String subjectCd = req.getParameter("subject");
        String noStr     = req.getParameter("count");

        SubjectDao subjectDao = new SubjectDao();
        Subject subject = subjectDao.get(subjectCd, school);
        int no = Integer.parseInt(noStr);

        // 複数学生の点数を取得
        String[] studentNos = req.getParameterValues("regist");
        List<Test> list = new ArrayList<>();

        StudentDao studentDao = new StudentDao();

        for (String studentNo : studentNos) {
            String pointStr = req.getParameter("point_" + studentNo);
            if (pointStr != null && !pointStr.isEmpty()) {
                Student student = studentDao.get(studentNo);
                Test test = new Test();
                test.setStudent(student);
                test.setSubject(subject);
                test.setSchool(school);
                test.setNo(no);
                test.setPoint(Integer.parseInt(pointStr));
                test.setClassNum(student.getClassNum());
                list.add(test);
            }
        }

        TestDao testDao = new TestDao();
        testDao.save(list);

        req.getRequestDispatcher("/scoremanager/main/test_regist_done.jsp").forward(req, res);
    }
}