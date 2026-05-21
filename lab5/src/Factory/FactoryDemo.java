package Factory;

import java.util.HashMap;
import java.util.Map;
import java.util.function.Supplier;

interface Document { void print(); }
class PDFDocument implements Document { public void print() { System.out.println("Printing PDF file..."); } }
class WordDocument implements Document { public void print() { System.out.println("Printing Word file..."); } }

public class FactoryDemo {
    public static void main(String[] args) {
        System.out.println(">>> Functional Factory Pattern <<<");

        Map<String, Supplier<Document>> documentRegistry = new HashMap<>();
        documentRegistry.put("pdf", PDFDocument::new);
        documentRegistry.put("word", WordDocument::new);

        Document doc1 = documentRegistry.get("pdf").get();
        Document doc2 = documentRegistry.get("word").get();

        doc1.print();
        doc2.print();
    }
}
