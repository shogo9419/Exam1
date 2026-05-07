package scoremanager.main;

import java.time.LocalDate;
import java.util.ArrayList;
import java.util.List;

import bean.School;
import bean.Teacher;
import dao.ClassNumDao;
import jakarta.servlet.http.HttpServletRequest;
import jakarta.servlet.http.HttpServletResponse;
import jakarta.servlet.http.HttpSession;
import tool.Action;

public class StudentCreateAction extends Action {
    public void execute(HttpServletRequest req, HttpServletResponse res) throws Exception {

        // セッションからログインユーザ（Teacher）を取得し、学校情報を取り出す
        HttpSession session = req.getSession();
        Teacher teacher = (Teacher) session.getAttribute("user");
        School school = teacher.getSchool();

        // 入学年度リスト：今年を基準に10年前から10年後まで
        int currentYear = LocalDate.now().getYear();
        List<Integer> ent_year_set = new ArrayList<>();
        for (int y = currentYear - 10; y <= currentYear + 10; y++) {
            ent_year_set.add(y);
        }
        req.setAttribute("ent_year_set", ent_year_set);

        // クラス番号リストをDBから取得
        ClassNumDao classNumDao = new ClassNumDao();
        List<String> class_num_set = classNumDao.filter(school);
        req.setAttribute("class_num_set", class_num_set);

        // 学生登録画面へフォワード
        req.getRequestDispatcher("/scoremanager/main/student_create.jsp").forward(req, res);
    }
}