package com.example.soccergamemanager;
import java.util.*;
import java.util.function.Predicate;
import java.util.stream.Collectors;

public class Repository<T extends SoccerEntity> {
    private List<T> items = new ArrayList<>();
    public void add(T item) {
        items.add(item); }
    public List<T> getAll() {
        return items; }
    public List<T> filter(Predicate<T> p) {
        return items.stream().filter(p).collect(Collectors.toList());
    }
}