public class butterflyMath {

    // Kullanıcı 'new ButterflyMath()' diyemesin diye kapatıyoruz (sadece statik kullanılacak)
    private butterflyMath() {}

    // Bisection için ana kapı
    public static double bisection(String f, double a, double b, double tol) {
        // İşi asıl yapacak olan BisectionSolver dosyasına paslıyoruz
        return flyBisection.solve(f, a, b, tol); 
    }

    /* Fixed Point için ana kapı
    public static double fixedpoint(MathFunction f, double p0, double tol) {
        // İşi FixedPointSolver dosyasına paslıyoruz
        return FixedPointSolver.solve(f, p0, tol);*/
    
}