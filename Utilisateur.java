import Exceptions.AgeInvalideException;

public class Utilisateur {
    private String id;
    protected String nom;
    protected int age;

    public Utilisateur(String id, String nom, int age) {
        if(age < 0){
            throw new AgeInvalideException("L'âge ne peut pas être négatif.");
        }
        if(age < 18){
            throw new AgeInvalideException("L'âge de l'utilisateur doit être supérieur ou égal à 18 ans.");
        }
        this.id = id;
        this.nom = nom;
        this.age = age;
    }
    public String getId() {
        return id;
    }
    public String getNom() {
        return nom;
    }
    public int getAge() {
        return age;
    }
    
    public String getType(){
        return "Utilisateur";
    }

    @Override
    public String toString() {
        return getType() + "{" +
                "id='" + id + '\'' +
                ", nom='" + nom + '\'' +
                ", age=" + age +
                '}';
    }
}
