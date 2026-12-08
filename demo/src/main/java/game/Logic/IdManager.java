package game.Logic;

import java.util.Set;
import java.util.HashSet;

public class IdManager {
    private final Set<Integer> usedIds = new HashSet<>();
    private int currentId = 0;

    public int acquireId() {
        int nextId = generateNextId();
        return nextId;
    }

    public void releaseId(int i) {
        if (i < 0)
            throw new IllegalArgumentException("[ERROR] Could not release a negative id (" + i + ")");
        if (i < currentId) {
            currentId = i;
        }
        usedIds.remove(i);
    }

    private int generateNextId() {
        while (isUsed(currentId)) {
            currentId++;
        }
        int newId = currentId;
        usedIds.add(newId);
        currentId++;
        if (newId != Integer.MAX_VALUE && newId >= 0)
            return newId;
        else 
            throw new IllegalStateException("[ERROR] The Id must not surpass the integer overflow value and cannot be negative");
    }

    public boolean isFree(int i) {
        return !isUsed(i);
    }

    public boolean isUsed(int i) {
        return usedIds.contains(i);
    }
}