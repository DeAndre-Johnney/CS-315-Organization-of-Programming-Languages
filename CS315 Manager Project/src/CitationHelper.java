import java.util.List;

public class CitationHelper {
    
    public static String formatAuthor(String authorName) {
        String[] nameParts = authorName.split(" ");
        if (nameParts.length < 2) {
            return authorName; // Return as is if there's no space
        }
        else {
            String author = "";
            for (int i = 0; i < nameParts.length - 1; i++) {
                if (!nameParts[i].isEmpty()) {
                    author += nameParts[i].charAt(0) + ". ";
                 }  
            }
             author +=  nameParts[nameParts.length - 1].trim();
             return author.trim();
        }   

    }

    //a method that takes a String of a month of a year as a parameter and turns it into a 3 letter abbreviation
    public static String abbreviateMonth(String month)
    {
        char[] monthParts = new char[9]; //creates a char array with a set size of 9 because the month with the longest name has 9 characters

        //this loop adds each letter of the string to their own index in an array
        for (int i = 0; i < month.length(); i++)
        {
            monthParts[i] = month.charAt(i);
        }

        //creates a new string and abbreviates the month parameter to three letters
        String abbMonth = "";
        for(int j = 0; j < 3; j++)
        {
            abbMonth += monthParts[j];
        }
        return abbMonth;
    }


    public static String authorsToString(List<String> authors) {
        StringBuilder authorsString = new StringBuilder();

        for (int i = 0; i < authors.size(); i++) {
            if (i > 0 && i == authors.size() - 1 && authors.size() > 1) {
                if (authors.size() > 2)
                    authorsString.append(", & ");
                else
                    authorsString.append(" & ");
            } else if (i > 0) {
                authorsString.append(", ");
            }

            authorsString.append(formatAuthor(authors.get(i)));
        }

        return authorsString.toString();
    }

}
