class Book:
    def __init__(self, title, author, copies=1):
        self.title = title
        self.author = author
        self.copies = copies

    def is_available(self):
        return self.copies > 0

    def borrow(self):
        if self.is_available():
            self.copies -= 1
            return True
        return False

    def return_book(self):
        self.copies += 1


class Library:
    def __init__(self):
        self.books = []

    def add_book(self, title, author, copies=1):
        for book in self.books:
            if book.title == title and book.author == author:
                book.copies += copies
                return
        self.books.append(Book(title, author, copies))

    def display_books(self):
        print("\nAvailable Books in Library:")
        for book in self.books:
            print(f"Title: {book.title}, Author: {book.author}, Copies: {book.copies}")
        print()

    def borrow_book(self, title):
        for book in self.books:
            if book.title.lower() == title.lower():
                if book.borrow():
                    print(f"You have borrowed '{book.title}'.\n")
                    return
                else:
                    print("Sorry, the book is currently unavailable.\n")
                    return
        print("Book not found in the library.\n")

    def return_book(self, title):
        for book in self.books:
            if book.title.lower() == title.lower():
                book.return_book()
                print(f"You have returned '{book.title}'.\n")
                return
        print("Book not found in the library.\n")


# Main Program
def main():
    library = Library()

    # Pre-loaded books
    library.add_book("Python Programming", "John Doe", 3)
    library.add_book("Data Structures", "Jane Smith", 2)

    while True:
        print("==== Library Menu ====")
        print("1. Display Books")
        print("2. Add Book")
        print("3. Borrow Book")
        print("4. Return Book")
        print("5. Exit")
        choice = input("Enter your choice (1-5): ")

        if choice == '1':
            library.display_books()
        elif choice == '2':
            title = input("Enter book title: ")
            author = input("Enter author name: ")
            copies = int(input("Enter number of copies: "))
            library.add_book(title, author, copies)
            print("Book added successfully.\n")
        elif choice == '3':
            title = input("Enter book title to borrow: ")
            library.borrow_book(title)
        elif choice == '4':
            title = input("Enter book title to return: ")
            library.return_book(title)
        elif choice == '5':
            print("Exiting the Library Management System.")
            break
        else:
            print("Invalid choice. Please try again.\n")


if __name__ == "__main__":
    main()
