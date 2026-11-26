import java.util.Scanner;
import java.util.ArrayList;

public class TechStore {

    static ArrayList<Integer> id = new ArrayList<Integer>();
    static ArrayList<String> Reference = new ArrayList<String>();
    static ArrayList<String> Nom = new ArrayList<String>();
    static ArrayList<Double> Prix = new ArrayList<Double>();

    static String genererReference(String Nom, int id) {
        String Reference = "";

        for (int i = 0; i < Nom.length(); i = i + 5) {
            if (Nom.charAt(i) != ' ') {
                Reference = Reference + Nom.charAt(i);
            }
        }

        return Reference + id;
    }

    static void ajouterArticle(String nomp, double prixp) {
        id.add(id.size());
        Nom.add(nomp);
        Reference.add(genererReference(nomp, id.size()-1));
        Prix.add(prixp);
        

    }
    static void modifierArticle(String mref,double nprix) {
        int i=0;
        while(!Reference.get(i).equals(mref)    ){
            i++;
        }
        Prix.set( i,nprix ) ;
    }
    static void affichagecroissant(double[] tab, int n){
        for (int i = 0; i < n - 1; i++) {
            for (int j = 0; j < n - i - 1; j++) {
                if (tab[j] > tab[j + 1]) {

                    double temp = tab[j];
                    tab[j] = tab[j + 1];
                    tab[j + 1] = temp;
                }
            }
        }

        for (int i = 0; i < n; i++) {
            System.out.println(tab[i]);
        }
    }
    
    static void affichagedecroissant(double[] tab, int n) {

        for (int i = 0; i < n - 1; i++) {
            for (int j = 0; j < n - i - 1; j++) {
                if (tab[j] < tab[j + 1]) {

                    double temp = tab[j];
                    tab[j] = tab[j + 1];
                    tab[j + 1] = temp;
                }
            }
        }

        for (int i = 0; i < n; i++) {
            System.out.println(tab[i]);
        }
    }
    static void SupprimerArticle(String ref){
        for (int i = 0; i < Reference.size(); i++) {
            if (Reference.get(i)==ref) {
                Reference.remove(i);
                Prix.remove(i);
                Nom.remove(i);
                id.remove(i);
                System.out.println("suppression avec succes");
            }
            
        }
        

    }
    public static void main(String[] args) {

        Scanner sc = new Scanner(System.in);

        id.add(0);
        id.add(1);
        id.add(2);
        id.add(3);
        id.add(4);

        Nom.add("PC Portable Dell Vostro 3500");
        Nom.add("Écouteur JBL T125BT");
        Nom.add("Smartphone INFINIX Hot 100");
        Nom.add("Micro Casque 588 Filaire");
        Nom.add("Smartphone NOKIA C1");

        Reference.add(genererReference(Nom.get(0), id.get(0)));
        Reference.add(genererReference(Nom.get(1), id.get(1)));
        Reference.add(genererReference(Nom.get(2), id.get(2)));
        Reference.add(genererReference(Nom.get(3), id.get(3)));
        Reference.add(genererReference(Nom.get(4), id.get(4)));

        Prix.add(1999.0);
        Prix.add(129.0);
        Prix.add(439.0);
        Prix.add(9.900);
        Prix.add(185.0);
        System.out.println("client 1 , gerant 0");
        int choix = sc.nextInt();

        while (choix != 1 && choix != 0) {
            System.out.println("Cette action n’est pas autorisée");
            choix = sc.nextInt();
        }

        if (choix == 0) {

            System.out.println("0 : Ajouter un article");
            System.out.println("1 : Modifier un article");
            System.out.println("2 : Consulter les articles");
            System.out.println("3 : Supprimer un article");

            int Dchoix = sc.nextInt();

            while (Dchoix != 0 && Dchoix != 1 && Dchoix != 2 && Dchoix != 3) {
                System.out.println("Cette action n’est pas autorisée");
                Dchoix = sc.nextInt();
            }

            if (Dchoix == 0) {
                sc.nextLine();
                System.out.println("Ajouter nomp");
                String nomp = sc.nextLine();
                System.out.println("Ajouter prixp");
                double prixp = sc.nextDouble();

                ajouterArticle(nomp, prixp);
                System.out.println("ajout avec succes");
            }
            else if(Dchoix == 1){
                sc.nextLine();
                System.out.println("Ajouter reference");
                String mref = sc.nextLine();
                System.out.println("Ajouter nouveau prix");
                double nprix = sc.nextDouble();
                
                modifierArticle(mref,nprix);
                System.out.println("Modification avec succes");
            }
            else if (Dchoix == 2) {

                int n = Prix.size();
                double[] tab = new double[n];

                for (int i = 0; i < n; i++) {
                    tab[i] = Prix.get(i);
                }

                System.out.println("0 : Affichage croissant");
                System.out.println("1 : Affichage decroissant");

                int choice = sc.nextInt();

                if (choice == 0) {
                    affichagecroissant(tab, n);
                }
                else if (choice == 1) {
                    affichagedecroissant(tab, n);
                }
            }
            else if (Dchoix==3) {
                sc.nextLine();
                System.out.println("donner une reference");
                String ref=sc.nextLine();
                SupprimerArticle(ref);


                
            }

        }else {
                System.out.println("Bonjour cher/chère client(e)");
            }
            sc.close();
        }
}

//2eme methode avec "switch"//
/*if (choix == 0) {

    System.out.println("0 : Ajouter un article");
    System.out.println("1 : Modifier un article");
    System.out.println("2 : Consulter les articles");
    System.out.println("3 : Supprimer un article");

    int Dchoix = sc.nextInt();
    while (Dchoix != 0 && Dchoix != 1 && Dchoix != 2 && Dchoix != 3) {
        System.out.println("Cette action n’est pas autorisée");
        Dchoix = sc.nextInt();
    }
    switch (Dchoix) {

        case 0:
            sc.nextLine();

            System.out.println("Ajouter nomp");
            String nomp = sc.nextLine();

            System.out.println("Ajouter prixp");
            double prixp = sc.nextDouble();

            ajouterArticle(nomp, prixp);

            System.out.println("Ajout avec succes");
            break;

        case 1:
            sc.nextLine();

            System.out.println("Ajouter reference");
            String mref = sc.nextLine();

            System.out.println("Ajouter nouveau prix");
            double nprix = sc.nextDouble();

            modifierArticle(mref, nprix);

            System.out.println("Modification avec succes");
            break;

        case 2:

            int n = Prix.size();
            double[] tab = new double[n];

            for (int i = 0; i < n; i++) {
                tab[i] = Prix.get(i);
            }

            System.out.println("0 : Affichage croissant");
            System.out.println("1 : Affichage decroissant");

            int choixTri = sc.nextInt();

            switch (choixTri) {

                case 0:
                    affichagecroissant(tab, n);
                    break;

                case 1:
                    affichagedecroissant(tab, n);
                    break;

                default:
                    System.out.println("Choix invalide");
            }

            break;

        case 3:
            sc.nextLine();
            System.out.println("donner une reference");
            String ref=sc.nextLine();
            SupprimerArticle(ref);

        default:
            System.out.println("Cette action n’est pas autorisée");
    }

} else {
    System.out.println("Bonjour cher/chère client(e)");
} */