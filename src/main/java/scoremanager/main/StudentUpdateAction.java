package scoremanager.main;

import java.util.List;

import bean.School;
import bean.Student;
import bean.Teacher;
import dao.ClassNumDao;
import dao.StudentDao;
import jakarta.servlet.http.HttpServletRequest;
import jakarta.servlet.http.HttpServletResponse;
import jakarta.servlet.http.HttpSession;
import tool.Action;

public class StudentUpdateAction extends Action {
    public void execute(HttpServletRequest req, HttpServletResponse res) throws Exception {

        // セッションからログインユーザ（Teacher）を取得し、学校情報を取り出す
        HttpSession session = req.getSession();
        Teacher teacher = (Teacher) session.getAttribute("user");
        School school = teacher.getSchool();

        // リクエストパラメータから学生番号を取得
        String no = req.getParameter("no");

        // DBから学生情報を取得
        StudentDao studentDao = new StudentDao();
        Student student = studentDao.get(no);

        // リクエストに学生情報をセット
        req.setAttribute("no", student.getNo());
        req.setAttribute("name", student.getName());
        req.setAttribute("ent_year", student.getEntYear());
        req.setAttribute("class_num", student.getClassNum());
        req.setAttribute("is_attend", student.isAttend());

        // クラス番号リストをDBから取得
        ClassNumDao classNumDao = new ClassNumDao();
        List<String> class_num_set = classNumDao.filter(school);
        req.setAttribute("class_num_set", class_num_set);

        // 学生変更画面へフォワード
        req.getRequestDispatcher("/scoremanager/main/student_update.jsp").forward(req, res);
    }
}