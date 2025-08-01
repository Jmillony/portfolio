package com.jmillony.wo;

        import java.io.BufferedReader;
        import java.io.InputStream;
        import java.io.InputStreamReader;
        import java.nio.charset.StandardCharsets;
        import java.sql.Connection;
        import java.sql.DriverManager;
        import java.sql.SQLException;
        import java.sql.Statement;
        import java.util.stream.Collectors;

        public class Db {
            private final String url;
            public Db() {
                String env = System.getenv("DB_URL");
                if (env == null || env.isBlank()) {
                    this.url = "jdbc:h2:./workorders;MODE=PostgreSQL;DATABASE_TO_LOWER=TRUE;AUTO_SERVER=TRUE";
                } else {
                    this.url = env;
                }
            }
            public Connection getConnection() throws SQLException {
                return DriverManager.getConnection(url, "sa", "");
            }
            public void initWithSchema() throws Exception {
                try (Connection conn = getConnection(); Statement st = conn.createStatement()) {
                    InputStream in = getClass().getClassLoader().getResourceAsStream("schema.sql");
                    if (in == null) {
                        throw new IllegalStateException("schema.sql not found on classpath");
                    }
                    String sql = new BufferedReader(new InputStreamReader(in, StandardCharsets.UTF_8))
                            .lines().collect(Collectors.joining("
"));
                    st.execute(sql);
                }
            }
        }
