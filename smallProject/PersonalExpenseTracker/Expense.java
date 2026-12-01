package smallProject.PersonalExpenseTracker;

import java.math.BigDecimal;
import java.time.LocalDate;

class Expense {
    private final int id;
    private final BigDecimal amount;
    private String description;
    private final String category;
    private final LocalDate date;

    public Expense(BigDecimal amount, String category, LocalDate date, String description, int id) {
        this.amount = amount;
        this.category = category;
        this.date = date;
        this.description = description;
        this.id = id;
    }

    
    public int getId() {
        return id;
    }

    public BigDecimal getAmount() {
        return amount;
    }

    public String getDescription() {
        return description;
    }

    public String getCategory() {
        return category;
    }

    public LocalDate getDate() {
        return date;
    }

    public void updateDescription(String description){
        this.description=description;
    }
    @Override 
    public String toString(){
        return "Expense {\n"+
               "    Id"+id+"\n"+
               "    Category"+category+"\n"+
               "    Description"+description+"\n"+
               "    Amount"+amount+"\n"+
               "    Date"+date+"\n"+
               "}";
    }
}
