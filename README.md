# BookQueue

A command-line app that keeps a prioritized to-read list and recommends what to read next.

## The Problem

As a reader, I'm always noting down books I want to read in the future. However, coming back to them and selecting what to read next can often be overwhelming. BookQueue stores my to-read list with priorities (1 = read first, 5 = read last) and recommends a book based on its priority and how long it has been waiting in the queue. When I finish a book, I can mark it finished and give it a personal rating.

## How It Works

BookQueue is a Java command-line app. It loads the user's previously saved list on startup, shows a menu with options to edit the queue, and saves on quit.
- **ReadingQueue** holds the list of books and handles add, remove, find, sort, filter, and marking a book finished with a rating.
- **Book** and **Status** represent a single book and validate its fields.
- **FileStorage** saves the queue to `data/books.txt` and loads it back.
- **Recommender** scores every `TO_READ` book using time and priority weights and recommends the highest score. Books that are being read or finished are skipped.

![System diagram](docs/System%20Diagram.drawio.png)

## Tech Stack

- **Language:** Java 25
- **Libraries:** Java standard library
- **Testing:** JUnit 5
- **Data storage:** plain text file `data/books.txt`, `|`-delimited
- **Version control:** Git / GitHub

## Setup

**Requirements:** Git and a JDK, version 25 or newer (check with `javac --version`).

1. Clone the repo and cd into it:
   ```
   git clone https://github.com/<your-username>/cs193-reading-tracker.git
   cd cs193-reading-tracker
   ```
2. Compile:
   ```
   javac -d out src/*.java
   ```
3. Run from the project root:
   ```
   java -cp out Main
   ```
**(Optional) Run the tests:**
```
javac -d out -cp lib/junit-platform-console-standalone-1.14.5.jar src/*.java test/*.java
java -jar lib/junit-platform-console-standalone-1.14.5.jar execute --class-path out --scan-class-path
```

## Usage

- **Add** takes one line: `Title,Author,Pages,Genre,Priority`. Priority is 1 (read first) to 5 (read last). Fields can't contain commas or `|`, and duplicate titles are rejected.
- **Sort** asks user to choose either `priority`, `date`, or `pages`, then returns a sorted list of books.
- **Filter** first asks user to pick between `genre` or `status`, then for the value to filter results by.
- **Finish** asks for the title of the finished book and a rating from 1 to 5, then marks the book as finished.
- Changes are saved when you choose **Quit**.

**Example Run**
```
1) Add  2) List  3) Remove  4) Recommend  5) Sort  6) Filter  7) Finish 8) Quit
> 1    
Enter book details: Title,Author,Pages,Genre,Priority
> Dune,Frank Herbert,612,sci-fi,2
Added Dune

1) Add  2) List  3) Remove  4) Recommend  5) Sort  6) Filter  7) Finish 8) Quit
> 1
Enter book details: Title,Author,Pages,Genre,Priority
> Wonder,RJ Palacio,320,children's fiction,1
Added Wonder

1) Add  2) List  3) Remove  4) Recommend  5) Sort  6) Filter  7) Finish 8) Quit
> 2
Dune by Frank Herbert (612 pages, sci-fi) [Priority 2, TO_READ]
Wonder by RJ Palacio (320 pages, children's fiction) [Priority 1, TO_READ]

1) Add  2) List  3) Remove  4) Recommend  5) Sort  6) Filter  7) Finish 8) Quit
> 5
Sort by (priority/date/pages): pages
Wonder by RJ Palacio (320 pages, children's fiction) [Priority 1, TO_READ]
Dune by Frank Herbert (612 pages, sci-fi) [Priority 2, TO_READ]

1) Add  2) List  3) Remove  4) Recommend  5) Sort  6) Filter  7) Finish 8) Quit
> 6
Filter by (genre/status): genre
Genre: sci-fi
Dune by Frank Herbert (612 pages, sci-fi) [Priority 2, TO_READ]

1) Add  2) List  3) Remove  4) Recommend  5) Sort  6) Filter  7) Finish 8) Quit
> 4
Recommended: Wonder by RJ Palacio (320 pages, children's fiction) [Priority 1, TO_READ]

1) Add  2) List  3) Remove  4) Recommend  5) Sort  6) Filter  7) Finish 8) Quit
> 7
Title of finished book: Wonder
Rating (1-5): 5
Marked Wonder as finished.

1) Add  2) List  3) Remove  4) Recommend  5) Sort  6) Filter  7) Finish 8) Quit
> 4
Recommended: Dune by Frank Herbert (612 pages, sci-fi) [Priority 2, TO_READ]

1) Add  2) List  3) Remove  4) Recommend  5) Sort  6) Filter  7) Finish 8) Quit
> 2
Dune by Frank Herbert (612 pages, sci-fi) [Priority 2, TO_READ]
Wonder by RJ Palacio (320 pages, children's fiction) [Priority 1, FINISHED, rated 5]

1) Add  2) List  3) Remove  4) Recommend  5) Sort  6) Filter  7) Finish 8) Quit
> 8
Saved. Goodbye!
```

## Roadmap

- [x] Add, list, and remove books (title, author, pages, genre, priority 1-5)
- [x] Save and load the queue between runs (`data/books.txt`)
- [x] Sort by priority, date added, or page count
- [x] Filter by genre or status
- [x] Recommend what to read next, based on priority and time in the queue
- [x] Input validation, duplicate-title rejection, and empty-queue handling
- [x] Mark a book as finished and give it a personal rating (1-5)
- [ ] Use personal ratings to influence future recommendations
- [ ] More sorting and filtering options

## Demo

[Video walkthrough](https://youtu.be/RxgXKDolYQM)

## Author

Nithya Tyagi, https://github.com/04nithya
