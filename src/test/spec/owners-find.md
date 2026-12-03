# Owners Find

<!-- DRAFT from discovery (spike #859). Sign-off: resolve every marker, then merge. -->

> [seen only] On every page, the tabs show “Home” as selected, whatever the route. Is that intended?
> [seen only] Five links have no name (the sweep lists “link (no name)”). Probably icons in the menu. An accessibility finding.
> [seen only] Typing in “Last Name” already filters the grid. The View Diff of “click button “Find Owner”” is empty: the button changes nothing.
> [source only] The owners grid's Name column is a RouterLink per row; a check by Name can't read it (spike finding), so these scenarios check the Address column.

## Searching by last name lists the matching owners {#owners.find-by-last-name}
Actor: anonymous · Opens: /owners/find

- fill text field “Last Name” with “Davis”
  <!-- ✔ 1/1 -->
  <!-- ~ grid: 10 → 2 rows (+2, -10, ~0) -->
- click button “Find Owner”
  <!-- ✗ Changed nothing -->
- see grid with row count “2”   [observed: confirm]
  <!-- ⚠ Misplaced assertion: click button “Find Owner” didn't change it -->
- see row where Address is “638 Cardinal Ave.” in grid   [observed: confirm]
  <!-- ⚠ Misplaced assertion: click button “Find Owner” didn't change it -->
- see row where Address is “563 Friendly St.” in grid   [observed: confirm]
  <!-- ⚠ Misplaced assertion: click button “Find Owner” didn't change it -->

## Searching for a last name nobody has shows no owners {#owners.find-nobody}
Actor: anonymous · Opens: /owners/find

- fill text field “Last Name” with “Nobody”
  <!-- ✔ 1/1 -->
  <!-- ~ grid: 10 → 0 rows (+0, -10, ~0) -->
- click button “Find Owner”
  <!-- ✗ Changed nothing -->
- see grid empty   [observed: confirm]
  <!-- ⚠ Misplaced assertion: click button “Find Owner” didn't change it -->
- see notification “has not been found”   [source only] OwnersFindView.showMessage(messageKey) exists, but nothing calls it

## Add Owner on the search page opens the new owner form {#owners.add-owner-button}
Actor: anonymous · Opens: /owners/find

- click button “Add Owner”
  <!-- ~ path “/owners/find” → “/owners/new” (13 components) -->
- see path “owners/new”   [observed: confirm]
