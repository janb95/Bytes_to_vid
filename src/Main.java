import java.io.File;
import java.awt.Desktop;
import java.awt.Color;
import java.awt.Font;
import java.awt.Graphics2D;
import java.awt.RenderingHints;
import java.awt.image.BufferedImage;
import java.io.File;
import java.io.IOException;
import javax.imageio.ImageIO;//TIP To <b>Run</b> code, press <shortcut actionId="Run"/> or
// click the <icon src="AllIcons.Actions.Execute"/> icon in the gutter.
public class Main {
    public static void main(String[] args) throws Exception {
        String[] bytes = {"10101011","10011010","11110000"};
        Byte_to_image converter = new Byte_to_image();
        new File("frames").mkdirs();
        for(int i = 0; i < bytes.length; i ++){
            String name = String.format("frames/frame_%04d.png", i);
            converter.create_image(name, bytes[i]);        }

    }
}