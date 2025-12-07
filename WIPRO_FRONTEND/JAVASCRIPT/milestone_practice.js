
class Book {
    constructor(idCode, itemTitle, writer, pubYear) {
        // Unique property names for internal consistency
        this.idCode = idCode;
        this.itemTitle = itemTitle;
        this.writer = writer;
        this.pubYear = pubYear;
    }
}

class LibraryManager {
    constructor() {
        // Renamed the primary storage array
        this.catalog = [];
    }

    addBook(bookEntry) {
        // Validation check for necessary fields
        if (!bookEntry.idCode || !bookEntry.itemTitle || !bookEntry.writer || !bookEntry.pubYear) {
            return "Error: All book details are mandatory for creation.";
        }

        // Check for unique ID using the `some` method
        if (this.catalog.some(item => item.idCode === bookEntry.idCode)) {
            return `Error: Book ID ${bookEntry.idCode} already exists in the catalog.`;
        }

        this.catalog.push(bookEntry);
        return `Success: Book "${bookEntry.itemTitle}" added to the library.`;
    }

    getBookById(searchId) {
        // Using a unique variable name for the found object
        const record = this.catalog.find(item => item.idCode === searchId);

        if (!record) {
            return `Error: Book ID ${searchId} was not located in the system.`;
        }
        return record;
    }

    updateBook(idToModify, updatedFields) {
        // Find the specific index (position) of the book
        const bookIndex = this.catalog.findIndex(item => item.idCode === idToModify);

        if (bookIndex === -1) {
            return `Error: Book ID ${idToModify} does not exist for modification.`;
        }

        // Perform the update using the spread operator
        this.catalog[bookIndex] = {
            ...this.catalog[bookIndex],
            ...updatedFields,
            idCode: idToModify // Ensure the ID is never accidentally changed
        };

        return `Success: Information for Book ID ${idToModify} has been updated.`;
    }

    deleteBook(idToDelete) {
        const removalIndex = this.catalog.findIndex(item => item.idCode === idToDelete);

        if (removalIndex === -1) {
            return `Error: Cannot delete. Book ID ${idToDelete} was not found.`;
        }

        // Use splice to remove the element at the found index
        this.catalog.splice(removalIndex, 1);
        return `Success: Book ID ${idToDelete} successfully deleted from the catalog.`;
    }
    getAllBooks() {
        // Simply return the main array
        return this.catalog;
    }
}

module.exports = { Book, LibraryManager };



