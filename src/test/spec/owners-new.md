# Owners New

## Adding an owner opens the new owner's page {#owners.add}
Actor: anonymous · Opens: /owners/new

- fill text field “First Name” with “Jean”
- fill text field “Last Name” with “Dupont”
- fill text field “Address” with “1 Rue de la Paix”
- fill text field “City” with “Paris”
- fill text field “Telephone” with “0612345678”
- click button “Add Owner”
- see path matching “owners/\d+”
- see text field “City” with value “Paris”

## Adding an owner without filling the form marks the required fields {#owners.add-required}
Actor: anonymous · Opens: /owners/new

- click button “Add Owner”
- see path “owners/new”
- see text field “First Name” invalid
- see text field “Telephone” invalid
- see text field “Last Name” invalid
- see text field “Address” invalid
- see text field “City” invalid

## A telephone with letters is refused with a message {#owners.telephone-rule}
Actor: anonymous · Opens: /owners/new

- fill text field “Telephone” with “call me”
- see text field “Telephone” invalid
- see text field “Telephone” with error message “Telephone must have 1 to 10 digits”
