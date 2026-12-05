
import java.io.IOException;

class FileProcessor {

    public void process() throws IOException {
        System.out.println("Processing file...");
    }

    // Overloaded method 1
    public void process(String filename) throws IOException {
        System.out.println("Processing: " + filename);
    }

    // Overloaded method 2
    public void process(String filename, String mode) throws IOException {
        System.out.println("Processing: " + filename);
        System.out.println("Mode: " + mode);
    }
}

class TextProcessor extends FileProcessor {

    @Override
    public void process() throws IOException {
        System.out.println("Processing Text File...");
    }
}

class ImageProcessor extends FileProcessor {

    @Override
    public void process() throws IOException {
        System.out.println("Processing Image File...");
    }
}

void main() {

    FileProcessor f1 = new TextProcessor();
    FileProcessor f2 = new ImageProcessor();

    try {
        f1.process();
        f2.process();

        f1.process("document.txt");
        f2.process("photo.png", "High Quality");

    } catch (IOException e) {
        System.out.println("Exception: " + e.getMessage());
    }
}
