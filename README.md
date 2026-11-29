# Computer Science Interactive Flowchart

This is a flowchart that allows the user to interact with the Computer Science current courses at Purdue.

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

The terminal will greet you with the following script:

⋆.˚ ─────────୨ৎ──────── ⋆.˚Welcome to the Purdue University Computer Science⋆.˚ ─────────୨ৎ──────── ⋆.˚
What do you want to find information about?
To find information about courses, type in 1
To find information about different CS tracks, type in 2
To find the courses you need to take taking a certain course, type in 3
To view the courses in a map, type in 4
To exit, type in "Exit"

What do you want to find information about? 

Read through the options and choose the the option you think would solve your problem. For example, if I want to search information about course CS25100, I will type in 1 and hit enter. After each option, there will be a description on how to type in the input. For option 4, no input is needed, therefore there will be no description for this option.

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

That should be the output. The system also handle faulty course code, in case you type in the wrong input, instead of crashing. Each mode will have a description, and it's important that you read through the description before typing in the input. 

For the updated version, you should be able to view MATH course and STAT course as well, but since this programme is primarily for CS courses, not all the STAT and MATH courses are available, only those that contribute to the CS degree count.

## Roadmap

- [X] Course.java function without compile error or logic error. Build the first Course object CS 180.
- [X] Build multi courses in System.java and build a prerequisite system.
- [X] Include basic information retrieved from Purdue website about the courses.
- [X] Include different information about difference CS concentrations.
- [X] Build a function that finds all the courses needed to learn to reach a course.
- [X] Clickable JFrame map of courses
- [X] Add MATH and STAT courses, beside CS courses
- [ ] Improve the User Interface, starting to look for new utilities for version 3.0

## Demo

Video link: 

## Author

Gia Bao Vu, https://github.com/vgbao435/CS193

