import java.io.IOException;
import java.sql.Connection;
import java.sql.DriverManager;
import java.sql.PreparedStatement;
import java.sql.ResultSet;
import jakarta.servlet.annotation.WebServlet;
import jakarta.servlet.http.HttpServlet;
import jakarta.servlet.http.HttpServletRequest;
import jakarta.servlet.http.HttpServletResponse;

@WebServlet("/login")
public class LoginServlet extends HttpServlet {
    static final String URL  = 
              "jdbc:postgresql://localhost:5432/skilldb";
    static final String USER = "postgres";
    static final String PASS = "postgres";
    @Override
    protected void doPost(HttpServletRequest req, HttpServletResponse resp)
            throws IOException {
        String userId   = req.getParameter("userId");
        String password = req.getParameter("password");
        // user_idとpasswordの両方が一致する行があるかを確認するSQL。
        // 「?」は値を後からセットするプレースホルダ（PreparedStatementで安全に埋め込む）
        String sql = "SELECT user_name FROM user_tbl WHERE user_id = ? AND password = ?";
        Connection conn = null;
        PreparedStatement ps = null;
        ResultSet rs = null;
        try {
            // この環境ではドライバの自動読み込みが効かないため明示ロードが必須
            // （ClassNotFoundExceptionも下のcatch(Exception e)でまとめて受ける）
            Class.forName("org.postgresql.Driver");
            conn = DriverManager.getConnection(URL, USER, PASS);
            ps = conn.prepareStatement(sql);
            ps.setString(1, userId);
            ps.setString(2, password);
            rs = ps.executeQuery();
            if (rs.next()) {
                // 一致あり → 名前だけ持たせてwelcome.jspへforward
                req.setAttribute("userName", rs.getString("user_name"));
                req.getRequestDispatcher("welcome.jsp").forward(req, resp);
            } else {
                // 一致なし → login.jspへforward（エラー表示）
                req.setAttribute("error", "IDまたはパスワードが違います");
                req.getRequestDispatcher("login.jsp").forward(req, resp);
            }
        } catch (Exception e) {
            e.printStackTrace();
            req.setAttribute("error", "システムエラーが発生しました");
            try {
                req.getRequestDispatcher("login.jsp").forward(req, resp);
            } catch (Exception ignore) {
            }
        } finally {
            close(rs);
            close(ps);
            close(conn);
        }
    }
    // finallyでの後始末をまとめる小さなヘルパー（try/catch自体は温存したまま短縮）
    private static void close(AutoCloseable c) {
        if (c != null) {
            try { c.close(); } catch (Exception e) { /* 無視 */ }
        }
    }
}
