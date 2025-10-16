import java.util.List;
import java.util.ArrayList;
import java.util.LinkedList;
public class Conference implements Citation {

    //Class variables for the Conference class
    String title ="";
    String confName = "";
    String refID = "";
    String refType = "";
    List<String> authors;
    String days = "";
    int year = 0;
    String city = "";
    String state = "";
    String country = "";
    String paperNum = "";
    String month = "";

    //Conference constructors
    public Conference(String title, String confName, String refID, String refType, List<String> authors, String days, int year, String city, String state, String country, String paperNum, String month)
    {
        this.title = title;
        this.confName = confName;
        this.refID = refID; 
        this.refType = refType;
        this.authors = authors;
        this.days = days;
        this.year = year;
        this.city = city;
        this.state = state;
        this.country = country;
        this.paperNum = paperNum;
        this.month = month;
    }


    public Conference(String title, String confName, String refID, String refType, List<String> authors, String days, int year, String city, String country, String paperNum, String month)
    {
        this.title = title;
        this.confName = confName;
        this.refID = refID; 
        this.refType = refType;
        this.authors = authors;
        this.days = days;
        this.year = year;
        this.city = city;
        this.country = country;
        this.paperNum = paperNum;
        this.month = month;
    }

    public Citation clone()
    {
        Conference citationDeepCopy = new Conference(title, confName, refID, refType, authors, days, year, city, state, country, paperNum, month);
        citationDeepCopy.setTitle(title);
        citationDeepCopy.setConfName(confName);
        citationDeepCopy.setRefID(refID);
        citationDeepCopy.setRefType(refType);
        citationDeepCopy.setAuthors(List.copyOf(authors));
        citationDeepCopy.setDays(days);
        citationDeepCopy.setYear(year);
        citationDeepCopy.setCity(city);
        citationDeepCopy.setState(state);
        citationDeepCopy.setCountry(country);
        citationDeepCopy.setPaperNum(paperNum);
        citationDeepCopy.setMonth(month);
        return citationDeepCopy;
    }
    //Getters for the Conference class

    //returns the title of the paper
    public String getTitle()
    {
        return title;
    }

    //returns the name of the conference
    public String getConfName()
    {
        return confName;
    }


    //returns the reference ID
    public String getRefId()
    {
        return refID;
    }

    //returns the reference type
    public String getRefType()
    {
        return refType;
    }

    //returns a list containing the names of the authors of the paper
    public List<String> getAuthors()
    {
        return authors;
    }

    //returns the days a string containing the dates of when the conference took place
    public String getDays()
    {
        return days;
    }

    //returns the year the conference took place
    public int getYear()
    {
        return year;
    }

    //returns the city the conference took place in
    public String getCity()
    {
        return city;
    }

    //returns the state that the conference took place in. It can be empty if the country the conference took place in doesn't have states
    public String getState()
    {
        return state;
    }

    //returns the country the conference took place in
    public String getCountry()
    {
        return country;
    }

    //returns the paper number. It can be empty
    public String getPaperNum()
    {
        return paperNum;
    }

    //returns the month the conference took place in
    public String getMonth()
    {
        return month;
    }
    //end of getter methods
    
    //setter methods for the conference class

    //sets the title of the paper
    public void setTitle(String title)
    {
        this.title = title;
    }

