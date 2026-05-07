package scoremanager.main;

import bean.School;
import bean.Subject;
import bean.Teacher;
import dao.SubjectDao;
import jakarta.servlet.http.HttpServletRequest;
import jakarta.servlet.http.HttpServletResponse;
import jakarta.servlet.http.HttpSession;
import tool.Action;

public class SubjectDeleteAction extends Action {
    public void execute(HttpServletRequest req, HttpServletResponse res) throws Exception {

        String cd = req.getParameter("cd");

        HttpSession session = req.getSession();
        Teacher teacher = (Teacher) session.getAttribute("user");
        School school = teacher.getSchool();

        SubjectDao subjectDao = new SubjectDao();
        Subject subject = subjectDao.get(cd, school);

        req.setAttribute("subject_cd", subject.getCd());
        req.setAttribute("subject_name", subject.getName());

        req.getRequestDispatcher("/scoremanager/main/subject_delete.jsp").forward(req, res);
    }
}