package com.example.football_exhibition.dto;

import java.util.List;

public class PagedResponse<T> {
    private List<T> content;
    private int page;
    private int size;
    private long totalElements;
    private String sortBy;
    private String direction;

    public PagedResponse(List<T> content, int page, int size, long totalElements, String sortBy, String direction) {
        this.content = content;
        this.page = page;
        this.size = size;
        this.totalElements = totalElements;
        this.sortBy = sortBy;
        this.direction = direction;
    }

    public static <T> PagedResponse<T> of(List<T> content, int page, int size, long totalElements, String sortBy, String direction) {
        return new PagedResponse<>(content, page, size, totalElements, sortBy, direction);
    }

    public List<T> getContent() { return content; }
    public int getPage() { return page; }
    public int getSize() { return size; }
    public long getTotalElements() { return totalElements; }
    public String getSortBy() { return sortBy; }
    public String getDirection() { return direction; }

    public void setContent(List<T> content) { this.content = content; }
    public void setPage(int page) { this.page = page; }
    public void setSize(int size) { this.size = size; }
    public void setTotalElements(long totalElements) { this.totalElements = totalElements; }
    public void setSortBy(String sortBy) { this.sortBy = sortBy; }
    public void setDirection(String direction) { this.direction = direction; }
}
