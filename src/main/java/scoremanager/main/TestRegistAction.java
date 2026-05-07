package scoremanager.main;

import java.time.LocalDate;
import java.util.ArrayList;
import java.util.List;

import bean.School;
import bean.Subject;
import bean.Teacher;
import bean.Test;
import dao.ClassNumDao;
import dao.SubjectDao;
import dao.TestDao;
import jakarta.servlet.http.HttpServletRequest;
import jakarta.servlet.http.HttpServletResponse;
import jakarta.servlet.http.HttpSession;
import tool.Action;

public class TestRegistAction extends Action {
    public void execute(HttpServletRequest req, HttpServletResponse res) throws Exception {

        HttpSession session = req.getSession();
        Teacher teacher = (Teacher) session.getAttribute("user");
        School school = teacher.getSchool();

        // 入学年度リスト
        int currentYear = LocalDate.now().getYear();
        List<Integer> entYearSet = new ArrayList<>();
        for (int i = currentYear - 10; i < currentYear + 1; i++) {
            entYearSet.add(i);
        }

        // クラスリスト・科目リスト
        ClassNumDao classNumDao = new ClassNumDao();
        SubjectDao subjectDao = new SubjectDao();
        List<String> classNumSet = classNumDao.filter(school);
        List<Subject> subjectSet = subjectDao.filter(school);

        // 回数リスト（1〜5回）
        List<Integer> numSet = new ArrayList<>();
        for (int i = 1; i <= 5; i++) numSet.add(i);

        req.setAttribute("ent_year_set", entYearSet);
        req.setAttribute("class_num_set", classNumSet);
        req.setAttribute("subject_set", subjectSet);
        req.setAttribute("num_set", numSet);

        // 検索条件が送信された場合
        String f1 = req.getParameter("f1"); // 入学年度
        String f2 = req.getParameter("f2"); // クラス
        String f3 = req.getParameter("f3"); // 科目
        String f4 = req.getParameter("f4"); // 回数

        if (f1 != null && f2 != null && f3 != null && f4 != null
                && !f1.isEmpty() && !f2.isEmpty() && !f3.isEmpty() && !f4.isEmpty()) {

            int entYear = Integer.parseInt(f1);
            int num = Integer.parseInt(f4);
            Subject subject = subjectDao.get(f3, school);

            TestDao testDao = new TestDao();
            List<Test> tests = testDao.filter(entYear, f2, subject, num, school);

            req.setAttribute("tests", tests);
            req.setAttribute("f1", f1);
            req.setAttribute("f2", f2);
            req.setAttribute("f3", f3);
            req.setAttribute("f4", f4);
            req.setAttribute("subject", subject);
        }

        req.getRequestDispatcher("/scoremanager/main/test_regist.jsp").forward(req, res);
    }
}