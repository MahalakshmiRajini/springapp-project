package com.examly.springapp.service;

import com.examly.springapp.model.Grievance;
import java.util.List;

public interface GrievanceService {
    Grievance create(Grievance g);
    List<Grievance> all();
    Grievance get(Long id);
    Grievance update(Long id, Grievance g);
    void delete(Long id);
}
