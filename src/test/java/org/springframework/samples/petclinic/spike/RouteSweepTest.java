package org.springframework.samples.petclinic.spike;

import com.vaadin.testing.unified.UnifiedPage;
import com.vaadin.testing.unified.spring.UnifiedSpringBootTest;
import java.io.IOException;
import java.nio.file.Files;
import java.nio.file.Path;
import org.junit.jupiter.params.ParameterizedTest;
import org.junit.jupiter.params.provider.ValueSource;

/**
 * Spike (parttio/unified-testing-tool#859): the route sweep of discovery. Opens every route on Browserless, as the
 * anonymous user (the application has no roles), and writes what a Unified UI Test can find there: the Findable View.
 * Routes with parameters use the sample data: owner 1 is George Franklin, his pet 1 is Leo.
 */
@UnifiedSpringBootTest
class RouteSweepTest {

    static final Path OUT = Path.of("target/spike/sweep");

    @ParameterizedTest(name = "{0}")
    @ValueSource(strings = {"", "owners/find", "owners/new", "owners/1", "owners/1/edit", "owners/1/pets/new",
            "owners/1/pets/1/edit", "owners/1/pets/1/visits/new", "vets", "oups"})
    void sweep(String path, UnifiedPage page) throws IOException {
        page.navigate(path);
        Files.createDirectories(OUT);
        String file = path.isEmpty() ? "root" : path.replace('/', '_');
        Files.writeString(OUT.resolve(file + ".txt"), "/" + path + "\n" + page.describe() + "\n");
    }
}
