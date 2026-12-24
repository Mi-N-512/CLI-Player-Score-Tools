<p align="center">
  <picture>
    <source media="(prefers-color-scheme: dark)" srcset="docs/images/banner-dark.png">
    <img src="docs/images/banner-light.png" width="820" alt="Player Score Tools: Collects player names and scores and prints average.">
  </picture>
</p>

<p align="center">
  <img src="https://img.shields.io/badge/Java-e76f00?logo=openjdk&logoColor=white" alt="Java">
  <img src="https://img.shields.io/badge/Swing%20dialogs-6e7681" alt="Swing dialogs">
</p>

<p align="center">
  <a href="#see-it-in-action">See it in action</a> ·
  <a href="#main-features">Features</a> ·
  <a href="#build-and-run">Build and run</a> ·
  <a href="#known-limitations">Known limitations</a>
</p>

Collects player names and scores and prints average. It asks its questions in small pop-up windows and prints the answer to the console.

This is a revision exercise.

## See it in action

### GamesAverage

<p align="center">
  <img src="docs/images/demo-1.webp" width="640" alt="Animated walkthrough: 4 windows and the printed result. The same steps are shown below.">
</p>

<table>
  <tr>
    <td align="center" width="50%"><img src="docs/screenshots/run1-step-01.png" width="360" alt="Input window asking &quot;How many players do you have?&quot; with &quot;2&quot; typed in"></td>
    <td align="center" width="50%"><img src="docs/screenshots/run1-step-02.png" width="360" alt="Input window asking &quot;Enter players name, surname and score :&quot; with &quot;Sam Lee 40&quot; typed in"></td>
  </tr>
  <tr>
    <td align="center"><b>Step 1.</b> It asks “How many players do you have?” Sample answer: <code>2</code></td>
    <td align="center"><b>Step 2.</b> It asks “Enter players name, surname and score :” Sample answer: <code>Sam Lee 40</code></td>
  </tr>
  <tr>
    <td align="center" width="50%"><img src="docs/screenshots/run1-step-03.png" width="360" alt="Input window asking &quot;Enter players name, surname and score :&quot; with &quot;Alex Moyo 55&quot; typed in"></td>
    <td align="center" width="50%"><img src="docs/screenshots/run1-step-04.png" width="360" alt="Input window asking &quot;Enter players name, surname and score :&quot; with &quot;Kim Naidoo 61&quot; typed in"></td>
  </tr>
  <tr>
    <td align="center"><b>Step 3.</b> It asks “Enter players name, surname and score :” Sample answer: <code>Alex Moyo 55</code></td>
    <td align="center"><b>Step 4.</b> It asks “Enter players name, surname and score :” Sample answer: <code>Kim Naidoo 61</code></td>
  </tr>
</table>

What it prints:

```text
Sam Lee 40

Alex Moyo       55

Kim Naidoo      61

The avrage score is :78
```

### GamesAveragequestion2

This one has no window. It prints:

```text
Player1 Example 23

Player2 Example 26

Player3 Example 29

Player4 Example 32

Player5 Example 35

Player6 Example 38

Player7 Example 41

Player8 Example 44

Player9 Example 47

Player10 Example        50

Player11 Example        53

Player12 Example        56

Player13 Example        59

…
```

### GamesAverageQuestion3

<p align="center">
  <img src="docs/images/demo-3.webp" width="640" alt="Animated walkthrough: 4 windows and the printed result. The same steps are shown below.">
</p>

