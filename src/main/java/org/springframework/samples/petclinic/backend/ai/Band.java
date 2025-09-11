package org.springframework.samples.petclinic.backend.ai;

import java.time.LocalDate;
import java.util.List;

public record Band(String name, LocalDate creationDate, List<String> members) {
}
