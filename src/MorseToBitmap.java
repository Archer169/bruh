import java.io.FileOutputStream;
import java.io.IOException;
import java.util.ArrayList;
import java.util.List;

public class MorseToBitmap {
    public static void main(String[] args) throws IOException {
        String morse = ".... . .-.. .-.. --- / .... ..- -- .- -. .-.-.-"; // Morse input

        // === Color mapping (RGB) ===
        int[][] palette = new int[256][3];
        palette['.'] = new int[]{255, 255, 255}; // white
        palette['-'] = new int[]{0, 0, 0};       // black
        palette[' '] = new int[]{255, 255, 0};   // yellow (new letter)
        palette['/'] = new int[]{0, 0, 255};     // blue (new word)

        // === Convert Morse to color list ===
        List<int[]> pixels = new ArrayList<>();
        for (char c : morse.toCharArray()) {
            if (palette[c] != null)
                pixels.add(palette[c]);
        }

        int total = pixels.size();

        // === Determine square size ===
        int size = (int) Math.ceil(Math.sqrt(total));

        // === BMP setup ===
        int rowSize = (size * 3 + 3) & ~3; // padded to multiple of 4 bytes
        int fileSize = 54 + rowSize * size;

        try (FileOutputStream out = new FileOutputStream("morse_square.bmp")) {
            // ==== BMP Header (14 bytes) ====
            out.write(new byte[]{
                    'B', 'M',
                    (byte) fileSize, (byte) (fileSize >> 8),
                    (byte) (fileSize >> 16), (byte) (fileSize >> 24),
                    0, 0, 0, 0,
                    54, 0, 0, 0
            });

            // ==== DIB Header (40 bytes) ====
            out.write(new byte[]{
                    40, 0, 0, 0,
                    (byte) size, (byte) (size >> 8), (byte) (size >> 16), (byte) (size >> 24),
                    (byte) size, (byte) (size >> 8), (byte) (size >> 16), (byte) (size >> 24),
                    1, 0,
                    24, 0,
                    0, 0, 0, 0,
                    0, 0, 0, 0,
                    0x13, 0x0B, 0, 0,
                    0x13, 0x0B, 0, 0,
                    0, 0, 0, 0,
                    0, 0, 0, 0
            });

            // ==== Pixel Data ====
            int pixelIndex = 0;
            for (int y = 0; y < size; y++) {
                for (int x = 0; x < size; x++) {
                    int[] rgb;
                    if (pixelIndex < total)
                        rgb = pixels.get(pixelIndex++);
                    else
                        rgb = new int[]{0, 0, 0}; // fill empty space with black

                    // BMP uses BGR order
                    out.write(rgb[2]); // Blue
                    out.write(rgb[1]); // Green
                    out.write(rgb[0]); // Red
                }

                // Row padding to multiple of 4 bytes
                for (int i = size * 3; i < rowSize; i++) out.write(0);
            }
        }

        System.out.println("morse_square.bmp created (" + size + "x" + size + ")");
    }
}
