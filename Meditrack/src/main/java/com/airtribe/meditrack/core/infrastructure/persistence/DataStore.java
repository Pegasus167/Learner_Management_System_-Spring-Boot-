package com.airtribe.meditrack.core.infrastructure.persistence;

import com.airtribe.meditrack.core.common.Constants;

import java.util.ArrayList;
import java.util.List;
import java.util.Optional;
import java.util.function.Predicate;
import java.util.stream.Collectors;

/**
 * Generic DataStore using Java Generics to provide unified CRUD operations.
 *
 * @param <T> type of data stored
 */
public abstract class DataStore<T> {
    protected final List<T> data = new ArrayList<>();
    protected final String filePath;
    protected final List<String> headers;

    public DataStore(String fileName, List<String> headers) {
        this.filePath = Constants.DEFAULT_CSV_DIR + "/" + fileName;
        this.headers = headers;
        loadData();
        registerShutdownHook();
    }

    /**
     * Converts CSV row to object.
     *
     * @param row CSV row
     * @return object
     */
    protected abstract T fromCSV(List<String> row);

    /**
     * Converts object to CSV row.
     *
     * @param item object
     * @return CSV row
     */
    protected abstract List<String> toCSV(T item);

    /**
     * Loads data from CSV file.
     */
    protected void loadData() {
        List<T> items = CSVUtil.readCSV(filePath, this::fromCSV);
        data.addAll(items);
        System.out.println("Loaded " + data.size() + " items from " + filePath);
    }

    /**
     * Saves all data to CSV file.
     */
    public void saveData() {
        CSVUtil.writeCSV(filePath, headers, this::toCSV, data);
        System.out.println("Saved " + data.size() + " items to " + filePath);
    }

    /**
     * Adds an item to the data store.
     *
     * @param item item to add
     */
    public void add(T item) {
        data.add(item);
        saveData();
    }

    /**
     * Updates an item in the data store.
     *
     * @param item item to update
     */
    public void update(T item) {
        int index = findIndex(item);
        if (index != -1) {
            data.set(index, item);
            saveData();
        }
    }

    /**
     * Finds index of an item.
     *
     * @param item item to find
     * @return index or -1 if not found
     */
    protected abstract int findIndex(T item);

    /**
     * Finds all items matching the predicate.
     *
     * @param predicate search condition
     * @return list of matching items
     */
    public List<T> findAll(Predicate<T> predicate) {
        return data.stream()
                .filter(predicate)
                .collect(Collectors.toList());
    }

    /**
     * Finds first item matching the predicate.
     *
     * @param predicate search condition
     * @return optional item
     */
    public Optional<T> findFirst(Predicate<T> predicate) {
        return data.stream()
                .filter(predicate)
                .findFirst();
    }

    /**
     * Gets all items.
     *
     * @return all items
     */
    public List<T> getAll() {
        return new ArrayList<>(data);
    }

    /**
     * Removes an item from the data store.
     *
     * @param item item to remove
     * @return true if removed
     */
    public boolean remove(T item) {
        boolean removed = data.remove(item);
        if (removed) {
            saveData();
        }
        return removed;
    }

    /**
     * Registers a shutdown hook to save data.
     */
    private void registerShutdownHook() {
        Runtime.getRuntime().addShutdownHook(new Thread(this::saveData));
    }
}
