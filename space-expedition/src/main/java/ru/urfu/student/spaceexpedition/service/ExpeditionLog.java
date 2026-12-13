package ru.urfu.student.spaceexpedition.service;

import ru.urfu.student.spaceexpedition.exception.EmptyExpeditionLogException;
import ru.urfu.student.spaceexpedition.model.MissionAction;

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

    public MissionAction[] toArray() {
        return actions.toArray(MissionAction[]::new);
    }

    public int size() {
        return actions.size();
    }

    public MissionAction[] toSortedArray() throws EmptyExpeditionLogException {
        if (actions.isEmpty()) {
            throw new EmptyExpeditionLogException(
                    "Невозможно выполнить сортировку: журнал этапов экспедиции пуст."
            );
        }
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