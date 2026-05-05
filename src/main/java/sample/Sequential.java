package sample;

import java.awt.image.BufferedImage;

public class Sequential {

    public static BufferedImage render(int width, int height) {
        int maxIter = 1000;
        BufferedImage image = new BufferedImage(width, height, BufferedImage.TYPE_INT_RGB);

        for (int y = 0; y < height; y++) {
            for (int x = 0; x < width; x++) {

                double[] result = Utils.mandelbrotPoint(x, y, width, height, maxIter);
                double zx = result[0];
                double zy = result[1];
                int iter = (int) result[2];

                image.setRGB(x, y, Utils.colorize(zx, zy, iter, maxIter).getRGB());
            }
        }
        return image;
    }
}
