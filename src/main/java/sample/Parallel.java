package sample;

import java.awt.image.BufferedImage;
import java.util.concurrent.ForkJoinPool;
import java.util.concurrent.RecursiveAction;

public class Parallel {

    static class MandelbrotTask extends RecursiveAction {
        private final BufferedImage img;
        private final int width, height, maxIter;
        private final int yStart, yEnd;

        MandelbrotTask(BufferedImage img, int width, int height, int maxIter, int yStart, int yEnd) {
            this.img = img;
            this.width = width;
            this.height = height;
            this.maxIter = maxIter;
            this.yStart = yStart;
            this.yEnd = yEnd;
        }

        @Override
        protected void compute() {
            if(yEnd - yStart < 50) {
                for (int y = yStart; y < yEnd; y++) {
                    for (int x = 0; x < width; x++) {
                        double[] result = Utils.mandelbrotPoint(x, y, width, height, maxIter);
                        double zx = result[0];
                        double zy = result[1];
                        int iter = (int) result[2];

                        img.setRGB(x, y, Utils.colorize(zx, zy, iter, maxIter).getRGB());
                    }
                }
            } else {
                int mid = (yStart + yEnd) / 2;
                MandelbrotTask top = new MandelbrotTask(img, width, height, maxIter, yStart, mid);
                MandelbrotTask bottom = new MandelbrotTask(img, width, height, maxIter, mid, yEnd);
                invokeAll(top, bottom);
            }
        }
    }
    public static BufferedImage render(int width, int height ) {
        int maxIter = 1000;
        BufferedImage image = new BufferedImage(width, height, BufferedImage.TYPE_INT_RGB);

        ForkJoinPool pool = ForkJoinPool.commonPool();
        pool.invoke(new MandelbrotTask(image, width, height, maxIter, 0, height));
        return image;
    }
}
