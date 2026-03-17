package br.comcoderbank.portaldocliente.DTOs.Responses;

import org.springframework.data.domain.Page;

import java.util.List;

public class PagedRenponse<T> {
private List<T> content;

private int page;

private  int size;

private long totalElement;

private int totalPages;

    public PagedRenponse(Page<T> PageData) {
        this.content = PageData.getContent();
        this.page = PageData.getNumber();
        this.size = PageData.getSize();
        this.totalElement = PageData.getTotalElements();
        this.totalPages = PageData.getTotalPages();
    }

    public int getSize() {
        return size;
    }

    public void setSize(int size) {
        this.size = size;
    }

    public int getPage() {
        return page;
    }

    public void setPage(int page) {
        this.page = page;
    }

    public List<T> getContent() {
        return content;
    }

    public void setContent(List<T> content) {
        this.content = content;
    }

    public long getTotalElement() {
        return totalElement;
    }

    public void setTotalElement(long totalElement) {
        this.totalElement = totalElement;
    }

    public int getTotalPages() {
        return totalPages;
    }

    public void setTotalPages(int totalPages) {
        this.totalPages = totalPages;
    }
}
