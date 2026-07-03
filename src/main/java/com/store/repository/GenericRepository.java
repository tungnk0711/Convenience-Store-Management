package com.store.repository;

import com.store.exception.DuplicateIdException;

import java.util.ArrayList;
import java.util.LinkedHashMap;
import java.util.List;
import java.util.Map;

/**
 * Generic in-memory repository backed by a Map.
 */
public abstract class GenericRepository<T, ID> implements IRepository<T, ID> {
    protected final Map<ID, T> storage;

    protected GenericRepository() {
        this.storage = new LinkedHashMap<>();
    }

    /**
     * Extracts entity id for generic repository operations.
     */
    protected abstract ID getId(T entity);

    @Override
    public void create(T entity) throws Exception {
        ID id = getId(entity);
        if (storage.containsKey(id)) {
            throw new DuplicateIdException("Duplicate id: " + id);
        }
        // TODO: Students implement this
        storage.put(id, entity);
    }

    @Override
    public List<T> readAll() {
        return new ArrayList<>(storage.values());
    }

    @Override
    public T readById(ID id) throws Exception {
        // TODO: Students implement this
        return storage.get(id);
    }

    @Override
    public void update(ID id, T entity) throws Exception {
        // TODO: Students implement this
        storage.put(id, entity);
    }

    @Override
    public void delete(ID id) throws Exception {
        // TODO: Students implement this
        storage.remove(id);
    }
}