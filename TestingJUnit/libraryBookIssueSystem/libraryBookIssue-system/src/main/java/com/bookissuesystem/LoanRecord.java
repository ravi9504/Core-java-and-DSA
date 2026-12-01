package com.bookissuesystem;

public class LoanRecord {
    private Long memberId;
    private String memberName;
    private Long bookId;
    private String bookTitle;
    private String status;

    public LoanRecord(Long bookId, String bookTitle, Long memberId, String memberName, String status) {
        this.bookId = bookId;
        this.bookTitle = bookTitle;
        this.memberId = memberId;
        this.memberName = memberName;
        this.status = status;
    }

    public Long getMemberId() {
        return memberId;
    }

    public String getMemberName() {
        return memberName;
    }

    public Long getBookId() {
        return bookId;
    }

    public String getBookTitle() {
        return bookTitle;
    }

    public String getStatus() {
        return status;
    }

}
