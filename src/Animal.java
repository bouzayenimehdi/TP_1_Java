public class Animal {
    private String nom;
    private  int age;
    private double poids;
    private String espece;

    public Animal(String nom,int age,double poids){
        this.nom=nom;
        this.age=age;
        this.poids=poids;

    }
    public Animal(String nom,int age,double poids,String espece){
        this.nom=nom;
        this.age=age;
        this.poids=poids;
        this.espece=espece;
    }

    public String getNom() {
        return nom;
    }

    public void setNom(String nom) {
        if (nom!=null && nom.isEmpty()){
            this.nom=nom;
        }
    }

    public void afficherInfos(){
        System.out.println("Animal : " + nom+ " | Age : "+age+ " | Poids : "+poids+ " Kg "+ " | espece : "+espece);
    }

}
//private :
