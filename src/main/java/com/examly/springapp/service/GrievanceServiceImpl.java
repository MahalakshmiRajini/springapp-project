package com.examly.springapp.service;

import com.examly.springapp.model.Grievance;
import com.examly.springapp.repository.GrievanceRepository;
import org.springframework.stereotype.Service;

import java.util.List;

@Service
public class GrievanceServiceImpl implements GrievanceService {

    private final GrievanceRepository repository;

    public GrievanceServiceImpl(GrievanceRepository repository) {
        this.repository = repository;
    }

    @Override
    public Grievance create(Grievance g) {
        return repository.save(g);
    }

    @Override
    public List<Grievance> all() {
        return repository.findAll();
    }

    @Override
    public Grievance get(Long id) {
        return repository.findById(id).orElse(null);
    }

    @Override
    public Grievance update(Long id, Grievance g) {
        return repository.findById(id).map(existing -> {
            existing.setTitle(g.getTitle());
            existing.setDescription(g.getDescription());
            existing.setPriority(g.getPriority());
            if (g.getComplainant() != null) existing.setComplainant(g.getComplainant());
            if (g.getGrievanceCategory() != null) existing.setGrievanceCategory(g.getGrievanceCategory());
            return repository.save(existing);
        }).orElse(null);
    }

    @Override
    public void delete(Long id) {
        repository.deleteById(id);
    }
}
