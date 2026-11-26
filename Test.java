public class Test{
    public static void main(String[] args){
        Adresse a1=new Adresse("Monastir" , 5000 );
        Adresse a2=new Adresse("Ben arous" , 1133 );
        System.out.println(a1);
        System.out.println(a2);
        a2.setCodePostal(1145);
        System.out.println(a2);
        Personne p1 = new Personne("01111111" , "Kbayer" ,"Jasser", "Jendouba" , 8160);
        Personne p2 = new Personne("02222222" , "Smida" ,"Ghayth", a1);
        System.out.println(p1);
        System.out.println(p2);
        Adresse a3=p1.getAdresse();
        String nomp1=p1.getNom();
        p1.setNom(p2.getNom());
        p1.setAdresse(a1);
        p2.setNom(nomp1);
        p2.setAdresse(a3);
        System.out.println(p1);
        System.out.println(p2);

        a3=p1.getAdresse();
        nomp1=p1.getNom();
        p1.setNom(p2.getNom());
        p1.setAdresse(p2.getAdresse());
        p2.setNom(nomp1);
        p2.setAdresse(a3);
        System.out.println(p1);
        System.out.println(p2);



    }
}