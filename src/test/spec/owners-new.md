# Owners New

<!-- DRAFT from discovery (spike #859). Sign-off: resolve every marker, then merge. -->

## Adding an owner opens the new owner's page {#owners.add}
Actor: anonymous · Opens: /owners/new

- fill text field “First Name” with “Jean”
- fill text field “Last Name” with “Dupont”
- fill text field “Address” with “1 Rue de la Paix”
- fill text field “City” with “Paris”
- fill text field “Telephone” with “0612345678”
- click button “Add Owner”
  <!-- ~ path “/owners/new” → “/owners/11” (13 components) -->
- see path matching “owners/\d+”   [observed: confirm]
- see text field “City” with value “Paris”   [observed: confirm]

## Adding an owner without filling the form marks the required fields {#owners.add-required}
Actor: anonymous · Opens: /owners/new

- click button “Add Owner”
  <!-- ⚠ Partly asserted (2/5) -->
  <!-- ~ text field “First Name”: valid → invalid -->
  <!-- ~ text field “Last Name”: valid → invalid   No assertion -->
  <!-- ~ text field “Address”: valid → invalid   No assertion -->
  <!-- ~ text field “City”: valid → invalid   No assertion -->
  <!-- ~ text field “Telephone”: valid → invalid -->
- see path “owners/new”   [observed: confirm]
- see text field “First Name” invalid   [observed: confirm]
- see text field “Telephone” invalid   [observed: confirm]
- see text field “Last Name” invalid   [source only] Binder: required
- see text field “Address” invalid   [source only] Binder: required
- see text field “City” invalid   [source only] Binder: required

## A telephone with letters is refused with a message {#owners.telephone-rule}
Actor: anonymous · Opens: /owners/new

- fill text field “Telephone” with “call me”
  <!-- ✔ 1/1 -->
  <!-- ~ text field “Telephone”: valid → invalid (“Telephone must have 1 to 10 digits”) -->
- see text field “Telephone” invalid   [observed: confirm]
- see text field “Telephone” with error message “Telephone must have 1 to 10 digits”   [observed: confirm]
