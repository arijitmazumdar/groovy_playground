import java.util.zip.ZipEntry
import java.util.zip.ZipOutputStream
import java.io.FileOutputStream
import java.io.FileInputStream

// 1. Validate command-line arguments
if (args.length == 0) {
    println "Error: Please provide a file name as an argument."
    println "Usage: groovy zipFile.groovy <file-to-zip>"
    System.exit(1)
}

def inputFileName = args[0]
def inputFile = new File(inputFileName)

// 2. Check if the input file exists and is a file
if (!inputFile.exists() || !inputFile.isFile()) {
    println "Error: File not found or is not a regular file -> '${inputFileName}'"
    System.exit(1)
}

// 3. Define the output zip file name (e.g., "myDocument.txt" -> "myDocument.txt.zip")
def zipFileName = "${inputFile.name}.zip"

println "Zipping '${inputFileName}' into '${zipFileName}'..."

// 4. Perform the zipping operation
try {
    // Use FileOutputStream for the output zip file
    new FileOutputStream(zipFileName).withStream { fos ->
        // Wrap it with ZipOutputStream to write zip data
        new ZipOutputStream(fos).withStream { zos ->
            // Create a new entry in the zip file
            def entry = new ZipEntry(inputFile.name)
            zos.putNextEntry(entry)

            // Read the input file and write its content to the zip stream
            // The '<<' operator is a Groovy shortcut for writing a stream
            zos << inputFile.newInputStream()

            // Close the current zip entry
            zos.closeEntry()
        }
    }
    println "Successfully created '${zipFileName}'"
} catch (IOException e) {
    println "An error occurred during the zipping process: ${e.message}"
    System.exit(1)
}
