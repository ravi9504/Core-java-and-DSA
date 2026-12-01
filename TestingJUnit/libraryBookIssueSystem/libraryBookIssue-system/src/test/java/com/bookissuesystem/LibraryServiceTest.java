
package com.bookissuesystem;
import java.util.Arrays;
import java.util.List;

import static org.junit.jupiter.api.Assertions.assertEquals;
import org.junit.jupiter.api.Test;
import org.junit.jupiter.api.extension.ExtendWith;
import org.mockito.ArgumentCaptor;
import static org.mockito.ArgumentMatchers.any;
import org.mockito.InjectMocks;
import org.mockito.Mock;
import static org.mockito.Mockito.times;
import static org.mockito.Mockito.verify;
import static org.mockito.Mockito.when;
import org.mockito.junit.jupiter.MockitoExtension;

/**
 * Unit test for simple App.
 */
@ExtendWith(MockitoExtension.class)
public class LibraryServiceTest {

    /**
     Your test must:
1. Use @ExtendWith(MockitoExtension.class).
2. Mock LoanRepository.
3. Inject the mock into the real LibraryService.
4. Create one library member and three books.
5. Configure the repository mock to return the passed loan record.
6. Call issueBooks().
7. Verify that save() was called exactly three times.
8. Use ArgumentCaptor<LoanRecord> to capture all three arguments.
9. Use getAllValues() to retrieve the captured records.
10. Assert the correct member, book titles, IDs, and "ISSUED" status.
Expected business data
Book ID	Book title
101	Clean Code
102	Effective Java
103	Head First Design Patterns

Member: ID 1, name "Ravi".
     */
    @Mock
    private LoanRepository loanRepository;
    @InjectMocks
    private LibraryService libraryService;
    @Test
    public void shouldCaptureMultipleBookIssue() {
        // Arrange: create member
        LibraryMember libraryMember= new LibraryMember(1L,"Ravi");
        //Arrange: create books
        List<Book>books= Arrays.asList(
            new Book(101L,"Clean Code"),
            new Book(102L,"Effective Java"),
            new Book(103l, "Head First Design Patterns")
        );
        // stub repository  :   configure the repository mock to return the passed loan record
        when(loanRepository.save(any(LoanRecord.class))).thenAnswer(invocation->invocation.getArgument(0));

        // Act:   call actual service method  .......... 6. Call issueBooks().
        List<LoanRecord>result= libraryService.issuedBooks(libraryMember,books);
        // Assert retuned list size
        assertEquals(3, result.size());
        // verify repository interaction
        verify(loanRepository,times(3)).save(any(LoanRecord.class));

        //  Capture all arguments passed to save()
        ArgumentCaptor<LoanRecord>captor= ArgumentCaptor.forClass(LoanRecord.class);

        verify(loanRepository,times(3)).save(captor.capture());
        // retrieve all the captured records    
        List<LoanRecord>capturedRecords= captor.getAllValues();
        //Assert Captured records
        assertEquals(3, capturedRecords.size());
        assertEquals(1L, capturedRecords.get(0).getMemberId());
        assertEquals("Ravi", capturedRecords.get(0).getMemberName());
        assertEquals(101L, capturedRecords.get(0).getBookId());
        assertEquals("Clean Code", capturedRecords.get(0).getBookTitle());
        assertEquals("ISSUED", capturedRecords.get(0).getStatus());
        assertEquals(102L, capturedRecords.get(1).getBookId());
        assertEquals("Effective Java", capturedRecords.get(1).getBookTitle());

        assertEquals(103L, capturedRecords.get(2).getBookId());
        assertEquals("Head First Design Patterns",
                     capturedRecords.get(2).getBookTitle());
    }
}
