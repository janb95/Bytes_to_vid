import java.io.File;
import javax.swing.ImageIcon;
    import javax.swing.JFrame;
    import javax.swing.JLabel;
    import java.awt.Desktop;
    import java.awt.Color;
    import java.awt.Font;
    import java.awt.Graphics2D;
    import java.awt.RenderingHints;
    import java.awt.image.BufferedImage;
    import java.io.File;
    import java.io.IOException;
    import javax.imageio.ImageIO;
    public class Byte_to_image {
        String str;
        String data;
        int width = 1920;
        int height = 1080;

        public void create_image(String fileName, String byteData) throws IOException {
        data = byteData;
        str = fileName;
        // 1. Create a blank image
        BufferedImage image = new BufferedImage(width, height, BufferedImage.TYPE_INT_RGB);

        // 2. Get a drawing tool for it
        Graphics2D g = image.createGraphics();
        g.setRenderingHint(RenderingHints.KEY_ANTIALIASING,RenderingHints.VALUE_ANTIALIAS_ON);

        g.setColor(Color.WHITE);
            g.fillRect(0, 0, width, height);
        for(int i = 0; i < 8; i ++){
            if(data.charAt(i) == '0'){
                System.out.println("WHITE");
                g.setColor(Color.WHITE);
                g.fillRect(i * 240, 0, 240, height);
            }
            else {
                System.out.println("BLACK");
                g.setColor(Color.BLACK);
                g.fillRect(i * 240, 0, 240, height);
            }
        }
        g.dispose();
        // 4. Save
            ImageIO.write(image, "png", new File(fileName));


    }
    }
