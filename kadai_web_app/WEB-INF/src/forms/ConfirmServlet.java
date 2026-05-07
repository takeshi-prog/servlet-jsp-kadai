package forms;

import java.io.IOException;
import java.util.Objects;

import javax.servlet.RequestDispatcher;
import javax.servlet.ServletException;
import javax.servlet.http.HttpServlet;
import javax.servlet.http.HttpServletRequest;
import javax.servlet.http.HttpServletResponse;

public class ConfirmServlet extends HttpServlet {
	public void doPost(HttpServletRequest request, HttpServletResponse response)
		throws ServletException, IOException {
		
		// リクエスト・レスポンスの設定
		request.setCharacterEncoding("UTF-8");
		response.setContentType("text/html; charset=UTF-8");
		
		// JSPからのリクエストデータ取得
		String name = request.getParameter("name");
		String email = request.getParameter("email");
		String address = request.getParameter("address");
		String phoneNumber = request.getParameter("phone_number");
		
		// リクエストスコープに保存
		request.setAttribute("name", name );
		request.setAttribute("email", email);
		request.setAttribute("address", address);
		request.setAttribute("phone_number", phoneNumber);
		
		// データが存在しない場合は空文字に置き換え
		name = Objects.toString(name, "");
		email = Objects.toString(email, "");
		address = Objects.toString(address, "");
		phoneNumber = Objects.toString(phoneNumber, "");
		
		// フォワードによる画面遷移
		RequestDispatcher dispatcher = request.getRequestDispatcher("/pages/confirmPage.jsp");
		dispatcher.forward(request, response);
	}
}








