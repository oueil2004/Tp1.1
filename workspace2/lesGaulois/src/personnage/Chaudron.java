package personnage;

public class Chaudron {

	private int quatitePotion;
	private int forcePotion;
	
	public void remplirChaudron(int forcePotion,int quantite) {
		quatitePotion = quantite;
		this.forcePotion = forcePotion;
		
	}
	
	public boolean resterPotion() {
		
		return quatitePotion > 0;
	}
	
	public int prendreLouche() {
		if (quatitePotion < 1) {
			forcePotion = 0;			
		} else {
			quatitePotion--;
		}
		
		return forcePotion;
		
	}
}