<table>
  <tr>
    <td align="center" width="50%"><img src="docs/screenshots/run3-step-01.png" width="360" alt="Input window asking &quot;How many players do you have?&quot; with &quot;2&quot; typed in"></td>
    <td align="center" width="50%"><img src="docs/screenshots/run3-step-02.png" width="360" alt="Input window asking &quot;Enter players name, surname and score :&quot; with &quot;Sam Lee 40&quot; typed in"></td>
  </tr>
  <tr>
    <td align="center"><b>Step 1.</b> It asks “How many players do you have?” Sample answer: <code>2</code></td>
    <td align="center"><b>Step 2.</b> It asks “Enter players name, surname and score :” Sample answer: <code>Sam Lee 40</code></td>
  </tr>
  <tr>
    <td align="center" width="50%"><img src="docs/screenshots/run3-step-03.png" width="360" alt="Input window asking &quot;Enter players name, surname and score :&quot; with &quot;Alex Moyo 55&quot; typed in"></td>
    <td align="center" width="50%"><img src="docs/screenshots/run3-step-04.png" width="360" alt="Input window asking &quot;Enter players name, surname and score :&quot; with &quot;Kim Naidoo 61&quot; typed in"></td>
  </tr>
  <tr>
    <td align="center"><b>Step 3.</b> It asks “Enter players name, surname and score :” Sample answer: <code>Alex Moyo 55</code></td>
    <td align="center"><b>Step 4.</b> It asks “Enter players name, surname and score :” Sample answer: <code>Kim Naidoo 61</code></td>
  </tr>
</table>

What it prints:

```text
Sam Lee 40

Alex Moyo       55

Kim Naidoo      61

The avrage score is :78
```

<details>
<summary><b>About these pictures</b></summary>

- The pictures come from the real program, run on a separate hidden desktop with sample input.
- The answers typed in are made up.

</details>

## Main features

- Collects player names and scores and prints average.
- Reads hash-delimited player records and reports integer mean score.
- Collects player scores, calculates average and writes a player text file.

## Build and run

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

## Known limitations

- Loops one more than requested player count; zero count divides by zero.
- Empty file divides by zero; extra unrelated string concatenation output.
- Off-by-one loop; only final player retained and duplicated in file; related extension of GamesAverage.

<details>
<summary><b>Technical notes</b></summary>

### Stack and structure

Java SE; Java SE / Swing. Build system: Ant. Verified with JDK 21.0.1. Original configured Java level: ['1.8'].

`components/` retains related source projects and their original build files; the root Ant build compiles their shared sources together. APIs and alternative entrypoints are retained without merging their algorithms.

### Configuration and data

No external account or secret configuration is required by the implemented code unless listed under dependencies or limitations. Local file inputs must be present in the working directory expected by the source parser.

Dataset layouts and preparation:

- {'file': 'PlayerInfo.txt', 'format': 'One firstName#surname#integerScore record per line, no header', 'synthetic_strategy': 'Replace personal fields with synthetic names, retain multiple scores. GamesAverage does not read file; recorder currently writes malformed content and should not be represented as valid fixture.'}
- {'file': 'PlayerInfo.txt', 'format': 'One firstName#surname#integerScore record per line, no header', 'synthetic_strategy': 'Replace personal fields with synthetic names, retain multiple scores. GamesAverage does not read file; recorder currently writes malformed content and should not be represented as valid fixture.'}
- {'file': 'PlayerInfo.txt', 'format': 'One firstName#surname#integerScore record per line, no header', 'synthetic_strategy': 'Replace personal fields with synthetic names, retain multiple scores. GamesAverage does not read file; recorder currently writes malformed content and should not be represented as valid fixture.'}

Bundled text records are synthetic examples replacing original records; they are not real people or production data. Some exercises write to these files, so use a disposable local copy for runs.

### Verification

Build passed.

### Source preparation and history

Published as a new clean snapshot with a GitHub noreply author. No original Git history was present in these NetBeans project folders. Source structure, build manifests, relevant assets and synthetic fixtures are retained. Original folders remain untouched. Related older copies, starters and archives are accounted for in the separate publication inventory. Related components and API variants are retained in this repository rather than split into duplicate repositories. 

Private IDE state, machine paths, personal author metadata, original personal datasets, local databases, dependencies, generated build output and archives are excluded or replaced. Local real configuration and credentials must remain ignored. No discovered credentials were used. Only a credential’s owner can revoke it; this export does not establish whether an original credential was active.

</details>
