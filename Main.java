import java.util.Scanner;
import Exceptions.AgeInvalideException;
import Exceptions.SoldeInsuffisantException;
import Exceptions.StationIntrouvableException;
import Exceptions.StationPleineException;
import Exceptions.UtilisateurDejaExistantException;
import Exceptions.VeloDejaExistantException;
import Exceptions.VeloIndisponibleException;
import Exceptions.VeloIntrouvableException;
import Velo.TypeFreinage;
import Velo.VeloClassique;
import Velo.VeloElectrique;
import Velo.VeloToutTerrain;

public class Main {
    public static void main(String[] args) {
        SystemeVelos systeme = new SystemeVelos();
        Scanner scanner = new Scanner(System.in);
        boolean actif = true;

        while (actif) {
            System.out.println("\n1. Ajouter station");
            System.out.println("2. Creer un utilisateur (Abonne / Administrateur)");
            System.out.println("3. Ajouter velo");
            System.out.println("4. Louer velo");
            System.out.println("5. Retourner velo");
            System.out.println("6. Supprimer station / velo / utilisateur");
            System.out.println("7. Afficher tout");
            System.out.println("0. Quitter");

            int choix = lireEntierMin(scanner, "Choix : ", 0);
            try {
                if (choix == 1) {
                    String id = lireTexte(scanner, "ID station : ");
                    String nom = lireTexte(scanner, "Nom : ");
                    String adresse = lireTexte(scanner, "Adresse : ");
                    int capacite = lireEntierMin(scanner, "Capacite (>= 1) : ", 1);
                    systeme.ajouterStation(new Station(id, nom, adresse, capacite));
                    System.out.println("Station ajoutee.");
                } else if (choix == 2) {
                    int role = lireRoleUtilisateur(scanner);
                    String id = lireTexte(scanner, "ID utilisateur : ");
                    String nom = lireTexte(scanner, "Nom : ");
                    int age = lireEntierMin(scanner, "Age (>= 1) : ", 1);

                    if (role == 1) {
                        if (age < 18) {
                            throw new AgeInvalideException("Age invalide (< 18) : " + age);
                        }
                        double solde = lireDoubleMin(scanner, "Solde (>= 0) : ", 0.0);
                        TypeAbonnement type = lireTypeAbonnement(scanner);
                        systeme.ajouterUtilisateur(new Abonne(id, nom, age, solde, type));
                        System.out.println("Abonne cree.");
                    } else {
                        String fonction = lireTexte(scanner, "Fonction : ");
                        systeme.ajouterUtilisateur(new Administrateur(id, nom, age, fonction));
                        System.out.println("Administrateur cree.");
                    }
                } else if (choix == 3) {
                    String idStation = lireTexte(scanner, "ID station : ");
                    String idVelo = lireTexte(scanner, "ID velo : ");
                    String marque = lireTexte(scanner, "Marque : ");
                    double tarif = lireDoubleMin(scanner, "Tarif horaire (> 0) : ", 0.01);
                    int type = lireChoixDans(scanner, "Type (1=Classique, 2=Electrique, 3=VTT) : ", 1, 3);

                    if (type == 1) {
                        TypeFreinage frein = lireTypeFreinage(scanner);
                        systeme.ajouterVelo(new VeloClassique(idVelo, marque, true, tarif, frein), idStation);
                    } else if (type == 2) {
                        int autonomie = lireEntierMin(scanner, "Autonomie (km >= 1) : ", 1);
                        systeme.ajouterVelo(new VeloElectrique(idVelo, marque, true, tarif, autonomie), idStation);
                    } else {
                    String roue = lireTexte(scanner, "Taille roue (ex: 26, 27.5, 29) : ");
                    systeme.ajouterVelo(new VeloToutTerrain(idVelo, marque, true, tarif, roue), idStation);
                    }
                    System.out.println("Velo ajoute.");
                } else if (choix == 4) {
                    String idAbonne = lireTexte(scanner, "ID abonne : ");
                    String idVelo = lireTexte(scanner, "ID velo : ");
                    systeme.louerVelo(idAbonne, idVelo);
                } else if (choix == 5) {
                    String idAbonne = lireTexte(scanner, "ID abonne : ");
                    String idVelo = lireTexte(scanner, "ID velo : ");
                    String idStation = lireTexte(scanner, "ID station : ");
                    systeme.retournerVelo(idAbonne, idVelo, idStation);
                } else if (choix == 6) {
                    int sousChoix = lireChoixDans(scanner, "1=Supprimer velo, 2=Supprimer utilisateur, 3=Supprimer station : ", 1, 3);
                    if (sousChoix == 1) {
                        String idVelo = lireTexte(scanner, "ID velo : ");
                        systeme.supprimerVelo(idVelo);
                        System.out.println("Velo supprime.");
                    } else if (sousChoix == 2) {
                        String idUser = lireTexte(scanner, "ID utilisateur : ");
                        systeme.supprimerUtilisateur(idUser);
                        System.out.println("Utilisateur supprime.");
                    } else {
                        String idStation = lireTexte(scanner, "ID station : ");
                        systeme.supprimerStation(idStation);
                        System.out.println("Station supprimee.");
                    }
                } else if (choix == 7) {
                    System.out.print(systeme.afficherStations());
                    System.out.print(systeme.afficherVelos());
                    System.out.print(systeme.afficherUtilisateurs());
                    System.out.print(systeme.afficherLocations());
                } else if (choix == 0) {
                    actif = false;
                } else {
                    System.out.println("Choix inconnu.");
                }
            } catch (UtilisateurDejaExistantException | VeloDejaExistantException | VeloIndisponibleException
                    | VeloIntrouvableException | StationPleineException | StationIntrouvableException
                    | SoldeInsuffisantException | AgeInvalideException e) {
                System.out.println("Erreur : " + e.getMessage());
            } catch (IllegalArgumentException | IllegalStateException e) {
                System.out.println("Erreur : " + e.getMessage());
            }
        }
        scanner.close();
    }

