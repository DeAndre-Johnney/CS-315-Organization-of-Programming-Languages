import java.util.List;
import java.util.ArrayList;
import java.util.LinkedList;
public class Journal implements Citation{
    //Class variables for the Journal class
    String title = "";
    String refID = "";
    String pageNums = "";
    String refType = "";
    List<String> authors;
    int year = 0;
    int volume = 0;
    String periodical = "";
    String month = "";

    //Constructor for a Journal object
    public Journal(String title, String refID, String pageNums, String refType, List<String> authors, int year, int volume, String periodical, String month){
        this.title = title;
        this.refID = refID;
        this.pageNums = pageNums;
        this.refType = refType;
        this.authors = authors;
        this.year = year;
        this.volume = volume;
        this.periodical = periodical;
        this.month = month;
    }
    
    public Citation clone()
    {
        Journal citationDeepCopy = new Journal(title, refID, pageNums, refType, authors, year, volume, periodical, month);
        citationDeepCopy.setTitle(title);
        citationDeepCopy.setRefID(refID);
        citationDeepCopy.setPageNums(pageNums);
        citationDeepCopy.setRefType(refType);
        citationDeepCopy.setAuthors(List.copyOf(authors));
        citationDeepCopy.setYear(year);
        citationDeepCopy.setVolume(volume);
        citationDeepCopy.setPeriodical(periodical);
        citationDeepCopy.setMonth(month);
        return citationDeepCopy;
    }

    //Getter methos for Journal

   //returns the reference ID for the citation 
   public String getRefId()
    {
        return refID;
    }

    //returns the reference type
    public String getRefType()
    {
        return refType;
    }

    //returns the pages of the journal that are being referenced
    public String getPageNums()
    {
        return pageNums;
    }

    //returns the title of the journal
    public String getTitle()
    {
        return title;
    }

    //returns the list of authors
    public List<String> getAuthors()
    {
        return authors;
    }

    //returns the year of publication
    public int getYear()
    {
        return year;
    }

    //returns the volume of the journal
    public int getVolume()
    {
        return volume;
    }

    //returns the journal's periodical
    public String getPeriodical()
    {
        return periodical;
    }

    //returns the month the journal was published in
    public String getMonth()
    {
        return month;
    }
    //end of getter methods

    //sets the title of the journal
    public void setTitle(String title)
    {
        this.title = title;
    }

    //sets the reference ID for the citation
    public void setRefID(String refID)
    {
        this.refID = refID;
    }

    //sets the reference type of the citation
    public void setRefType(String refType)
    {
        this.refType = refType;
    }

    //sets the authors of the journal paper
    public void setAuthors(List<String> authors)
    {
        this.authors = authors;
    }

    //sets the year the journal was published in
    public void setYear(int year)
    {
        this.year = year;
    }

    //sets the page numbers of the journal
    public void setPageNums(String pageNums)
    {
        this.pageNums = pageNums;
    }

    //sets the volume of the journal
    public void setVolume(int volume)
    {
        this.volume = volume;
    }

    //sets the periodical of the journal
    public void setPeriodical(String periodical)
    {
        this.periodical = periodical;
    }

    //sets the month the journal was published in
    public void setMonth(String month)
    {
        this.month = month;
    }

    //compares the current citation to another citation passed in as a parameter
   public int compareTo(Citation other)
    {
        
        int comparedAuthors = CitationHelper.authorsToString(authors).compareTo(CitationHelper.authorsToString(other.getAuthors()));
        if(comparedAuthors != 0)
        {
            return comparedAuthors;
        }
        else{
            return year - other.getYear();
        }
        
    }

    //creates and returns the formatted citation as a string
    public String getCitation()
    {
        
        List<String> formattedAuthors = new LinkedList<String>();

        for(int i = 0; i < authors.size(); i++)
        {
           String formatAuthor = CitationHelper.formatAuthor(authors.get(i));
           formattedAuthors.add(formatAuthor);
        }

        String citation = (CitationHelper.authorsToString(formattedAuthors) + ", " + getTitle() + ", " + getPeriodical() + ", vol." 
        + getVolume() + ", " + getPageNums() + ", " + CitationHelper.abbreviateMonth(month) + ". " + getYear());
        return citation;
    }

    //an overriden toString method
    public String toString()
    {
        String citeToString = getCitation();
        return citeToString;
    }


    //main method used to test the Journal class
    public static void main(String[] args) {

        //creates 2 array lists containing the names of authors
        List<String> journalAuthors = new ArrayList<>();
        journalAuthors.add("John Green");
        journalAuthors.add("Jill White");
        journalAuthors.add("Steve Brown");

        List<String> journalAuthors2 = List.of("James Smith", "Alice Skie");

        //manual creation of two journal citations
        Journal c1 = new Journal("Paper Name", "1", "301-211", "Journal", journalAuthors, 2011, 3, "Periodical Name", "March");
        Journal c2 = new Journal("Paper Name 2", "2", "232-301", "Journal", journalAuthors2, 1971, 4, "Periodical Name 2", "September");

        //creation of a journal using the clone() method
        Citation copiedJournal = c1.clone();

        //printing out the first and copied journals
        System.out.println("Original Journal 1: ");
        System.out.println(c1.getCitation());
        System.out.println("\nCloned Journal 1: ");
        System.out.println(copiedJournal);

        //calling the compareTo function to show that c1 and the copied journal are the same
        System.out.println("\nAre they equal? " + (c1.compareTo(copiedJournal)==0));

        //prints out the second original journal
        System.out.println("\n Original Journal 2: ");
        System.out.println(c2.getCitation());

        //compares c1 to c2 to show that they aren't the same
        System.out.println("\nComparison Result with Journal 1 and Journal 2 citations: " + c1.compareTo(c2));
        System.out.println("\nComparison Result with Journal 1 and Copied journal citations: " + c1.compareTo(copiedJournal));
    }
}