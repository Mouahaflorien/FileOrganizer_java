import java.io.File;

/**
 * Represents a file item with its metadata for classification.
 */
public class FileModel {
    private final String fileName;
    private final String extension;
    private final String absolutePath;
    private final File physicalFile;

    // Constructor: Analyzes the physical file upon creation
    public FileModel(File physicalFile) {
        this.physicalFile = physicalFile;
        this.fileName = physicalFile.getName();
        this.absolutePath = physicalFile.getAbsolutePath();
        this.extension = extractExtension(this.fileName);
    }

    // Helper method to isolate the file extension (e.g., "report.pdf" -> "pdf")
    private String extractExtension(String fileName) {
        int dotIndex = fileName.lastIndexOf('.');
        // Ensure the dot exists and is not the first or last character
        if (dotIndex > 0 && dotIndex < fileName.length() - 1) {
            return fileName.substring(dotIndex + 1).toLowerCase();
        }
        return "no_extension";
    }

    // Getters (OOP Encapsulation)
    public String getFileName() { return fileName; }
    public String getExtension() { return extension; }
    public String getAbsolutePath() { return absolutePath; }
    public File getPhysicalFile() { return physicalFile; }
}