import java.io.File;
import java.io.IOException;
import java.nio.file.Files;
import java.nio.file.Path;
import java.nio.file.Paths;
import java.nio.file.StandardCopyOption;

/**
 * Handles the scanning and sorting logic of the target directory.
 */
public class FileSorter {

    /**
     * Scans the target folder and sorts its files into sub-directories.
     * @param targetDirectoryPath The absolute path of the directory to clean up.
     */
    public void sortDirectory(String targetDirectoryPath) {
        File folder = new File(targetDirectoryPath);

        // Safety check: verify if the path points to a valid directory
        if (!folder.exists() || !folder.isDirectory()) {
            System.err.println("Error: The provided path is not a valid directory.");
            return;
        }

        File[] filesList = folder.listFiles();
        if (filesList == null || filesList.length == 0) {
            System.out.println("The directory is empty. Nothing to sort.");
            return;
        }

        System.out.println("Starting sorting process in: " + targetDirectoryPath);

        for (File currentFile : filesList) {
            // We only want to sort files, we skip existing directories
            if (currentFile.isFile()) {
                FileModel fileModel = new FileModel(currentFile);
                String subFolder = getTargetSubFolder(fileModel.getExtension());

                moveFileToSubFolder(fileModel, targetDirectoryPath, subFolder);
            }
        }
        System.out.println("Sorting completed successfully!");
    }

    /**
     * Determines the appropriate folder name based on the file extension.
     */
    private String getTargetSubFolder(String extension) {
        return switch (extension) {
            case "pdf", "docx", "doc", "txt", "xlsx" -> "Documents";
            case "jpg", "jpeg", "png", "gif" -> "Images";
            case "zip", "rar", "tar", "gz" -> "Archives";
            case "mp3", "wav" -> "Audio";
            case "mp4", "avi", "mkv" -> "Videos";
            case "exe", "msi" -> "Executables";
            default -> "Others";
        };
    }

    /**
     * Safely moves the file to its destination using Java NIO API.
     */
    private void moveFileToSubFolder(FileModel file, String basePath, String subFolder) {
        try {
            // Construct target path (e.g., C:/Users/Downloads/Documents/)
            Path targetDirPath = Paths.get(basePath, subFolder);

            // Create the directory if it does not exist yet
            if (Files.notExists(targetDirPath)) {
                Files.createDirectories(targetDirPath);
            }

            // Define the final path of the file
            Path destinationPath = targetDirPath.resolve(file.getFileName());

            // Atomically move the file (replaces file if it somehow already exists there)
            Files.move(file.getPhysicalFile().toPath(), destinationPath, StandardCopyOption.REPLACE_EXISTING);
            System.out.println("Moved: " + file.getFileName() + " -> " + subFolder + "/");

        } catch (IOException e) {
            System.err.println("Failed to move file " + file.getFileName() + ". Reason: " + e.getMessage());
        }
    }
}