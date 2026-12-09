package il.ac.tau.cs.software1.inventory;

/*
 * A simple array-based Inventory (Question 6).
 */
public class NaiveInventory implements Inventory {

	private static final int INITIAL_CAPACITY = 100;
	private Collectible[] mCollectibles;
	private int mCount;

	public NaiveInventory() {
		mCollectibles = new Collectible[INITIAL_CAPACITY];
		mCount = 0;
	}

	@Override
	public void collect(Collectible collectible) {
		if (mCount >= mCollectibles.length) {
			// Resize the array if needed
			Collectible[] newArray = new Collectible[mCollectibles.length * 2];
			System.arraycopy(mCollectibles, 0, newArray, 0, mCollectibles.length);
			mCollectibles = newArray;
		}
		mCollectibles[mCount] = collectible;
		mCount++;
	}

	@Override
	public float getTotalWeight() {
		float totalWeight = 0.f;
		for (int i = 0; i < mCount; i++) {
			totalWeight += mCollectibles[i].getWeight();
		}
		return totalWeight;
	}

	@Override
	public int getCurrentCount() {
		return mCount;
	}

	// Returns the array of Collectibles that is stored in the field of this class
	public Collectible[] getCollArr() {
		return mCollectibles;
	}
}
