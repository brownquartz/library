package com.learning2.library.dto;

public class ModifyBookInventoryRequest {

    private Integer totalCopies;    // 전체 권수

    private Integer availableCopies;    // 이용 가능 권수

    public ModifyBookInventoryRequest(Integer totalCopies, Integer availableCopies) {
        this.totalCopies = totalCopies;
        this.availableCopies = availableCopies;
    }

    public Integer getTotalCopies() {
        return totalCopies;
    }

    public void setTotalCopies(Integer totalCopies) {
        this.totalCopies = totalCopies;
    }

    public Integer getAvailableCopies() {
        return availableCopies;
    }

    public void setAvailableCopies(Integer availableCopies) {
        this.availableCopies = availableCopies;
    }

}
