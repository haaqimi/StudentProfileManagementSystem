package com.csc584.controller;

import com.csc584.dao.ProfileDAO;
import com.csc584.model.ProfileBean;
import java.io.IOException;
import java.net.URLEncoder;
import java.sql.SQLException;
import java.util.List;
import javax.servlet.ServletException;
import javax.servlet.annotation.WebServlet;
import javax.servlet.http.HttpServlet;
import javax.servlet.http.HttpServletRequest;
import javax.servlet.http.HttpServletResponse;

/**
 * Controller (C in MVC).
 *
 * POST  action=save    -> insert a new profile
 * POST  action=update  -> update an existing profile
 * POST  action=delete  -> delete a profile
 * GET   action=view    -> show one profile (profile.jsp)
 * GET   action=edit    -> show the edit form (editProfile.jsp)
 * GET   (default)      -> list / search / filter profiles (viewProfiles.jsp)
 */
@WebServlet(name = "ProfileServlet", urlPatterns = {"/ProfileServlet"})
public class ProfileServlet extends HttpServlet {

    private final ProfileDAO dao = new ProfileDAO();

    // ---------------------------------------------------------------- POST
    @Override
    protected void doPost(HttpServletRequest request, HttpServletResponse response)
            throws ServletException, IOException {
        request.setCharacterEncoding("UTF-8");
        String action = request.getParameter("action");
        if (action == null || action.isEmpty()) {
            action = "save";
        }
        try {
            if ("save".equals(action)) {
                saveProfile(request, response);
            } else if ("update".equals(action)) {
                updateProfile(request, response);
            } else if ("delete".equals(action)) {
                deleteProfile(request, response);
            } else {
                response.sendRedirect(request.getContextPath() + "/ProfileServlet");
            }
        } catch (SQLException e) {
            showError(request, response, "Database error: " + e.getMessage());
        }
    }

    // ----------------------------------------------------------------- GET
    @Override
    protected void doGet(HttpServletRequest request, HttpServletResponse response)
            throws ServletException, IOException {
        request.setCharacterEncoding("UTF-8");
        String action = request.getParameter("action");
        if (action == null) {
            action = "list";
        }
        try {
            if ("view".equals(action) || "edit".equals(action)) {
                String id = request.getParameter("id");
                ProfileBean profile = (id == null) ? null : dao.findById(id);
                if (profile == null) {
                    showError(request, response, "Profile not found.");
                    return;
                }
                request.setAttribute("profile", profile);
                if ("view".equals(action)) {
                    request.setAttribute("message", messageFor(request.getParameter("msg")));
                    request.getRequestDispatcher("/profile.jsp").forward(request, response);
                } else {
                    request.getRequestDispatcher("/editProfile.jsp").forward(request, response);
                }
            } else {
                listProfiles(request, response);
            }
        } catch (SQLException e) {
            showError(request, response, "Database error: " + e.getMessage());
        }
    }

    // ------------------------------------------------------------- actions
    private void saveProfile(HttpServletRequest request, HttpServletResponse response)
            throws SQLException, IOException, ServletException {
        ProfileBean p = readBean(request);
        String error = validate(p);
        if (error == null && dao.exists(p.getStudentID())) {
            error = "Student ID " + p.getStudentID() + " already exists.";
        }
        if (error != null) {
            showError(request, response, error);
            return;
        }
        dao.insert(p);
        redirectToProfile(request, response, p.getStudentID(), "saved");
    }

    private void updateProfile(HttpServletRequest request, HttpServletResponse response)
            throws SQLException, IOException, ServletException {
        ProfileBean p = readBean(request);
        String error = validate(p);
        if (error == null && !dao.update(p)) {
            error = "Profile not found.";
        }
        if (error != null) {
            showError(request, response, error);
            return;
        }
        redirectToProfile(request, response, p.getStudentID(), "updated");
    }

    private void deleteProfile(HttpServletRequest request, HttpServletResponse response)
            throws SQLException, IOException {
        String id = request.getParameter("id");
        boolean ok = id != null && dao.delete(id);
        response.sendRedirect(request.getContextPath() + "/ProfileServlet?msg="
                + (ok ? "deleted" : "notfound"));
    }

    private void listProfiles(HttpServletRequest request, HttpServletResponse response)
            throws SQLException, ServletException, IOException {
        String keyword = request.getParameter("keyword");
        String programme = request.getParameter("programme");
        String hobby = request.getParameter("hobby");

        List<ProfileBean> profiles = dao.search(keyword, programme, hobby);
        request.setAttribute("profiles", profiles);
        request.setAttribute("programmes", dao.getProgrammes());
        request.setAttribute("keyword", keyword == null ? "" : keyword);
        request.setAttribute("selectedProgramme", programme == null ? "" : programme);
        request.setAttribute("hobby", hobby == null ? "" : hobby);
        request.setAttribute("filtered", (keyword != null && !keyword.trim().isEmpty())
                || (programme != null && !programme.trim().isEmpty())
                || (hobby != null && !hobby.trim().isEmpty()));
        request.setAttribute("message", messageFor(request.getParameter("msg")));
        request.getRequestDispatcher("/viewProfiles.jsp").forward(request, response);
    }

    // ------------------------------------------------------------- helpers
    private ProfileBean readBean(HttpServletRequest request) {
        ProfileBean p = new ProfileBean();
        p.setStudentID(clean(request.getParameter("studentID")));
        p.setName(clean(request.getParameter("name")));
        p.setProgramme(clean(request.getParameter("programme")));
        p.setEmail(clean(request.getParameter("email")));
        p.setHobbies(clean(request.getParameter("hobbies")));
        p.setIntroduction(clean(request.getParameter("introduction")));
        return p;
    }

    private String clean(String s) {
        return s == null ? "" : s.replace("\r\n", "\n").trim();
    }

    private String validate(ProfileBean p) {
        if (p.getStudentID().isEmpty() || p.getName().isEmpty()
                || p.getProgramme().isEmpty() || p.getEmail().isEmpty()) {
            return "Student ID, name, programme and email are required.";
        }
        if (p.getStudentID().length() > 20) {
            return "Student ID must be 20 characters or fewer.";
        }
        if (p.getName().length() > 100 || p.getProgramme().length() > 100
                || p.getEmail().length() > 100) {
            return "Name, programme and email must be 100 characters or fewer.";
        }
        if (p.getHobbies().length() > 255) {
            return "Hobbies must be 255 characters or fewer.";
        }
        if (p.getIntroduction().length() > 500) {
            return "Introduction must be 500 characters or fewer.";
        }
        return null;
    }

    private void redirectToProfile(HttpServletRequest request, HttpServletResponse response,
            String id, String msg) throws IOException {
        response.sendRedirect(request.getContextPath() + "/ProfileServlet?action=view&id="
                + URLEncoder.encode(id, "UTF-8") + "&msg=" + msg);
    }

    private String messageFor(String code) {
        if ("saved".equals(code)) {
            return "Profile saved successfully.";
        } else if ("updated".equals(code)) {
            return "Profile updated successfully.";
        } else if ("deleted".equals(code)) {
            return "Profile deleted.";
        } else if ("notfound".equals(code)) {
            return "That profile no longer exists.";
        }
        return null;
    }

    private void showError(HttpServletRequest request, HttpServletResponse response, String msg)
            throws ServletException, IOException {
        request.setAttribute("error", msg);
        request.getRequestDispatcher("/error.jsp").forward(request, response);
    }
}
