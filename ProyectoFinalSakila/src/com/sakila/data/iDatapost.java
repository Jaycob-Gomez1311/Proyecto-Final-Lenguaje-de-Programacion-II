package com.sakila.data;

import java.util.List;

public interface iDatapost<T> {

    T post(T entity) throws Exception;
    T get(int id) throws Exception;
    List<T> getAll() throws Exception;
    List<T> get(String filter) throws Exception;
    T put(T entity) throws Exception;
    boolean delete(int id) throws Exception;
}
