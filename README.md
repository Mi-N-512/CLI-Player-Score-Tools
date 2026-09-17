# CLI-Player-Score-Tools

Collects player names and scores and prints average.

This is a revision exercise. It is preserved as an educational implementation; the limitations below describe its actual scope.

## Implemented behavior

- Collects player names and scores and prints average.
- Reads hash-delimited player records and reports integer mean score.
- Collects player scores, calculates average and writes a player text file.

## Stack and structure

Java SE; Java SE / Swing. Build system: Ant. Verified with JDK 21.0.1. Original configured Java level: ['1.8'].

`components/` retains related source projects and their original build files; the root Ant build compiles their shared sources together. APIs and alternative entrypoints are retained without merging their algorithms.

## Prerequisites and commands

Use JDK 21 and Apache Ant 1.10+. Run from this repository root.

```text
ant compile
```

Run a selected entrypoint after a successful build (PowerShell/Windows):

```text
java -cp "build/classes;lib/*" gamesaveragequestion3.GamesAverageQuestion3
```

On Linux/macOS replace the classpath semicolon with a colon. Swing applications need a graphical desktop.

Entrypoints:

- `gamesaveragequestion3.GamesAverageQuestion3`
- `gamesaveragequestion2.GamesAveragequestion2`
- `gamesaverage.GamesAverage`

No meaningful original automated test suite was found. A successful build is not proof that every feature works.

## Configuration and data

No external account or secret configuration is required by the implemented code unless listed under dependencies or limitations. Local file inputs must be present in the working directory expected by the source parser.

Dataset layouts and preparation:

- {'file': 'PlayerInfo.txt', 'format': 'One firstName#surname#integerScore record per line, no header', 'synthetic_strategy': 'Replace personal fields with synthetic names, retain multiple scores. GamesAverage does not read file; recorder currently writes malformed content and should not be represented as valid fixture.'}
- {'file': 'PlayerInfo.txt', 'format': 'One firstName#surname#integerScore record per line, no header', 'synthetic_strategy': 'Replace personal fields with synthetic names, retain multiple scores. GamesAverage does not read file; recorder currently writes malformed content and should not be represented as valid fixture.'}
- {'file': 'PlayerInfo.txt', 'format': 'One firstName#surname#integerScore record per line, no header', 'synthetic_strategy': 'Replace personal fields with synthetic names, retain multiple scores. GamesAverage does not read file; recorder currently writes malformed content and should not be represented as valid fixture.'}

Bundled text records are synthetic examples replacing original records; they are not real people or production data. Some exercises write to these files, so use a disposable local copy for runs.

## Verification

Build passed. Interactive application flow was not exercised. 

## Known limitations

- Loops one more than requested player count; zero count divides by zero.
- Empty file divides by zero; extra unrelated string concatenation output.
- Off-by-one loop; only final player retained and duplicated in file; related extension of GamesAverage.

## Source preparation and history

Published as a new clean snapshot with a GitHub noreply author. No original Git history was present in these NetBeans project folders. Source structure, build manifests, relevant assets and synthetic fixtures are retained. Original folders remain untouched. Related older copies, starters and archives are accounted for in the separate publication inventory. Related components and API variants are retained in this repository rather than split into duplicate repositories. 

Private IDE state, machine paths, personal author metadata, original personal datasets, local databases, dependencies, generated build output and archives are excluded or replaced. Local real configuration and credentials must remain ignored. No discovered credentials were used. Only a credential’s owner can revoke it; this export does not establish whether an original credential was active.
