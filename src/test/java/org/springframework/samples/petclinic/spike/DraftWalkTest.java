package org.springframework.samples.petclinic.spike;

import static com.vaadin.testing.unified.assertion.UnifiedAssertions.assertThat;

import com.vaadin.testing.unified.UnifiedPage;
import com.vaadin.testing.unified.component.UnifiedButton;
import com.vaadin.testing.unified.component.UnifiedComboBox;
import com.vaadin.testing.unified.component.UnifiedDatePicker;
import com.vaadin.testing.unified.component.UnifiedGrid;
import com.vaadin.testing.unified.component.UnifiedTextField;
import com.vaadin.testing.unified.spring.UnifiedSpringBootTest;
import java.time.LocalDate;
import org.junit.jupiter.api.DisplayName;
import org.junit.jupiter.api.Test;
import org.springframework.test.annotation.DirtiesContext;

/**
 * Spike (parttio/unified-testing-tool#859): candidate flows, walked once so that the draft Behaviour Spec starts from
 * the User Steps the Unified API prints. The checks record what the application did; whether it is right is for the
 * reviewer ([observed: confirm] in the draft). Not the generated tests: those come from the signed-off spec.
 */
@UnifiedSpringBootTest
@DirtiesContext(classMode = DirtiesContext.ClassMode.AFTER_EACH_TEST_METHOD)
class DraftWalkTest {

    @Test
    @DisplayName("Searching by last name lists the matching owners")
    void findByLastName(UnifiedPage page) {
        page.navigate("owners/find");
        page.find(UnifiedTextField.class).withLabel("Last Name").setValue("Davis");
        page.find(UnifiedButton.class).withText("Find Owner").click();
        UnifiedGrid owners = page.find(UnifiedGrid.class);
        assertThat(owners).hasRowCount(2);
        assertThat(owners.row().withCellText("Address", "638 Cardinal Ave.")).exists();
        assertThat(owners.row().withCellText("Address", "563 Friendly St.")).exists();
    }

    @Test
    @DisplayName("Searching for a last name nobody has shows no owners")
    void findNobody(UnifiedPage page) {
        page.navigate("owners/find");
        page.find(UnifiedTextField.class).withLabel("Last Name").setValue("Nobody");
        page.find(UnifiedButton.class).withText("Find Owner").click();
        assertThat(page.find(UnifiedGrid.class)).isEmpty();
    }

    @Test
    @DisplayName("Add Owner on the search page opens the new owner form")
    void addOwnerButton(UnifiedPage page) {
        page.navigate("owners/find");
        page.find(UnifiedButton.class).withText("Add Owner").click();
        assertThat(page).hasPath("owners/new");
    }

    @Test
    @DisplayName("Adding an owner opens the new owner's page")
    void addOwner(UnifiedPage page) {
        page.navigate("owners/new");
        page.find(UnifiedTextField.class).withLabel("First Name").setValue("Jean");
        page.find(UnifiedTextField.class).withLabel("Last Name").setValue("Dupont");
        page.find(UnifiedTextField.class).withLabel("Address").setValue("1 Rue de la Paix");
        page.find(UnifiedTextField.class).withLabel("City").setValue("Paris");
        page.find(UnifiedTextField.class).withLabel("Telephone").setValue("0612345678");
        page.find(UnifiedButton.class).withText("Add Owner").click();
        assertThat(page).hasPathMatching("owners/\\d+");
        assertThat(page.find(UnifiedTextField.class).withLabel("City")).hasValue("Paris");
    }

    @Test
    @DisplayName("Adding an owner without filling the form marks the required fields")
    void addOwnerRequired(UnifiedPage page) {
        page.navigate("owners/new");
        page.find(UnifiedButton.class).withText("Add Owner").click();
        assertThat(page).hasPath("owners/new");
        assertThat(page.find(UnifiedTextField.class).withLabel("First Name")).isInvalid();
        assertThat(page.find(UnifiedTextField.class).withLabel("Telephone")).isInvalid();
    }

    @Test
    @DisplayName("A telephone with letters is refused with a message")
    void telephoneRule(UnifiedPage page) {
        page.navigate("owners/new");
        page.find(UnifiedTextField.class).withLabel("Telephone").setValue("call me");
        assertThat(page.find(UnifiedTextField.class).withLabel("Telephone"))
                .isInvalid()
                .hasErrorMessage("Telephone must have 1 to 10 digits");
    }

    @Test
    @DisplayName("The owner's page shows the owner and their pets")
    void ownerDetails(UnifiedPage page) {
        page.navigate("owners/1");
        assertThat(page.find(UnifiedTextField.class).withLabel("Address")).hasValue("110 W. Liberty St.");
        assertThat(page.find(UnifiedTextField.class).withLabel("City")).hasValue("Madison");
        assertThat(page.find(UnifiedTextField.class).withLabel("Type")).hasValue("cat");
    }

    @Test
    @DisplayName("Editing an owner's city shows the new city on their page")
    void editOwner(UnifiedPage page) {
        page.navigate("owners/1");
        page.find(UnifiedButton.class).withText("Edit Owner").click();
        assertThat(page).hasPath("owners/1/edit");
        page.find(UnifiedTextField.class).withLabel("City").setValue("Middleton");
        page.find(UnifiedButton.class).withText("Update Owner").click();
        assertThat(page).hasPath("owners/1");
        assertThat(page.find(UnifiedTextField.class).withLabel("City")).hasValue("Middleton");
    }

    @Test
    @DisplayName("Adding a pet shows it on the owner's page")
    void addPet(UnifiedPage page) {
        page.navigate("owners/1/pets/new");
        page.find(UnifiedTextField.class).withLabel("Name").setValue("Rex");
        page.find(UnifiedComboBox.class).withLabel("Type").selectItem("dog");
        page.find(UnifiedDatePicker.class).withLabel("Birth Date").setValue(LocalDate.of(2024, 5, 1));
        page.find(UnifiedButton.class).withText("Add Pet").click();
        assertThat(page).hasPath("owners/1");
        assertThat(page.find(UnifiedTextField.class).withLabel("Type")).hasCount(2);
    }

    @Test
    @DisplayName("Adding a visit lists it under the pet's previous visits")
    void addVisit(UnifiedPage page) {
        page.navigate("owners/1/pets/1/visits/new");
        page.find(UnifiedTextField.class).withLabel("Description").setValue("Annual check-up");
        page.find(UnifiedDatePicker.class).withLabel("Date").setValue(LocalDate.of(2026, 12, 1));
        page.find(UnifiedButton.class).withText("Add Visit").click();
        assertThat(page).hasPath("owners/1");
        assertThat(page.find(UnifiedGrid.class).row().withCellText("Description", "Annual check-up")).exists();
    }

    @Test
    @DisplayName("The Veterinarians page lists the vets and their specialties")
    void vets(UnifiedPage page) {
        page.navigate("vets");
        UnifiedGrid vets = page.find(UnifiedGrid.class);
        assertThat(vets).hasRowCount(6);
        assertThat(vets.row().withCellText("Name", "Linda Douglas")).exists();
    }
}
