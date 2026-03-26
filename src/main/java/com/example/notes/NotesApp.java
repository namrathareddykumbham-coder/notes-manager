public class NotesApp {
    private static List<Note> notes = new ArrayList<>();
    private static int nextId = 1;

    public static void main(String[] args) {
        Scanner scanner = new Scanner(System.in);
        while (true) {
            System.out.println("\n--- Notes Manager ---");
            System.out.println("1. Add Note");
            System.out.println("2. Edit Note");
            System.out.println("3. Delete Note");
            System.out.println("4. List Notes");
            System.out.println("5. Exit");
            System.out.print("Choose option: ");

            String option = scanner.nextLine();

            switch (option) {
                case "1":
                    System.out.print("Title: ");
                    String title = scanner.nextLine();
                    System.out.print("Content: ");
                    String content = scanner.nextLine();
                    notes.add(new Note(nextId++, title, content));
                    System.out.println("Added!");
                    break;

                case "2":
                    System.out.print("Note ID to edit: ");
                    int id = Integer.parseInt(scanner.nextLine());
                    Note note = notes.stream()
                                     .filter(n -> n.getId() == id)
                                     .findFirst()
                                     .orElse(null);
                    if (note != null) {
                        System.out.print("New Title: ");
                        note.setTitle(scanner.nextLine());
                        System.out.print("New Content: ");
                        note.setContent(scanner.nextLine());
                        System.out.println("Note updated!");
                    } else {
                        System.out.println("Note not found.");
                    }
                    break;

                case "4":
                    System.out.println("All Notes:");
                    for (Note n : notes) {
                        System.out.println(n);
                    }
                    break;

                case "5":
                    System.out.println("Exiting...");
                    return;

                default:
                    System.out.println("Invalid option.");
            }
        }
    }
}
