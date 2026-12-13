package practise6;

import java.util.ArrayList;
import java.util.Arrays;
import java.util.Iterator;
import java.util.List;
import java.util.NoSuchElementException;
import java.util.Objects;

public class ExpeditionLog implements Iterable<MissionAction> {

    private final List<MissionAction> actions = new ArrayList<>();

    public void addAction(MissionAction action) {
        actions.add(Objects.requireNonNull(action, "Этап не может быть null"));
    }

    public int size() {
        return actions.size();
    }

    public MissionAction[] toSortedArray() {
        MissionAction[] arr = actions.toArray(new MissionAction[0]);
        Arrays.sort(arr);
        return arr;
    }

    @Override
    public Iterator<MissionAction> iterator() {
        return new Iterator<>() {
            private int index = 0;

            @Override
            public boolean hasNext() {
                return index < actions.size();
            }

            @Override
            public MissionAction next() {
                if (!hasNext()) {
                    throw new NoSuchElementException();
                }
                return actions.get(index++);
            }
        };
    }
}