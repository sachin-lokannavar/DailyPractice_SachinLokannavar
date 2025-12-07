
class Book {
    constructor(bookID, title, author, publicationYear) {
        // update the constructor
        this.bookID = bookID;
        this.title = title;
        this.author = author;
        this.publicationYear = publicationYear;
    }
}

class LibraryManager {
    constructor() {
 
        this.books = [];
    }

    addBook(book) {
        // Validation for required fields
        if (!book.bookID || !book.title || !book.author || !book.publicationYear) {
            return "Error: All book details (bookID, title, author, publicationYear) are required.";
        }

        // Check for unique bookID
        if (this.books.some(b => b.bookID === book.bookID)) {
            return `Error: Book with bookID ${book.bookID} already exists.`;
        }

        this.books.push(book);
        return `Success: Book "${book.title}" added to the catalog.`;
    }

    getBookById(bookID) {
        // write your code
        const book = this.books.find(b => b.bookID === bookID);

        if (!book) {
            return `Error: Book with bookID ${bookID} not found.`;
        }
        return book;
    }

    updateBook(bookID, newData) {
        // write your code
        const index = this.books.findIndex(b => b.bookID === bookID);

        if (index === -1) {
            return `Error: Book with bookID ${bookID} does not exist in the system.`;
        }

        // Apply updates while ensuring the bookID remains unchanged
        this.books[index] = {
            ...this.books[index],
            ...newData,
            bookID: bookID // Ensure bookID is not accidentally overwritten
        };

        return `Success: Book with bookID ${bookID} information updated.`;
    }

    deleteBook(bookID) {
        // write your code
        const initialLength = this.books.length;
        this.books = this.books.filter(b => b.bookID !== bookID);

        if (this.books.length === initialLength) {
            return `Error: Book with bookID ${bookID} not found.`;
        }

        return `Success: Book with bookID ${bookID} removed from the catalog.`;
    }

    getAllBooks() {
        // write your code
        return this.books;
    }
}

module.exports = { Book, LibraryManager };