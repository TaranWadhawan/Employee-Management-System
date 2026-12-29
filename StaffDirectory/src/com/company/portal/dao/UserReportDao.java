package com.company.portal.dao;

import java.util.List;
import com.company.portal.model.User;

/** Read-only table access (implemented with plain JDBC). */
public interface UserReportDao {

    List<User> readTable();

}
