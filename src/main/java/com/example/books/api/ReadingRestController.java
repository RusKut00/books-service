package com.example.books.api;

import com.example.books.api.dto.ReadingView;
import com.example.books.model.Reading;
import com.example.books.repo.ReadingRepository;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.RestController;
import java.util.List;
import java.util.stream.Collectors;

@RestController
public class ReadingRestController {
    private final ReadingRepository readingRepository;
    public ReadingRestController(ReadingRepository readingRepository) {
        this.readingRepository = readingRepository;
    }

    @GetMapping("/api/readings")
    public List<ReadingView> getReadings() {
        return readingRepository.findAll().stream()
                .map(r -> new ReadingView(
                        r.getClient().getFullName(),
                        r.getClient().getBirthDate(),
                        r.getBook().getName(),
                        r.getBook().getAuthor(),
                        r.getBook().getIsbn(),
                        r.getStartDate()))
                .collect(Collectors.toList());
    }
}
