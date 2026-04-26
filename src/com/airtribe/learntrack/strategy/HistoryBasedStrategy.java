package com.airtribe.learntrack.strategy;

import java.util.List;

import com.airtribe.learntrack.entity.Book;
import com.airtribe.learntrack.entity.Patron;

public class HistoryBasedStrategy implements RecommendationStrategy {

	@Override
	public List<Book> recommend(Patron patron) {
        return patron.getHistory(); 
	}

}
