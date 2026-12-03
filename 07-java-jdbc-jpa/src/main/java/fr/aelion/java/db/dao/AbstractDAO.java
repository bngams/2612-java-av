package fr.aelion.java.db.dao;

import fr.aelion.java.db.datasources.DB;
import fr.aelion.java.db.entities.Contact;

import java.sql.Connection;
import java.sql.SQLException;
import java.util.List;

public abstract class AbstractDAO<T,I> {

    protected final Connection conn;

    public AbstractDAO() {
        this.conn = DB.getConn();
    }

    public abstract List<T> findAll() throws SQLException;
    public abstract T findOne() throws SQLException;

}
