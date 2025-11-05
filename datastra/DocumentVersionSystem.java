import java.util.*;

// Class to represent a single document version
class DocumentVersion {
    String versionName;
    String content;
    Date timestamp;

    public DocumentVersion(String versionName, String content) {
        this.versionName = versionName;
        this.content = content;
        this.timestamp = new Date();
    }

    public void display() {
        System.out.println("\nVersion: " + versionName);
        System.out.println("Timestamp: " + timestamp);
        System.out.println("Content:\n" + content);
    }
}

// Main Version Control System class
class DocumentVersionControl {
    private Map<String, Stack<DocumentVersion>> documents = new HashMap<>();

    // Create a new document
    public void createDocument(String name, String content) {
        if (documents.containsKey(name)) {
            System.out.println("Document already exists!");
            return;
        }
        Stack<DocumentVersion> versions = new Stack<>();
        versions.push(new DocumentVersion("v1.0", content));
        documents.put(name, versions);
        System.out.println("Document '" + name + "' created successfully!");
    }

    // Update existing document (new version)
    public void updateDocument(String name, String newContent) {
        if (!documents.containsKey(name)) {
            System.out.println("Document not found!");
            return;
        }
        Stack<DocumentVersion> versions = documents.get(name);
        String newVersion = "v" + (versions.size() + 1) + ".0";
        versions.push(new DocumentVersion(newVersion, newContent));
        System.out.println("Document '" + name + "' updated to version " + newVersion);
    }

    // View all versions of a document
    public void viewVersions(String name) {
        if (!documents.containsKey(name)) {
            System.out.println("Document not found!");
            return;
        }
        Stack<DocumentVersion> versions = documents.get(name);
        System.out.println("\nAll versions of '" + name + "':");
        for (DocumentVersion v : versions) {
            v.display();
        }
    }

    // Restore previous version
    public void restorePreviousVersion(String name) {
        if (!documents.containsKey(name)) {
            System.out.println("Document not found!");
            return;
        }
        Stack<DocumentVersion> versions = documents.get(name);
        if (versions.size() <= 1) {
            System.out.println("No previous version to restore!");
            return;
        }
        versions.pop();
        System.out.println("Restored '" + name + "' to version " + versions.peek().versionName);
    }

    // Delete a document
    public void deleteDocument(String name) {
        if (!documents.containsKey(name)) {
            System.out.println("Document not found!");
            return;
        }
        documents.remove(name);
        System.out.println("Document '" + name + "' deleted successfully!");
    }
}

// Main Class
public class DocumentVersionSystem {
    public static void main(String[] args) {
        Scanner sc = new Scanner(System.in);
        DocumentVersionControl dvc = new DocumentVersionControl();
        int choice;

        do {
            System.out.println("\n=== DOCUMENT VERSION CONTROL SYSTEM ===");
            System.out.println("1. Create Document");
            System.out.println("2. Update Document");
            System.out.println("3. View Document Versions");
            System.out.println("4. Restore Previous Version");
            System.out.println("5. Delete Document");
            System.out.println("6. Exit");
            System.out.print("Enter your choice: ");
            choice = sc.nextInt();
            sc.nextLine(); // consume newline

            switch (choice) {
                case 1:
                    System.out.print("Enter document name: ");
                    String name = sc.nextLine();
                    System.out.print("Enter content: ");
                    String content = sc.nextLine();
                    dvc.createDocument(name, content);
                    break;

                case 2:
                    System.out.print("Enter document name: ");
                    name = sc.nextLine();
                    System.out.print("Enter new content: ");
                    String newContent = sc.nextLine();
                    dvc.updateDocument(name, newContent);
                    break;

                case 3:
                    System.out.print("Enter document name: ");
                    name = sc.nextLine();
                    dvc.viewVersions(name);
                    break;

                case 4:
                    System.out.print("Enter document name: ");
                    name = sc.nextLine();
                    dvc.restorePreviousVersion(name);
                    break;

                case 5:
                    System.out.print("Enter document name: ");
                    name = sc.nextLine();
                    dvc.deleteDocument(name);
                    break;

                case 6:
                    System.out.println("Exiting... Goodbye!");
                    break;

                default:
                    System.out.println("Invalid choice! Try again.");
            }
        } while (choice != 6);

        sc.close();
    }
}

