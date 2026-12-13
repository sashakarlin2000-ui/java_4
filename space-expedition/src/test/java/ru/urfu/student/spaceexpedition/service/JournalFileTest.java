package ru.urfu.student.spaceexpedition.service;

import org.junit.jupiter.api.Test;
import org.junit.jupiter.api.io.TempDir;
import ru.urfu.student.spaceexpedition.model.*;

import java.io.IOException;
import java.nio.file.Files;
import java.nio.file.Path;

import static org.junit.jupiter.api.Assertions.*;

class JournalFileTest {
    @TempDir Path dir;

    @Test
    void restoresBothTypesInOriginalOrder() throws IOException {
        Path path = dir.resolve("expedition.json");
        JournalFile file = new JournalFile(path);
        ExpeditionLog log = file.load();
        assertEquals(0, log.size());
        PayloadSpec payload = new PayloadSpec("Зонд", 100, 2);
        log.addAction(new EngineBurn("Старт", payload, 5, 1.2));
        file.save(log);
        log.addAction(new GravityDrop("Спуск", payload, CelestialBody.MARS, 3.5));
        file.save(log);
        assertArrayEquals(log.toArray(), new JournalFile(path).load().toArray());
    }

    @Test
    void rejectsBrokenJournalWithoutChangingIt() throws IOException {
        Path path = dir.resolve("expedition.json");
        Files.writeString(path, "[{");
        assertThrows(IOException.class, () -> new JournalFile(path).load());
        assertEquals("[{", Files.readString(path));
    }
}
