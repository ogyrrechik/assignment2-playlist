# Assignment 2. Playlist

**Amina Shamshidinova, IT-2602**

## 1. What the program does

This program is the core of a simple music app written in Java.
It has three classes: `Artist`, `Song` and `Playlist`.
An artist never changes after it is created, a song belongs to one artist and counts its plays and likes,
and a playlist keeps songs in a fixed order in an array.
The same song object can be in several playlists at once, and every class checks its input,
so bad values are stored as "unknown" instead of crashing the program.

![Class diagram](docs/classes.png)

## 2. How to compile and run

```
javac -d out src/*.java
java -cp out Main
java -cp out LabTests
```

Main output:

![Main output, part 1](docs/screenshots/main1.png)

![Main output, part 2](docs/screenshots/main2.png)

All tests passing:

![Tests](docs/screenshots/tests.png)

## 3. Questions

**Why may `getArtist()` return the object itself, while `getSongs()` must return a new array?**

`Artist` is immutable: all its fields are final and there are no setters, so nobody can change it
even if they get the object. The `songs` array in `Playlist` can be changed. If I returned the real
array, code outside could write `arr[0] = null` and break the playlist, and `count` would be wrong.
That is why `getSongs()` returns a new array with the same song objects.

**Why is the link between Playlist and Song an aggregation?**

A song is created outside the playlist and lives on its own. If a playlist is deleted, or a song is
removed from it, the song still exists. One song can also be in several playlists at the same time,
for example "No Pole" is in both "Morning" and "Gym".

**One bug I met and how I fixed it**

In `moveUp()` I first wrote the index check with `&&`: `index < 1 && index > count - 1`.
This condition can never be true, so a bad index like 0 passed the check and the program would crash
on `songs[-1]`. I changed `&&` to `||`, because an index is bad if it is too small **or** too big.

## 4. AI use

Tool: Claude (claude.ai).
What for: to explain the tasks step by step, give hints and check my code.
Code it touched: I wrote everything by myself, using Claude's hints and partial templates, and Claude pointed out my mistakes. 