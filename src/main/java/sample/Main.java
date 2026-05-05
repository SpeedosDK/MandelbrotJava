package sample;

import javax.imageio.ImageIO;
import java.awt.image.BufferedImage;
import java.io.File;
import java.sql.SQLOutput;

public class Main {
    public static void main(String[] args) throws Exception {
        boolean benchmark = false;
        boolean parallel = false;

        for (String arg : args) {
            if (arg.equals("--benchmark")) benchmark = true;
            if (arg.equals("--parallel")) parallel = true;
        }

        int offset = (benchmark ? 1 : 0) + (parallel ? 1 : 0);

        if(args.length != 2 + offset) {
            System.out.println("Usage: java -jar Mandelbrot.jar [--benchmark] [--parallel] <width> <height>");
            return;
        }

        int width = Integer.parseInt(args[offset]);
        int height = Integer.parseInt(args[offset + 1]);

        System.out.println((parallel ? "Parallel" : "Sequential") + " Mandelbrot " + width + "x" + height);

        BufferedImage img = parallel ? Parallel.render(width, height) : Sequential.render(width, height);

        if(!benchmark) {
            String filename = parallel ? "mandelbrot_parallel_" + width + "x" + height + ".png" : "mandelbrot_sequential_" + width + "x" + height + ".png";

            ImageIO.write(img, "png", new File(filename));
        }
    }
}