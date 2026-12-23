package mpt.it.app.service;

import java.util.List;
import mpt.it.app.model.Grade;
import mpt.it.app.repository.GradeRepository;
import org.springframework.data.domain.Sort;
import org.springframework.http.HttpStatus;
import org.springframework.stereotype.Service;
import org.springframework.transaction.annotation.Transactional;
import org.springframework.web.server.ResponseStatusException;

@Service
public class GradeService {
    private final GradeRepository repository;

    public GradeService(GradeRepository repository) {
        this.repository = repository;
    }

    public List<Grade> findAll() {
        return repository.findAll(Sort.by("id"));
    }

    public Grade findById(Long id) {
        return repository.findById(id)
                .orElseThrow(() -> new ResponseStatusException(HttpStatus.NOT_FOUND));
    }

    @Transactional
    public void save(Long id, String studentName, String subject, Integer grade) {
        if (id == null) {
            repository.save(new Grade(studentName, subject, grade));
        } else {
            findById(id).update(studentName, subject, grade);
        }
    }

    public void deleteById(Long id) {
        repository.deleteById(id);
    }
}
