# Owner Details

<!-- DRAFT from discovery (spike #859). Sign-off: resolve every marker, then merge. -->

> [seen only] The owner's and the pet's “Name” fields share a label, so neither can be found by it alone.

## The owner's page shows the owner and their pets {#owner.details}
Actor: anonymous · Opens: /owners/1

- see text field “Address” with value “110 W. Liberty St.”   [observed: confirm]
- see text field “City” with value “Madison”   [observed: confirm]
- see text field “Type” with value “cat”   [observed: confirm]

## Editing an owner's city shows the new city on their page {#owner.edit-city}
Actor: anonymous · Opens: /owners/1

- click button “Edit Owner”
  <!-- ~ path “/owners/1” → “/owners/1/edit” (13 components) -->
- see path “owners/1/edit”   [observed: confirm]
- fill text field “City” with “Middleton”
- click button “Update Owner”
  <!-- ~ path “/owners/1/edit” → “/owners/1” (19 components) -->
- see path “owners/1”   [observed: confirm]
- see text field “City” with value “Middleton”   [observed: confirm]

## Adding a pet shows it on the owner's page {#pet.add}
Actor: anonymous · Opens: /owners/1/pets/new

- fill text field “Name” with “Rex”
- choose “dog” in combo box “Type”
- fill date picker “Birth Date” with “2024-05-01”
- click button “Add Pet”
  <!-- ~ path “/owners/1/pets/new” → “/owners/1” (25 components) -->
- see path “owners/1”   [observed: confirm]
- see 2 text fields “Type”   [observed: confirm]

## Adding a visit lists it under the pet's previous visits {#visit.add}
Actor: anonymous · Opens: /owners/1/pets/1/visits/new

- fill text field “Description” with “Annual check-up”
- fill date picker “Date” with “2026-12-01”
- click button “Add Visit”
  <!-- ~ path “/owners/1/pets/1/visits/new” → “/owners/1” (19 components) -->
- see path “owners/1”   [observed: confirm]
- see row where Description is “Annual check-up” in grid   [observed: confirm]
