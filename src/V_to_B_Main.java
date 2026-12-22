import java.io.File;



public class V_to_B_Main {
    public static void main(String[] args) throws Exception {
        // creates file named decoded to save decoded bytes

        new File("decoded").mkdirs();

        vid_to_bytes decoder = new vid_to_bytes();
        System.out.println(decoder.vid_to_bytes("output.mp4"));

    }
}