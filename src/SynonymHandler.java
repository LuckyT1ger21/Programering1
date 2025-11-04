// SynonymHandler
/****************************************************************
 SynonymHandler handles information about synonyms for various
 words.
 The synonym data can be read from a file and handled in various
 ways. These data consists of several lines, where each line begins
 with a word, and this word is followed with a number of synonyms.
 The synonym line for a given word can be obtained. It is possible
 to add a synonym line, and to remove the synonym line for a given
 word. Also a synonym for a particular word can be added, or
 removed. The synonym data can be sorted. Lastly, the data can be
 written to a given file.
 Author: Fadil Galjic
 ****************************************************************/
import java.io.*; // FileReader, BufferedReader, PrintWriter,

import static java.lang.System.out;

// IOException
class SynonymHandler
{
    // readSynonymData reads the synonym data from a given file
// and returns the data as an array
    public static String[] readSynonymData (String synonymFile)
            throws IOException
    {
        BufferedReader reader = new BufferedReader(
                new FileReader(synonymFile));
        int numberOfLines = 0;
        String synonymLine = reader.readLine();
        while (synonymLine != null)
        {
            numberOfLines++;
            synonymLine = reader.readLine();
        }
        reader.close();
        String[] synonymData = new String[numberOfLines];
        reader = new BufferedReader(new FileReader(synonymFile));
        for (int i = 0; i < numberOfLines; i++)
            synonymData[i] = reader.readLine();
        reader.close();
        return synonymData;
    }
    // writeSynonymData writes a given synonym data to a given
// file
    public static void writeSynonymData (String[] synonymData,
                                         String synonymFile) throws IOException
    {
        PrintWriter writer = new PrintWriter(synonymFile);
        for (String synonymLine : synonymData)
            writer.println(synonymLine);
        writer.close();
    }
    // synonymLineIndex accepts synonym data, and returns the
// index of the synonym line corresponding to a given word.
// If the given word is not present, an exception of
// the type IllegalArgumentException is thrown.
    private static int synonymLineIndex (String[] synonymData,
                                         String word) throws IllegalArgumentException
    {
        int delimiterIndex = 0;
        String w = "";
        int i = 0;
        boolean wordFound = false;
        while (!wordFound && i < synonymData.length)
        {
            delimiterIndex = synonymData[i].indexOf('|');
            w = synonymData[i].substring(0, delimiterIndex).trim();
            if (w.equalsIgnoreCase(word))
                wordFound = true;
            else
                i++;
        }
        if (!wordFound)
            throw new IllegalArgumentException(
                    word + " not present");
        return i;
    }
    // getSynonymLine accepts synonym data, and returns
    // the synonym line corresponding to a given word.
    // If the given word is not present, an exception of
    // the type IllegalArgumentException is thrown.
    public static String getSynonymLine (String[] synonymData,
                                         String word) throws IllegalArgumentException
    {
        int index = synonymLineIndex(synonymData, word);
        return synonymData[index];
    }
    // addSynonymLine accepts synonym data, and adds a given
    // synonym line to the data.
    public static String[] addSynonymLine (String[] synonymData,
                                           String synonymLine)
    {
        String[] synData = new String[synonymData.length + 1];
        for (int i = 0; i < synonymData.length; i++)
            synData[i] = synonymData[i];
        synData[synData.length - 1] = synonymLine;
        return synData;
    }
    // removeSynonymLine accepts synonym data, and removes
    // the synonym line corresponding to a given word.
    // If the given word is not present, an exception of
    // the type IllegalArgumentException is thrown.
    public static String[] removeSynonymLine (String[] synonymData,
                                              String word) throws IllegalArgumentException
    {
        // add code here
        int j=0;
        int g=0;
        for  (int i = 0; i < synonymData.length; i++)
        {
            j++;
            if (synonymData[i].split("\\|")[0].trim().equals(word))
            {
                j--;
            }
        }
        String[] synData = new String[j];
        for (int i = 0; i < synonymData.length; i++)
        {
            if (!synonymData[i].split("\\|")[0].trim().equals(word))
            {
                synData[i-g] = synonymData[i];
            }
            else
            {
                g++;
            }
        }
        return synData;
    }
    // getSynonyms returns synonyms in a given synonym line.
    private static String[] getSynonyms (String synonymLine)
    {
        // add code here
        String[] synData =  synonymLine.split("\\|")[1].split(", ");
        synData[0]=synData[0].trim();
        return synData;
    }
    // addSynonym accepts synonym data, and adds a given
    // synonym for a given word.
    // If the given word is not present, an exception of
    // the type IllegalArgumentException is thrown.
    public static void addSynonym (String[] synonymData,
                                   String word, String synonym) throws IllegalArgumentException
    {
        // add code here
        for  (int i = 0; i < synonymData.length; i++)
        {
            if  (synonymData[i].split("\\|")[0].trim().equals(word))
            {
                synonymData[i] = synonymData[i] +", "+ synonym;
                return;
            }
        }
        throw new IllegalArgumentException(word + " not present");
    }
    // removeSynonym accepts synonym data, and removes a given
    // synonym for a given word.
    // If the given word or the given synonym is not present, an
    // exception of the type IllegalArgumentException is thrown.
    // If there is only one synonym for the given word, an
    // exception of the type IllegalStateException is thrown.
    public static void removeSynonym (String[] synonymData, //FIXME something is wrong here
                                      String word, String synonym)
            throws IllegalArgumentException, IllegalStateException
    {
        // add code here
        int startNumber=0;
        String[] synonymSelectData;
        for (int k=0 ;k < synonymData.length;k++) {
            if (synonymData[k].split("\\|")[0].trim().equals(word)) {
                synonymSelectData = getSynonyms(synonymData[k]);
                if (synonymSelectData.length == 1) {
                    throw new IllegalStateException(word + " not present");
                }
                for (int i1 = 0; synonymSelectData.length > i1; i1++) {
                    if (synonymSelectData[i1].equals(synonym)) {
                        synonymSelectData[i1] = "";
                    }
                }
                String tempString = word + " | ";
                for (int j = 0; j < synonymSelectData.length; j++)
                {
                    if (synonymSelectData[j]!="")
                    {
                        tempString = tempString + synonymSelectData[j];
                        startNumber=j+1;
                        break;
                    }
                }
                for (int i1 = startNumber; synonymSelectData.length > i1; i1++) {
                    if (synonymSelectData[i1]!="")
                    {
                    tempString = tempString + ", " + synonymSelectData[i1];
                    }
                }
                synonymData[k] = tempString;
                return;
            }
        }
        throw new IllegalArgumentException(word + " not present");
    }
    // sortIgnoreCase sorts an array of strings, using
    // the selection sort algorithm
    private static void sortIgnoreCase (String[] strings)
    {
        // add code here
        char[][] sortingKeys= new char[strings.length][];
        char[] tempChars;
        String tempString;
        boolean needsLengthCheck=false;
        for(int i = 0; i <strings.length; i++) {
            sortingKeys[i] = new char[strings[i].length()];
            for (int j = 0; j < strings[i].length(); j++) {
                sortingKeys[i][j] = strings[i].toLowerCase().charAt(j);
            }
        }
        for (int i = 0; i <sortingKeys.length; i++)
        {
            for (int j = i+1; j <sortingKeys.length; j++)
            {
                int minLength = sortingKeys[i].length < sortingKeys[j].length ? sortingKeys[i].length : sortingKeys[j].length;
                needsLengthCheck = true;
                for (int k=0; k < minLength; k++){
                    if (sortingKeys[j][k] == sortingKeys[i][k])
                    {
                        continue;
                    }
                    if (sortingKeys[j][k] < sortingKeys[i][k]) {
                        tempChars = sortingKeys[i];
                        tempString = strings[i];
                        sortingKeys[i] = sortingKeys[j];
                        strings[i] = strings[j];
                        sortingKeys[j] = tempChars;
                        strings[j] = tempString;
                    }
                    needsLengthCheck = false;
                    break;
                }
                if (sortingKeys[j].length < sortingKeys[i].length && needsLengthCheck) {
                    char[] tempKey = sortingKeys[i];
                    tempString = strings[i];
                    sortingKeys[i] = sortingKeys[j];
                    strings[i] = strings[j];
                    sortingKeys[j] = tempKey;
                    strings[j] = tempString;
                }
            }
        }
    }
    // sortSynonymLine accepts a synonym line, and sorts
    // the synonyms in this line
    private static String sortSynonymLine (String synonymLine)
    {
        // add code here
        String baseWord = synonymLine.split("\\|")[0];
        String[] words = synonymLine.split("\\|")[1].split(", ");
        words[0]=words[0].trim();
        char[][] sortingKeys= new char[words.length][];
        char[] tempChars;
        String tempString;
        boolean needsLengthCheck=false;
        for(int i = 0; i <words.length; i++) {
            sortingKeys[i] = new char[words[i].length()];
            for (int j = 0; j < words[i].length(); j++) {
                sortingKeys[i][j] = words[i].toLowerCase().charAt(j);
            }
        }
        for (int i = 0; i <sortingKeys.length; i++)
        {
            for (int j = i+1; j <sortingKeys.length; j++)
            {
                int minLength = sortingKeys[i].length < sortingKeys[j].length ? sortingKeys[i].length : sortingKeys[j].length;
                needsLengthCheck = true;
                for (int k=0; k < minLength; k++){
                    if (sortingKeys[j][k] == sortingKeys[i][k])
                    {
                        continue;
                    }
                    if (sortingKeys[j][k] < sortingKeys[i][k]) {
                        tempChars = sortingKeys[i];
                        tempString = words[i];
                        sortingKeys[i] = sortingKeys[j];
                        words[i] = words[j];
                        sortingKeys[j] = tempChars;
                        words[j] = tempString;
                    }
                    needsLengthCheck = false;
                    break;
                }
                if (sortingKeys[j].length < sortingKeys[i].length && needsLengthCheck) {
                    char[] tempKey = sortingKeys[i];
                    tempString = words[i];
                    sortingKeys[i] = sortingKeys[j];
                    words[i] = words[j];
                    sortingKeys[j] = tempKey;
                    words[j] = tempString;
                }
            }
        }
        synonymLine=baseWord+"| "+words[0];
        for (int i = 1 ; i < words.length; i++)
        {
            synonymLine=synonymLine+", "+words[i];
        }
        return synonymLine;
    }
    // sortSynonymData accepts synonym data, and sorts its
    // synonym lines and the synonyms in these lines
    public static void sortSynonymData (String[] synonymData)
    {
    // add code here
        for (int i = 0; i <synonymData.length; i++)
        {
            synonymData[i]=sortSynonymLine(synonymData[i]);
        }
        sortIgnoreCase(synonymData);
    }
}