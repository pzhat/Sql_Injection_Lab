package sql_injection.dao;

import sql_injection.model.User;
import sql_injection.util.DBConnection;
import java.sql.*;

public class UserDAO {
    private String lastQuery;

    public String getLastQuery() {
        return lastQuery;
    }

    public User loginLevel1(String username, String password) throws Exception {
        String query = "SELECT username, password FROM users WHERE username='" + username +
                "' AND password=MD5('" + password + "')";
        System.out.println("DEBUG SQL Level 1: " + query);
        try (Connection conn = DBConnection.getConnection();
             Statement stmt = conn.createStatement();
             ResultSet rs = stmt.executeQuery(query)) {
            if (rs.next()) return new User(rs.getString(1), rs.getString(2));
        }
        return null;
    }

    public User loginLevel2(String username, String password) throws Exception {
        String query = "SELECT username, password FROM users WHERE username=\"" + username +
                "\" AND password=MD5(\"" + password + "\")";
        System.out.println("DEBUG SQL Level 2: " + query);
        try (Connection conn = DBConnection.getConnection();
             Statement stmt = conn.createStatement();
             ResultSet rs = stmt.executeQuery(query)) {
            if (rs.next()) return new User(rs.getString(1), rs.getString(2));
        }
        return null;
    }

    public User loginLevel3(String username, String password) throws Exception {
        String query = "SELECT username, password FROM users WHERE username=LOWER('" + username + "') AND password=MD5('" + password + "')";
        System.out.println("DEBUG SQL Level 3: " + query);
        try (Connection conn = DBConnection.getConnection();
             Statement stmt = conn.createStatement();
             ResultSet rs = stmt.executeQuery(query)) {
            if (rs.next()) return new User(rs.getString(1), rs.getString(2));
        }
        return null;
    }

    public User loginLevel4(String username, String password) throws Exception {
        String[] sqlKeywords = {
                "union", "select", "from", "insert", "update", "delete",
                "drop", "create", "alter", "order by", "group by", "having",
                "where", "or", "and", "exec", "execute", "sp_", "xp_",
                "--", "/*", "*/", ";", "char", "nchar", "varchar", "nvarchar",
                "waitfor", "delay", "benchmark", "sleep"
        };

        String usernameLower = username.toLowerCase();
        String passwordLower = password.toLowerCase();

        for (String keyword : sqlKeywords) {
            if (usernameLower.contains(keyword) || passwordLower.contains(keyword)) {
                throw new Exception("SQLI detected");
            }
        }

        username = username.replace("\"", "").replace("'", "");
        password = password.replace("\"", "").replace("'", "");
        String query = "SELECT username, password FROM users WHERE username=\"" + username + "\" AND password=MD5(\"" + password + "\")";
        System.out.println("DEBUG SQL Level 4: " + query);

        try (Connection conn = DBConnection.getConnection();
             Statement stmt = conn.createStatement();
             ResultSet rs = stmt.executeQuery(query)){
            if (rs.next()) return new User(rs.getString(1), rs.getString(2));
        }
        return null;
    }
    // Level 5
    public User getUserByUsername(String username) throws Exception {
        String query = "SELECT username, password FROM users WHERE username='" + username + "'";
        System.out.println("DEBUG GetUser: " + query);
        try (Connection conn = DBConnection.getConnection();
             Statement stmt = conn.createStatement();
             ResultSet rs = stmt.executeQuery(query)) {
            if (rs.next()) {
                return new User(rs.getString("username"), rs.getString("password"));
            }
        }
        return null;
    }
    // Level 6
    public String getContentById(String id) throws Exception {
        String query = "SELECT content FROM posts WHERE id=" + id;
        System.out.println("DEBUG GetContent: " + query);
        try (Connection conn = DBConnection.getConnection();
             Statement stmt = conn.createStatement();
             ResultSet rs = stmt.executeQuery(query)) {
            return rs.next() ? rs.getString(1) : "Not found";
        }
    }
    // Level 7
    public String getEmailByUsername(String username) throws Exception {
        String query = "SELECT email FROM users WHERE username='" + username + "'";
        System.out.println("DEBUG GetEmail: " + query);
        try (Connection conn = DBConnection.getConnection();
             Statement stmt = conn.createStatement();
             ResultSet rs = stmt.executeQuery(query)) {
            return rs.next() ? rs.getString(1) : "Not found";
        }
    }
    // Level 7
    public boolean registerUser(String username, String password) throws Exception {
        String query = "INSERT INTO users (username, password) VALUES (?, MD5(?))";
        System.out.println("DEBUG RegisterUser: " + query);
        try (Connection conn = DBConnection.getConnection();
             PreparedStatement ps = conn.prepareStatement(query)) {
            ps.setString(1, username);
            ps.setString(2, password);
            return ps.executeUpdate() > 0;
        }
    }
    // Level 8
    public boolean updateEmail(String email, String username) throws Exception {
        String query = "UPDATE users SET email='" + email + "' WHERE username='" + username + "'";
        System.out.println("DEBUG UpdateEmail: " + query);
        try (Connection conn = DBConnection.getConnection();
             Statement stmt = conn.createStatement()) {
            return stmt.executeUpdate(query) > 0;
        }
    }


