# Test cases

Kept by `cases.py` (skill nano-test-automation): edit through the script, so ids, columns and escaping stay right.
Inventory: the outcome classes of each unit, with the exits (`path:line`) that end in them and how often production hits them.
Cases: one active case per unit, class and state.

## Inventory

| unit | class | exits | prod |
|---|---|---|---|

## Cases

| id | unit | class | state | expected | source | tool | test | red | status |
|---|---|---|---|---|---|---|---|---|---|
| TC-001 | codeck identity | app id | codeck.properties present | BuildConfig.APPLICATION_ID equals codeck.applicationId | R3 | robolectric | CodeckIdentityTest.test_R3_TC_001_appIdComesFromCodeckProperties | 2026-12-15 | active |
| TC-002 | codeck identity | label default locale | default locale | app label equals codeck.appName | R3 | robolectric | CodeckIdentityTest.test_R3_TC_002_labelIsCodeckNameInDefaultLocale | 2026-12-15 | active |
| TC-003 | codeck identity | label translated locale | a locale DroidDeck translates (de) | app label equals codeck.appName, not the translated DroidDeck | R3 | robolectric | CodeckIdentityTest.test_R3_TC_003_labelIsCodeckNameInTranslatedLocale | 2026-12-15 | active |
| TC-004 | side by side install | both installed | official DroidDeck installed on the device | install exit 0; pm list shows both ids; both pids after am start | R5 | verify script (user runs on device) | codeck-sidebyside.ps1 |  | active |
| TC-005 | upstream merge | no rebrand conflict | upstream main ahead of codeck | git merge --no-commit upstream/main: no conflict in rebrand files | R6 | verify script | codeck-merge-dryrun.sh |  | active |