    private static int lireRoleUtilisateur(Scanner scanner) {
        return lireChoixDans(scanner, "Type utilisateur (1=Abonne, 2=Administrateur) : ", 1, 2);
    }

    private static TypeAbonnement lireTypeAbonnement(Scanner scanner) {
        int t = lireChoixDans(scanner, "Abonnement (1=Mensuel, 2=Annuel) : ", 1, 2);
        if (t == 2) {
            return TypeAbonnement.Annuel;
        }
        return TypeAbonnement.Mensuel;
    }

    private static TypeFreinage lireTypeFreinage(Scanner scanner) {
        int f = lireChoixDans(scanner, "Freinage (1=Disque, 2=Patins) : ", 1, 2);
        if (f == 2) {
            return TypeFreinage.Pneumatique;
        }
        return TypeFreinage.Disque;
    }

    private static String lireTexte(Scanner scanner, String prompt) {
        String valeur = "";
        while (valeur.trim().isEmpty()) {
            System.out.print(prompt);
            valeur = scanner.nextLine();
            if (valeur.trim().isEmpty()) {
                System.out.println("Champ obligatoire.");
            }
        }
        return valeur.trim();
    }

    private static int lireEntierMin(Scanner scanner, String prompt, int min) {
        int valeur = 0;
        boolean valide = false;
        while (!valide) {
            System.out.print(prompt);
            String ligne = scanner.nextLine().trim();
            try {
                valeur = Integer.parseInt(ligne);
                if (valeur >= min) {
                    valide = true;
                } else {
                    System.out.println("Valeur minimum : " + min);
                }
            } catch (NumberFormatException e) {
                System.out.println("Entier invalide.");
            }
        }
        return valeur;
    }

    private static int lireChoixDans(Scanner scanner, String prompt, int min, int max) {
        int valeur = 0;
        boolean valide = false;
        while (!valide) {
            System.out.print(prompt);
            String ligne = scanner.nextLine().trim();
            try {
                valeur = Integer.parseInt(ligne);
                if (valeur >= min && valeur <= max) {
                    valide = true;
                } else {
                    System.out.println("Choix entre " + min + " et " + max + ".");
                }
            } catch (NumberFormatException e) {
                System.out.println("Entier invalide.");
            }
        }
        return valeur;
    }

    private static double lireDoubleMin(Scanner scanner, String prompt, double min) {
        double valeur = 0.0;
        boolean valide = false;
        while (!valide) {
            System.out.print(prompt);
            String ligne = scanner.nextLine().trim();
            try {
                valeur = Double.parseDouble(ligne);
                if (valeur >= min) {
                    valide = true;
                } else {
                    System.out.println("Valeur minimum : " + min);
                }
            } catch (NumberFormatException e) {
                System.out.println("Nombre invalide.");
            }
        }
        return valeur;
    }
}