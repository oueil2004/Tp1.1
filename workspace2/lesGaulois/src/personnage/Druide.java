package personnage;

public class Druide {

	private String nom;
	private int force;
	private Chaudron chaudron = new Chaudron();

	public Druide(String nom, int force) {
		this.nom = nom;
		this.force = force;
	}

	public void fabriquerPotion(int quantite, int forcepotion) {
		chaudron.remplirChaudron(forcepotion, quantite);

		parler("j'ai concocté " + quantite + " doses de potion magique . elle a une force de " + forcepotion + ".");

	}

	public void booster(Gaulois gaulois) {		

		boolean contientPotion = chaudron.resterPotion();
		String nomGaulois = gaulois.getNom();

		if (contientPotion) {
			if (nomGaulois.equals("Obélix")) {
				parler("Non " + nomGaulois + "Non ! et tu le sais trés bien!");
			} else {
				int forcePotion = this.chaudron.prendreLouche();
				gaulois.boirePotion(forcePotion);
				parler("Tiens " + nomGaulois + "un peu de potion magique.");
			}
		} else {
			parler("Desolé " + nomGaulois + "il n'y a plus une seule goutte de potion.");
		}
	}

	public String getNom() {
		return nom;
	}

	public void parler(String texte) {

		System.out.println(prendreparole() + "\"" + texte + "\"");

	}


	public String prendreparole() {
		return "Le Druide " + this.nom;
	}

}
