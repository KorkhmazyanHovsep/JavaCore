package classroomexamples.studentportal.util;

import classroomexamples.studentportal.storage.CourseStorage;
import classroomexamples.studentportal.storage.StudentStorage;

import java.io.File;
import java.io.FileInputStream;
import java.io.FileOutputStream;
import java.io.IOException;
import java.io.ObjectInputStream;
import java.io.ObjectOutputStream;

public class FileUtil {

    private static final String DATA_DIR = "data";
    private static final String COURSE_STORAGE_FILE = DATA_DIR + File.separator + "courses.ser";
    private static final String STUDENT_STORAGE_FILE = DATA_DIR + File.separator + "students.ser";

    public static void serializeCourseStorage(CourseStorage courseStorage) {
        ensureDataDirExists();
        try (ObjectOutputStream oos = new ObjectOutputStream(new FileOutputStream(COURSE_STORAGE_FILE))) {
            oos.writeObject(courseStorage);
        } catch (IOException e) {
            System.out.println("Failed to save courses: " + e.getMessage());
        }
    }

    public static CourseStorage deserializeCourseStorage() {
        File file = new File(COURSE_STORAGE_FILE);
        if (!file.exists()) {
            return new CourseStorage();
        }
        try (ObjectInputStream ois = new ObjectInputStream(new FileInputStream(file))) {
            return (CourseStorage) ois.readObject();
        } catch (IOException | ClassNotFoundException e) {
            System.out.println("Failed to load courses, starting with empty storage: " + e.getMessage());
            return new CourseStorage();
        }
    }

    public static void serializeStudentStorage(StudentStorage studentStorage) {
        ensureDataDirExists();
        try (ObjectOutputStream oos = new ObjectOutputStream(new FileOutputStream(STUDENT_STORAGE_FILE))) {
            oos.writeObject(studentStorage);
        } catch (IOException e) {
            System.out.println("Failed to save students: " + e.getMessage());
        }
    }

    public static StudentStorage deserializeStudentStorage() {
        File file = new File(STUDENT_STORAGE_FILE);
        if (!file.exists()) {
            return new StudentStorage();
        }
        try (ObjectInputStream ois = new ObjectInputStream(new FileInputStream(file))) {
            return (StudentStorage) ois.readObject();
        } catch (IOException | ClassNotFoundException e) {
            System.out.println("Failed to load students, starting with empty storage: " + e.getMessage());
            return new StudentStorage();
        }
    }

    private static void ensureDataDirExists() {
        File dir = new File(DATA_DIR);
        if (!dir.exists()) {
            dir.mkdirs();
        }
    }
}