package ru.urfu.student.spaceexpedition.service;

import com.fasterxml.jackson.databind.DeserializationFeature;
import com.fasterxml.jackson.databind.ObjectMapper;
import ru.urfu.student.spaceexpedition.model.MissionAction;

import java.io.IOException;
import java.nio.file.Files;
import java.nio.file.Path;
import java.nio.file.StandardCopyOption;

public class JournalFile {
    private final Path path;
    private final ObjectMapper mapper = new ObjectMapper()
            .enable(DeserializationFeature.FAIL_ON_TRAILING_TOKENS)
            .enable(DeserializationFeature.FAIL_ON_NULL_FOR_PRIMITIVES);

    public JournalFile(Path path) {
        this.path = path.toAbsolutePath();
    }

    public ExpeditionLog load() throws IOException {
        ExpeditionLog log = new ExpeditionLog();
        if (Files.notExists(path)) {
            return log;
        }
        MissionAction[] actions = mapper.readValue(path.toFile(), MissionAction[].class);
        if (actions == null) {
            throw new IOException("Ожидался массив этапов");
        }
        for (MissionAction action : actions) {
            if (action == null) {
                throw new IOException("Пустой этап в журнале");
            }
            log.addAction(action);
        }
        return log;
    }

    public void save(ExpeditionLog log) throws IOException {
        Path temp = Files.createTempFile(path.getParent(), "expedition-", ".tmp");
        try {
            mapper.writerWithDefaultPrettyPrinter().writeValue(temp.toFile(), log.toArray());
            Files.move(temp, path, StandardCopyOption.REPLACE_EXISTING, StandardCopyOption.ATOMIC_MOVE);
        } finally {
            Files.deleteIfExists(temp);
        }
    }
}
