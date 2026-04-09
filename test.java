public class test {
        public static void main(String [] args ) {


                // Kullanıcı kendi denklemini oluşturuyor (Örn: x^2 - 4)
        String denklem = "x^3+4x^2-10";
        // Ve senin istediğin o sihirli kullanım!
        double sonuc1 = butterflyMath.bisection(denklem, 1, 2, 0.001);
        
        System.out.println("Bisection Sonucu: " + sonuc1);




        }


}