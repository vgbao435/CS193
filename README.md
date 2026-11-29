# Computer Science Interactive Map

My project allow user to search the information about CS courses and tracks through terminal or an interactive map.

## The Problem

Purdue offers two things: a flowchart and a course catalog that shows information about the course. Everytime I have to search for a course, I have to change between the webs. This might be time-consuming, and at times, annoying. That leads to myself thinking, why don’t I integrate both into one?

## How It Works

For version 1.0, the user types in the console what course they want to find information about, and the system will answer some basic information back about the course, and return no such courses if the course does not exist.

For version 2.0, this will be extended into a basic flowchart that shows the information when a user clicks on the course.

## Tech Stack

- **Language:** Java JDK 25. To install Java JDK 25, please follow this link: 
    + For MacOS: https://www.oracle.com/java/technologies/downloads/#jdk25-mac
    * For Windows: https://www.oracle.com/java/technologies/downloads/#jdk25-windows
    * For Linux: https://www.oracle.com/java/technologies/downloads/#jdk25-linux 
- **Libraries:** Java Swing and AWT, both are already installed so no further library installation needed
- **Data storage:** Course objects built in System.java; course descriptions in course.csv, track description in track.csv
- **External data:** None

## Setup

To check whether you have installed java or your java version is 25 or not, please check by this below function. If your java version is lower than 25 or you haven't installed Java, please go back to the Tech Stack section above to install the version used.

```bash
java -version
```

Clone the repository and compile:

```bash
git clone https://github.com/vgbao435/CS193
cd CS193
javac -d out src/*.java
```

## Usage

```bash
java -cp out CS193.src.System
```

## Example run

```
⋆.˚ ─────────୨ৎ──────── ⋆.˚Welcome to the Purdue University Computer Science⋆.˚ ─────────୨ৎ──────── ⋆.˚
What do you want to find information about?
To find information about courses, type in 1
To find information about different CS tracks, type in 2
To find the courses you need to take before taking a certain course, type in 3
To view the courses in a map, type in 4
To exit, type in "Exit"
```

| Option | What it does | 
|:---:|---|
| `1` | Shows information about a course |
| `2` | Shows the information of a CS track | 
| `3` | Lists every course needed before a course |
| `4` | Opens the clickable course map |
| `Exit` | Closes the program | 

Each option prints instructions for its input first, so read them before typing. Type `Exit mode` to return to the menu.

For example, if you want to find the information about the course CS251, type 1, and then type CS251

```
What do you want to find information about? 1

To find information about Purdue CS courses, type in below the course code. The course code should be in the form __###
if the course has two ending 0s, and __##### if the course does not have two ending 0s
the "__" part is where the course code is. CS for Computer Science, STAT for statistics, MA for Math
Not all courses is available, and not all courses shows the full prerequisite list.
Concurrent prerequisite should be checked by yourself, this model does not account for it.
To exit this mode, type in "Exit mode"
What course do you want to find information about today? CS251

⋆.˚ ─────────୨ৎ──────── ⋆.˚
Course: CS251
Content: Data Structures and Algorithm
Number of credit hours: 3
Information: Running time analysis of algorithms and their implementations, one-dimensional data structures, trees, heaps, additional sorting algorithms,
binary search trees, hash tables, graphs, directed graphs, weighted graph algorithms, additional topics.
List of prerequisites: CS182 CS240
```

If you type a course code that doesn't exist, the program tells you so and lets you try again instead of crashing.

Math and Statistics courses are included too, but only those that count toward the CS degree, since the program focuses on CS courses.

## Roadmap

- [X] Course.java function without compile error or logic error. Build the first Course object CS 180.
- [X] Build multi courses in System.java and build a prerequisite system.
- [X] Include basic information retrieved from Purdue website about the courses.
- [X] Include different information about difference CS concentrations.
- [X] Build a function that finds all the courses needed to learn to reach a course.
- [X] Clickable JFrame map of courses
- [X] Add MATH and STAT courses, beside CS courses
- [ ] Improve the User Interface, looking into new problems in researching CS tracks.

## Demo

Video link: https://www.youtube.com/watch?v=prLHErwzEqs

## Author

Gia Bao Vu, https://github.com/vgbao435/CS193

