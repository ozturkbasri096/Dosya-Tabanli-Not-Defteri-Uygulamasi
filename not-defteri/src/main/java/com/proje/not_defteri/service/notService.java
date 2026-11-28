package com.proje.not_defteri.service;

import com.proje.not_defteri.model.not;
import com.proje.not_defteri.repository.notRepository;
import org.springframework.stereotype.Service;

import java.io.IOException;
import java.util.List;

@Service
public class notService {
    private final notRepository repository;

    public notService(notRepository repository) {
        this.repository = repository;
    }

    public void notEkle(not yeniNot) throws IOException {
        if (yeniNot.getBaslik() != null && !yeniNot.getBaslik().isBlank()) {
            repository.kaydet(yeniNot);
        }
    }

    public List<not> notlariListele() throws IOException {
        return repository.tumunuGetir();
    }
}
