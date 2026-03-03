public class TazaCafe {

    private double r; // radio del fondo
    private double R; // radio de la boca
    private double h; // altura total

    public TazaCafe(double r, double R, double h) {
        this.r = r;
        this.R = R;
        this.h = h;
    }

    private double radioEnAltura(double x) {
        return r + (R - r) * x / h;
    }

    private double volumen(double x) {
        double rx = radioEnAltura(x);
        return (1.0 / 3.0) * Math.PI * x * (rx * rx + r * r + rx * r);
    }

    public double alturaParaMitad() {
        double mitad = volumen(h) / 2.0;

        double lo = 0.0, hi = h;
        for (int i = 0; i < 200; i++) {
            double mid = (lo + hi) / 2.0;
            if (volumen(mid) < mitad) {
                lo = mid;
            } else {
                hi = mid;
            }
        }

        return (lo + hi) / 2.0;
    }
}