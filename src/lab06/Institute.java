package lab06;

import java.util.ArrayList;
import java.util.Iterator;
import java.util.List;

public class Institute {
    private final String name;
    private final List<Faculty> faculties;

    public Institute(String name) {
        if (name == null || name.isBlank()) {
            throw new IllegalArgumentException("Назва інституту не може бути порожньою!");
        }
        this.name = name;
        this.faculties = new ArrayList<>();
    }

    public String getName() {
        return name;
    }

    public List<Faculty> getFaculties() {
        return faculties;
    }

    public void addFaculty(Faculty faculty) {
        if (faculty == null) {
            throw new NullPointerException("Факультет не може бути null!");
        }
        faculties.add(faculty);
    }

    public int getTotalStudentsCount() {
        int total = 0;
        Iterator<Faculty> iterator = faculties.iterator();
        while (iterator.hasNext()) {
            Faculty faculty = iterator.next();
            total += faculty.getStudents().size();
        }
        return total;
    }

    public Faculty getLargestFaculty() {
        if (faculties.isEmpty()) {
            throw new IllegalArgumentException("В інституті немає жодного факультету!");
        }

        Iterator iterator = faculties.iterator();
        Faculty largestFaculty = (Faculty) iterator.next();
        int maxStudents = largestFaculty.getStudents().size();

        while (iterator.hasNext()) {
            Faculty current = (Faculty) iterator.next();
            int currentCount = current.getStudents().size();
            if (currentCount > maxStudents) {
                maxStudents = currentCount;
                largestFaculty = current;
            }
        }
        return largestFaculty;
    }

    public List<Student> getExcellentStudents() {
        List<Student> result = new ArrayList<>();
        for (Faculty faculty : faculties) {
            for (Student student : faculty.getStudents()) {
                double grade = student.getAverageGrade();
                if (grade >= 95.0 && grade <= 100.0) {
                    result.add(student);
                }
            }
        }
        return result;
    }
}
