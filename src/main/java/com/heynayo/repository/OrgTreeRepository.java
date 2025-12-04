package com.heynayo.repository;

import com.heynayo.models.Employee;

import java.io.IOException;

public interface OrgTreeRepository {
    Employee createOrgTreeFromSource(String source) throws IOException;
}
