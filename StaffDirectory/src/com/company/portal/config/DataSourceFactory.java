package com.company.portal.config;

import javax.sql.DataSource;

import org.apache.tomcat.dbcp.dbcp2.BasicDataSource;

/**
 * Builds a pooled JDBC DataSource (the pool ships inside Tomcat).
 * Uses MySQL Connector/J when its jar is in WEB-INF/lib, otherwise the
 * bundled MariaDB driver (which speaks the same protocol).
 */
public final class DataSourceFactory {

    private static final String MYSQL_DRIVER = "com.mysql.cj.jdbc.Driver";
    private static final String MARIADB_DRIVER = "org.mariadb.jdbc.Driver";

    private DataSourceFactory() {
    }

    public static DataSource create(String host, String port, String database,
                                    String username, String password) {
        BasicDataSource ds = new BasicDataSource();
        String address = "//" + host + ":" + port + "/" + database;

        if (isPresent(MYSQL_DRIVER)) {
            ds.setDriverClassName(MYSQL_DRIVER);
            ds.setUrl("jdbc:mysql:" + address + "?createDatabaseIfNotExist=true&useSSL=false"
                    + "&allowPublicKeyRetrieval=true&characterEncoding=UTF-8");
        } else {
            ds.setDriverClassName(MARIADB_DRIVER);
            ds.setUrl("jdbc:mariadb:" + address + "?createDatabaseIfNotExist=true");
        }
        ds.setUsername(username);
        ds.setPassword(password);
        ds.setInitialSize(1);
        ds.setMaxTotal(10);
        ds.setValidationQuery("SELECT 1");
        ds.setTestOnBorrow(true);
        return ds;
    }

    private static boolean isPresent(String className) {
        try {
            Class.forName(className, false, DataSourceFactory.class.getClassLoader());
            return true;
        } catch (ClassNotFoundException e) {
            return false;
        }
    }
}
