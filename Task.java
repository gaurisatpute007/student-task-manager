class Task {
    String title;
    String deadline;
    boolean isCompleted;

    Task(String title, String deadline) {
        this.title = title;
        this.deadline = deadline;
        this.isCompleted = false;
    }

    @Override
    public String toString() {
        return title + " | Deadline: " + deadline + " | " + (isCompleted ? "Done" : "Pending");
    }

    public String toFileString() {
        return title + "," + deadline + "," + isCompleted;
    }

    public static Task fromFileString(String line) {
        String[] parts = line.split(",");
        Task t = new Task(parts[0], parts[1]);
        t.isCompleted = Boolean.parseBoolean(parts[2]);
        return t;
    }
}