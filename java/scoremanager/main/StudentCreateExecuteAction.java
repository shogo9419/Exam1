package scoremanager.main;

import bean.School;
import bean.Student;
import bean.Teacher;
import dao.StudentDao;
import jakarta.servlet.http.HttpServletRequest;
import jakarta.servlet.http.HttpServletResponse;
import jakarta.servlet.http.HttpSession;
import tool.Action;

public class StudentCreateExecuteAction extends Action {
    public void execute(HttpServletRequest req, HttpServletResponse res) throws Exception {

        // リクエストパラメータを取得
        String no         = req.getParameter("no");
        String name       = req.getParameter("name");
        String entYearStr = req.getParameter("ent_year");
        String classNum   = req.getParameter("class_num");

        // セッションからログインユーザ（Teacher）を取得し、学校情報を取り出す
        HttpSession session = req.getSession();
        Teacher teacher = (Teacher) session.getAttribute("user");
        School school = teacher.getSchool();

        // Studentオブジェクトに値をセット
        Student student = new Student();
        student.setNo(no);
        student.setName(name);
        student.setEntYear(Integer.parseInt(entYearStr));
        student.setClassNum(classNum);
        student.setAttend(true);
        student.setSchool(school);

        // DBに登録
        StudentDao studentDao = new StudentDao();
        studentDao.save(student);

        // 学生登録完了画面へフォワード
        req.getRequestDispatcher("/scoremanager/main/student_create_done.jsp").forward(req, res);
    }
}