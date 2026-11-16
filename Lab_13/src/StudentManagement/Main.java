package StudentManagement;

class InvalidIdException extends Exception {
    public InvalidIdException(String m) {
        super(m);
    }
}

class DuplicateException extends Exception {
    public DuplicateException(String m){
        super(m);
    }
}

class InvalidAgeException extends Exception {
    public InvalidAgeException(String m){
        super(m);
    }
}

class Student {
    private final String id;
    private final String name;
    private final int age;

    public Student(String id, String name, String ageText)
            throws InvalidIdException, InvalidAgeException, NumberFormatException {
        if (id == null || id.length() != 5) {
            throw new InvalidIdException("ID must be exactly 5 characters long (got " + (id == null ? 0 : id.length()) + ").");
        }
        if (id.contains(",") || name.contains(",")) {
            throw new IllegalArgumentException("ID and Name cannot contain commas in CSV format.");
        }

        int parsedAge = Integer.parseInt(ageText);

        if (parsedAge < 17 || parsedAge > 30) {
            throw new InvalidAgeException("Age must be between 17 and 30 (got " + parsedAge + ").");
        }

        this.id = id;
        this.name = name;
        this.age = parsedAge;
    }

    public String getId() {
        return id;
    }


    public String toCSV() {
        return id + "," + name + "," + age;
    }


}

public class Main {
}
