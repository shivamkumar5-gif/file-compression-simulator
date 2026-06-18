import java.util.Scanner;

class Compressor {

    // Compression using Run-Length Encoding (RLE)
    public String compress(String str) {
        if (str == null || str.length() == 0)
            return "";

        StringBuilder compressed = new StringBuilder();
        int count = 1;

        for (int i = 0; i < str.length() - 1; i++) {
            if (str.charAt(i) == str.charAt(i + 1)) {
                count++;
            } else {
                compressed.append(str.charAt(i)).append(count);
                count = 1;
            }
        }

        compressed.append(str.charAt(str.length() - 1)).append(count);
        return compressed.toString();
    }

    // Decompression
    public String decompress(String compressedStr) {
        StringBuilder decompressed = new StringBuilder();

        for (int i = 0; i < compressedStr.length(); i += 2) {
            char ch = compressedStr.charAt(i);
            int count = Character.getNumericValue(compressedStr.charAt(i + 1));

            for (int j = 0; j < count; j++) {
                decompressed.append(ch);
            }
        }

        return decompressed.toString();
    }
}

public class CompressionDemo {
    public static void main(String[] args) {

        Scanner sc = new Scanner(System.in);

        System.out.print("Enter String: ");
        String input = sc.nextLine();

        Compressor compressor = new Compressor();

        String compressed = compressor.compress(input);
        String decompressed = compressor.decompress(compressed);

        System.out.println("\nOriginal String: " + input);
        System.out.println("Compressed String: " + compressed);
        System.out.println("Decompressed String: " + decompressed);

        if (input.equals(decompressed)) {
            System.out.println("Decompression Successful!");
        } else {
            System.out.println("Error in Decompression!");
        }
    }
}