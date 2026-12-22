import java.awt.Color;
import java.awt.image.BufferedImage;
import java.io.File;
import java.io.IOException;
import java.util.ArrayList;
import java.util.List;
import org.jcodec.api.FrameGrab;
import org.jcodec.api.JCodecException;
import org.jcodec.common.io.NIOUtils;
import org.jcodec.common.model.Picture;
import org.jcodec.scale.AWTUtil;

/**
 * Decodes a video back into the bytes it was made from.
 * Each frame holds one byte, drawn as 8 vertical stripes:
 * a white stripe is a 0 and a black stripe is a 1.
 */
public class vid_to_bytes {
    String fileName;

    /**
     * Reads every frame of a video and converts each one to a string of 8 bits.
     *
     * @param name path of the video, or "" to use output.mp4
     * @return one 8-character bit string per frame, in the order they were read
     * @throws IOException     if the file can't be opened or read
     * @throws JCodecException if JCodec can't read the video format
     */
    public List<String> vid_to_bytes(String name) throws IOException, JCodecException {
        List<String> bytesList = new ArrayList<>();

        // Use the default video if no name was given
        fileName = name;
        if(fileName.equals("")){
            fileName = "output.mp4";
        }

        // Open the video so frames can be read one at a time
        FrameGrab grab = FrameGrab.createFrameGrab(NIOUtils.readableChannel(new File(fileName)));
        Picture picture;

        // getNativeFrame() moves to the next frame and returns null at the end
        while ((picture = grab.getNativeFrame()) != null) {
            StringBuilder sb = new StringBuilder("");

            // Convert to a BufferedImage so pixels can be read as RGB
            BufferedImage image = AWTUtil.toBufferedImage(picture);

            // Read one pixel from each of the 8 stripes
            for (int i = 0; i < 8; i++) {
                // Stripes are 240 px wide, so this is 5 px in from the stripe's left edge
                Color c = new Color(image.getRGB((i * 240) + 5, 50));
                int red = c.getRed();       // each is 0 to 255
                int green = c.getGreen();
                int blue = c.getBlue();

                // Compression shifts colors slightly, so check whether the pixel
                // is closer to white or black instead of looking for an exact match
                boolean isWhite = (red + green + blue) / 3 > 127;
                if(isWhite){
                    sb.append("0");
                }
                else{
                    sb.append("1");
                }
            }

            // Save this frame's 8 bits
            String result = sb.toString();
            bytesList.add(result);
        }
        return bytesList;

    }
}