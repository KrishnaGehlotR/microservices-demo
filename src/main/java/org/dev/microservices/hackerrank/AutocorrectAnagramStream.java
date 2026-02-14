package org.dev.microservices.hackerrank;

import java.util.Arrays;
import java.util.List;
import java.util.stream.Collectors;

public class AutocorrectAnagramStream {

    public static void main(String[] args) {

    }

    public static List<List<String>> getSearchResults(List<String> words, List<String> queries) {
        // Write your code here
        return queries.stream().map(qry -> words.stream().filter(wrd -> isAnagramWord(qry, wrd)).sorted().collect(Collectors.toList())).collect(Collectors.toList());
    }

    public static boolean isAnagramWord(String word1, String word2){
        if(word1.length()!=word2.length())
            return false;
        char arrStr1[] = word1.toCharArray();
        Arrays.sort(arrStr1);
        char arrStr2[] = word2.toCharArray();
        Arrays.sort(arrStr2);
        return Arrays.equals(arrStr1, arrStr2);
    }
}

