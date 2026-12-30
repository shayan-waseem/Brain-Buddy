package com.brainbuddy.app.interfaces;

import java.util.List;

public interface Repository<T, I> {
    T getById(I id);
    List<T> getAll();
    long insert(T item);
    boolean update(T item);
    boolean delete(I id);
}
