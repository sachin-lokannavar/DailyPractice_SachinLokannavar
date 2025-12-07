class Student {
    constructor(id, name, age) {
        this.id = id;
        this.name = name;
        this.age = age;
    }
}

class StudentManager {
    constructor() {
        this.students = [];
    }

    addStudent(id, name, age) {
        const exists = this.students.find(s => s.id === id);

        if (exists) {
            return "Error: Student ID must be unique.";
        }

        // Create the student object inside the function
        const newStudent = new Student(id, name, age);
        this.students.push(newStudent);
        return "Student added successfully.";
    }

    getStudentById(id) {
        const student = this.students.find(s => s.id === id);

        if (!student) {
            return "Student not found.";
        }

        return student;
    }

    updateStudent(id, name, age) {
        const student = this.students.find(s => s.id === id);

        if (!student) {
            return "Error: Student ID not found.";
        }

        // Update properties from the arguments
        if (name) student.name = name;
        if (age) student.age = age;

        return "Student updated successfully.";
    }

    deleteStudent(id) {
        const index = this.students.findIndex(s => s.id === id);

        if (index === -1) {
            return "Error: Student ID not found.";
        }

        this.students.splice(index, 1);
        return "Student deleted successfully.";
    }

    getAllStudents() {
        return this.students;
    }
}

module.exports = { Student, StudentManager };