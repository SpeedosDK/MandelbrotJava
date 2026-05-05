package sample;

import java.awt.*;

public class Utils {
    public static double[] mandelbrotPoint(int x, int y, int width, int height, int maxIter) {
        double zx = 0;
        double zy = 0;
        double cX = (x - width / 2.0) * 4.0 / width;
        double cY = (y - height / 2.0) * 4.0 / width;
        int iter = 0;
        while (zx * zx + zy * zy < 4 && iter < maxIter) {
            double tmp = zx * zx - zy * zy + cX;
            zy = 2.0 * zx * zy + cY;
            zx = tmp;
            iter++;
        }
        return new double[]{zx, zy, iter};
    }

    public static Color colorize(double zx, double zy, int iter, int maxIter) {
        if (iter == maxIter) return Color.BLACK;

        double mag = zx * zx + zy * zy;
        double smooth = (mag > 1.0) ? iter + 1.0 - Math.log(Math.log(mag)) / Math.log(2) : iter;

        double t = smooth / maxIter;

        int r = (int) ((0.5 + 0.5 * Math.cos(6.28318 * t)) * 255);
        int g = (int) ((0.5 + 0.5 * Math.cos(6.28318 * t + 2.094)) * 255);
        int b = (int) ((0.5 + 0.5 * Math.cos(6.28318 * t + 4.189)) * 255);

        return new Color(r, g, b);
    }
}
