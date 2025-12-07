 // Array to hold student records
        const students = [];

        // Validate student object
        function isValidStudent(student) {
            if (typeof student.name !== "string") {
                console.warn("Invalid name entered:", student);
                return false;
            }

            if (!Array.isArray(student.marks) || student.marks.length !== 3) {
                console.warn("Invalid marks format:", student);
                return false;
            }

            for (let mark of student.marks) {
                if (typeof mark !== "number" || isNaN(mark)) {
                    console.warn("Invalid mark detected:", mark, "in student:", student);
                    return false;
                }
            }

            return true;
        }

        // Calculate average marks
        function calculateAverage(marks) {
            let total = 0;
            for (let i = 0; i < marks.length; i++) {
                total += marks[i];
            }
            return total / marks.length;
        }

        // Determine grade
        function getGrade(avg) {
            if (avg >= 90) return 'A';
            else if (avg >= 80) return 'B';
            else if (avg >= 70) return 'C';
            else return 'D';
        }

        // Scholarship based on grade
        function calculateTotalScholarship(grade) {
            switch (grade) {
                case 'A': return 1000;
                case 'B': return 500;
                case 'C': return 200;
                default: return 0;
            }
        }

        // Generate report for valid students
        function generateReport(studentList) {
            for (let i = 0; i < studentList.length; i++) {
                const currentStudent = studentList[i];
                if (!isValidStudent(currentStudent)) {
                    console.log("Skipping invalid student record:", currentStudent);
                    continue;
                }

                const avg = calculateAverage(currentStudent.marks);
                const grade = getGrade(avg);
                const scholarship = calculateTotalScholarship(grade);

                console.log(`Report for ${currentStudent.name}: Average = ${avg.toFixed(2)}, Grade = ${grade}, Scholarship = ₹${scholarship}`);
            }
        }

        // Prompt user for input
        let name = prompt("Enter student name:");
        let marksInput = prompt("Enter marks for 3 subjects separated by commas:");
        let marks = marksInput.split(',').map(mark => parseFloat(mark.trim()));

        let newStudent = { name: name, marks: marks };
        students.push(newStudent);

        // Generate report
        generateReport(students);