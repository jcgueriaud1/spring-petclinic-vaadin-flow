# Owner Details

> Finding: The owner's and the pet's “Name” fields share a label, so neither can be found by it alone.

## The owner's page shows the owner and their pets {#owner.details}
Actor: anonymous · Opens: /owners/1

- see text field “Address” with value “110 W. Liberty St.”
- see text field “City” with value “Madison”
- see text field “Type” with value “cat”

## Editing an owner's city shows the new city on their page {#owner.edit-city}
Actor: anonymous · Opens: /owners/1

- click button “Edit Owner”
- see path “owners/1/edit”
- fill text field “City” with “Middleton”
- click button “Update Owner”
- see path “owners/1”
- see text field “City” with value “Middleton”

## Adding a pet shows it on the owner's page {#pet.add}
Actor: anonymous · Opens: /owners/1/pets/new

- fill text field “Name” with “Rex”
- choose “dog” in combo box “Type”
- fill date picker “Birth Date” with “2024-05-01”
- click button “Add Pet”
- see path “owners/1”
- see 2 text fields “Type”

## Adding a visit lists it under the pet's previous visits {#visit.add}
Actor: anonymous · Opens: /owners/1/pets/1/visits/new

- fill text field “Description” with “Annual check-up”
- fill date picker “Date” with “2026-12-01”
- click button “Add Visit”
- see path “owners/1”
- see row where Description is “Annual check-up” in grid