    //sets the name of the conference
    public void setConfName(String confName)
    {
        this.confName = confName;
    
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

    //sets the names of the author(s) of the paper to an array list
    public void setAuthors(List<String> authors)
    {
        this.authors = authors;
    }

    //sets the dates that the conference took place
    public void setDays(String days)
    {
        this.days = days;
    }

    //sets the year the conference took place
    public void setYear(int year)
    {
        this.year = year;
    }

    //sets the city the conference took place in
    public void setCity(String city)
    {
        this.city = city;
    }

    //sets the state the conference took place in
    public void setState(String state)
    {
        this.state = state;
    }

    //sets the country the conference took place in
    public void setCountry(String country)
    {
        this.country = country;
    }

    //sets the paper number
    public void setPaperNum(String paperNum)
    {
        this.paperNum = paperNum;
    }

    //sets the month the conference took place in
    public void setMonth(String month)
    {
        this.month = month;
    }

    //compares the current citation to the citation passed in as a parameter
    public int compareTo(Citation other)
    {
        int comparedCitations = getCitation().compareTo(other.getCitation());
        return comparedCitations;
    }

    //creates and returns a string with the actual formatted citation
    public String getCitation()
    {
        List<String> formattedAuthors = new LinkedList<String>();

        for(int i = 0; i < authors.size(); i++)
        {
            String formatedAuthor = CitationHelper.formatAuthor(authors.get(i));
            formattedAuthors.add(formatedAuthor);
        }

        if(state.equals(""))
        {
            String citation = (CitationHelper.authorsToString(formattedAuthors) + ", " + getTitle() + ", presented at " + getConfName() + ", " + getCity() + ", " +
             getCountry() + ", " + CitationHelper.abbreviateMonth(month) + ". " + getDays() + ", " + getYear() + ", Paper " + getPaperNum());
             return citation;
        }
        else if(state.equals("") && paperNum.equalsIgnoreCase("N/A"))
        {
            String citation = (CitationHelper.authorsToString(formattedAuthors) + ", " + getTitle() + ", presented at " + getConfName() + ", " + getCity() + ", " +
             getCountry() + ", " + CitationHelper.abbreviateMonth(month) + ". " + getDays() + ", " + getYear());
             return citation;
        }
        else
        {
            String citation = (CitationHelper.authorsToString(formattedAuthors) + ", " + getTitle() + ", presented at " + getConfName() + ", " + getCity() + ", " +
             ", " + getState() + ", " + getCountry() + ", " + CitationHelper.abbreviateMonth(month) + ". " + getDays() + ", " + getYear() + ", Paper " + getPaperNum());
             return citation;
        }

        
    }

    //an overidden toString method that calls the getCitation method
    public String toString()
    {
        String citeToString = getCitation();
        return citeToString;
    }


    //a main function used for testing the Conference class
    public static void main(String[] args) {
        //creates 2 array lists of authors
        List<String> confAuthors = new ArrayList<>();
        List<String> confAuthors2 = List.of("Mike Abel", "Stella Mills", "Abigail Heed");
        confAuthors.add("John Green");
        confAuthors.add("Jill White");
        confAuthors.add("Steve Brown");

        //manual creation of two conference citations
        Citation c1 = new Conference("Conference Paper Title 1", "Conference Name", "1", "Conference", confAuthors, "3-5", 2013, "Albany", "New York", "Paper 21 SM 690-0", "November");
        Citation c2 = new Conference("Conference Paper Title 2", "Conference Name but Different", "2", "Conference", confAuthors2, "9-12", 2001, "Atlanta", "Georgia", "Paper 30 SM 123-4", "April");
        
        //using the clone function to create a clone of the c1 citation
        Citation clonedConf = c1.clone();

        //printing of c1 and the cloned citation
        System.out.println("Original Conference 1: ");
        System.out.println(c1.getCitation());
        System.out.println("\nCloned Citation 1: ");
        System.out.println(clonedConf);

        //comparing c1 and the clone showing that they are equal
        System.out.println("\nAre they equal? " + (c1.compareTo(clonedConf)==0));

        //printing the second conference citation
        System.out.println("\nOriginal Conference 2: ");
        System.out.println(c2.getCitation());

        //comparing c1 to c2
        System.out.println("Comparison results with conference 1 and conference 2: " + c1.compareTo(c2));

        //another comparison of c1 and the cloned citation
        System.out.println("Comparison results with conference 1 and conference 2: " + c1.compareTo(clonedConf));
    }

    
}
