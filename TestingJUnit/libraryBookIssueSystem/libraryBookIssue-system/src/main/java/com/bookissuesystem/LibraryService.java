package com.bookissuesystem;

import java.util.ArrayList;
import java.util.List;


public class LibraryService {
    private final LoanRepository loanRepository;
    public LibraryService(LoanRepository loanRepository){
        this.loanRepository=loanRepository;
    }
    public List<LoanRecord>issuedBooks(LibraryMember member,List<Book>books){
        List<LoanRecord>issuedRecords= new ArrayList<>();

        for (Book book : books) {
            LoanRecord record= new LoanRecord(
                book.getId(),book.getTitle(),member.getId(),member.getName(),"ISSUED"
            );

            LoanRecord saveRecord= loanRepository.save(record);
            issuedRecords.add(saveRecord);

        }
        return issuedRecords;
    }
}
