package com.airtribe.learntrack.service;
import java.util.*;

import com.airtribe.learntrack.entity.Patron;

public class PatronService {

	private Map<Integer, Patron> patrons = new HashMap<>();

    public void addPatron(Patron p) {
        patrons.put(p.getId(), p);
    }

    public Patron getPatron(int id) {
        return patrons.get(id);
    }
}
