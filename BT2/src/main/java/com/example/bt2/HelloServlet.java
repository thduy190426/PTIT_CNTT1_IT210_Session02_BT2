package com.example.bt2;

import javax.servlet.ServletException;
import javax.servlet.annotation.WebServlet;
import javax.servlet.http.HttpServlet;
import javax.servlet.http.HttpServletRequest;
import javax.servlet.http.HttpServletResponse;
import javax.servlet.RequestDispatcher;

import java.io.IOException;
import java.util.ArrayList;
import java.util.List;

@WebServlet("/report")
public class HelloServlet extends HttpServlet {

    @Override
    protected void doGet(HttpServletRequest request, HttpServletResponse response)
            throws ServletException, IOException {

        List<Student> students = new ArrayList<>();
        students.add(new Student("Nguyễn Thị Bình", 92));
        students.add(new Student("Trần Minh Khoa", 75));
        students.add(new Student("Lê Thu Hà", 55));
        students.add(new Student("Phạm Duy An", 48));

        request.setAttribute("studentList", students);
        request.setAttribute("reportTitle", "Báo cáo điểm cuối kỳ");

        RequestDispatcher rd = request.getRequestDispatcher("/WEB-INF/views/report.jsp");
        rd.forward(request, response);
    }
}