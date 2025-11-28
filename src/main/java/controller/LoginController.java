package controller;

import java.io.IOException;

import javax.servlet.RequestDispatcher;
import javax.servlet.ServletException;
import javax.servlet.annotation.WebServlet;
import javax.servlet.http.HttpServlet;
import javax.servlet.http.HttpServletRequest;
import javax.servlet.http.HttpServletResponse;
import javax.servlet.http.HttpSession;

@WebServlet("/login")
public class LoginController extends HttpServlet {
	private static final long serialVersionUID = 1L;

	protected void doPost(HttpServletRequest req, HttpServletResponse res) throws ServletException, IOException {

		req.setCharacterEncoding("UTF-8");
		// フォームからの入力値を取得 
		String userId = req.getParameter("userId");
		String password = req.getParameter("password");
		String name = req.getParameter("name");

		// セッションにユーザー情報を保存 
		HttpSession session = req.getSession();
		session.setAttribute("userId", userId);
		session.setAttribute("password", password);
		session.setAttribute("name", name);

		// loginResult.jsp にフォワード 
		RequestDispatcher rd = req.getRequestDispatcher("/jsp/loginResult.jsp");
		rd.forward(req, res);
	}
}