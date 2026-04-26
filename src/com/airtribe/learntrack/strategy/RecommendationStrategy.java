package com.airtribe.learntrack.strategy;
import java.util.*;

import com.airtribe.learntrack.entity.Book;
import com.airtribe.learntrack.entity.Patron;
public interface RecommendationStrategy {

    List<Book> recommend(Patron patron);

}
