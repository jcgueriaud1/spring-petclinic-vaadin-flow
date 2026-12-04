# Owners Find

> Finding: On every page, the tabs show “Home” as selected, whatever the route. Is that intended?
> Finding: Five links have no name (the sweep lists “link (no name)”). Probably icons in the menu. An accessibility finding.
> Finding: Typing in “Last Name” already filters the grid. The View Diff of “click button “Find Owner”” is empty: the button changes nothing.
> Finding: The owners grid's Name column is a RouterLink per row; a check by Name can't read it (spike finding), so these scenarios check the Address column.
> Finding: “has not been found” is never shown: `OwnersFindView.showMessage(..)` exists, but nothing calls it. The signed-off line in “Searching for a last name nobody has shows no owners” expects it, so that scenario fails until the application is fixed. The application stays unmodified in this spike.

## Searching by last name lists the matching owners {#owners.find-by-last-name}
Actor: anonymous · Opens: /owners/find

- fill text field “Last Name” with “Davis”
- click button “Find Owner”
- see grid with row count “2”
- see row where Address is “638 Cardinal Ave.” in grid
- see row where Address is “563 Friendly St.” in grid

## Searching for a last name nobody has shows no owners {#owners.find-nobody}
Actor: anonymous · Opens: /owners/find

- fill text field “Last Name” with “Nobody”
- click button “Find Owner”
- see grid empty
- see notification “has not been found”

## Add Owner on the search page opens the new owner form {#owners.add-owner-button}
Actor: anonymous · Opens: /owners/find

- click button “Add Owner”
- see path “owners/new”
