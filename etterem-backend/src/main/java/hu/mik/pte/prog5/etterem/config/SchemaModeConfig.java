package hu.mik.pte.prog5.etterem.config;

import org.springframework.boot.hibernate.autoconfigure.HibernatePropertiesCustomizer;
import org.springframework.context.annotation.Bean;
import org.springframework.context.annotation.Configuration;

import javax.sql.DataSource;
import java.sql.Connection;
import java.sql.ResultSet;
import java.sql.SQLException;

@Configuration
public class SchemaModeConfig {

    @Bean
    public HibernatePropertiesCustomizer schemaModeCustomizer(DataSource dataSource) {
        return props -> {
            try (Connection c = dataSource.getConnection();
                 ResultSet rs = c.getMetaData().getTables(null, "public", "%", new String[]{"TABLE"})) {
                boolean empty = !rs.next();
                props.put("hibernate.hbm2ddl.auto", empty ? "create" : "validate");
            } catch (SQLException e) {
                throw new IllegalStateException("Nem érhető el az adatbázis", e);
            }
        };
    }
}