    public User loginLevel9(String username, String password) throws Exception {
        String[] sqlKeywords = {
                "union", "select", "from", "insert", "update", "delete",
                "drop", "create", "alter", "order by", "group by", "having",
                "where", "or", "and", "exec", "execute", "sp_", "xp_"
        };

        String usernameLower = username.toLowerCase();
        String passwordLower = password.toLowerCase();

        System.out.println("DEBUG: usernameLower = " + usernameLower);
        System.out.println("DEBUG: passwordLower = " + passwordLower);

        for (String keyword : sqlKeywords) {
            if (usernameLower.contains(keyword) || passwordLower.contains(keyword)) {
                throw new Exception("SQLI detected (matched keyword: " + keyword + ")");
            }
        }

        username = username.replace("\"", "").replace("'", "");
        password = password.replace("\"", "").replace("'", "");

        String query = "SELECT username, password FROM users WHERE username=\"" + username +
                "\" AND password=MD5(\"" + password + "\")";

        System.out.println("DEBUG: Executing query = " + query);
        lastQuery = query;

        try (Connection conn = DBConnection.getConnection();
             Statement stmt = conn.createStatement();
             ResultSet rs = stmt.executeQuery(query)) {

            if (rs.next()) {
                return new User(rs.getString(1), rs.getString(2));
            }
        }

        return null;
    }


    public User loginLevel10(String username, String password) throws Exception {
        if (username == null || password == null) return null;

        String inputLower = username.toLowerCase();
        String[] blockedKeywords = { "union", "--", "/*", "*/" };
        for (String keyword : blockedKeywords) {
            if (inputLower.contains(keyword)) return null;
        }

        String query = "SELECT username, password FROM users WHERE username = '" + username +
                "' AND password = '" + password + "'";
        System.out.println("DEBUG SQL Level 10: " + query);

        try (Connection conn = DBConnection.getConnection();
             Statement stmt = conn.createStatement();
             ResultSet rs = stmt.executeQuery(query)) {
            if (rs.next()) return new User(rs.getString("username"), rs.getString("password"));
        }
        return null;
    }


    public User loginLevel11(String username, String password) throws Exception {
        String[] sqlKeywords = {
                "union", "select", "from", "insert", "update", "delete",
                "drop", "create", "alter", "order by", "group by", "having",
                "where", "or", "and", "exec", "execute", "sp_", "xp_", "case", "when", "ascii", "substring", "then",
                "sleep", "end"
        };

        String usernameLower = username.toLowerCase();
        String passwordLower = password.toLowerCase();

        System.out.println("DEBUG: usernameLower = " + usernameLower);
        System.out.println("DEBUG: passwordLower = " + passwordLower);

        for (String keyword : sqlKeywords) {
            if (usernameLower.contains(keyword) || passwordLower.contains(keyword)) {
                throw new Exception("SQLI detected (matched keyword: " + keyword + ")");
            }
        }

        username = username.replace("\"", "").replace("'", "");
        password = password.replace("\"", "").replace("'", "");

        String query = "SELECT username, password FROM users WHERE username=\"" + username +
                "\" AND password=MD5(\"" + password + "\")";

        System.out.println("DEBUG: Executing query = " + query);
        lastQuery = query;

        try (Connection conn = DBConnection.getConnection();
             Statement stmt = conn.createStatement();
             ResultSet rs = stmt.executeQuery(query)) {

            if (rs.next()) {
                return new User(rs.getString(1), rs.getString(2));
            }
        }

        return null;
    }
}
