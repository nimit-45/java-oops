import java.io.IOException;

class FileProcessor {
    void process() throws IOException {
        System.out.println("Processing file.");
    }

    void process(String filename) throws IOException {
        System.out.println("Processing " + filename);
        process();
    }

    void process(String filename, String mode) throws IOException {
        System.out.println("Mode: " + mode);
        process(filename);
    }
}

class TextProcessor extends FileProcessor {
    @Override
    void process() {
        System.out.println("Text file processed.");
    }
}

class ImageProcessor extends FileProcessor {
    @Override
    void process() throws IOException {
        System.out.println("Image file processed.");
    }
}

public class S3Q09 {
    public static void main(String[] args) {
        FileProcessor[] processors = { new TextProcessor(), new ImageProcessor() };
        for (FileProcessor processor : processors) {
            try {
                processor.process("sample.dat", "normal");
            } catch (IOException e) {
                System.out.println("Could not process file: " + e.getMessage());
            }
        }
    }
}
