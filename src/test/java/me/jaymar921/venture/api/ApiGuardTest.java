package me.jaymar921.venture.api;

import org.junit.jupiter.api.Test;

import java.io.IOException;
import java.nio.charset.StandardCharsets;
import java.nio.file.Files;
import java.nio.file.Path;
import java.nio.file.Paths;
import java.util.ArrayList;
import java.util.List;
import java.util.stream.Stream;

import static org.junit.jupiter.api.Assertions.assertEquals;
import static org.junit.jupiter.api.Assertions.assertFalse;

/**
 * Keeps the API something other plugins can compile against: it names only itself, the JDK and
 * the Bukkit API, never the plugin, a server build or a library the plugin happens to use.
 */
class ApiGuardTest {

    private static final String[] FORBIDDEN = {"me.jaymar921.venture.company", "me.jaymar921.venture.ledger",
            "me.jaymar921.venture.market", "me.jaymar921.venture.corporate", "me.jaymar921.venture.integration",
            "me.jaymar921.venture.event.", "me.jaymar921.venture.VenturePlugin", "net.minecraft", "org.bukkit.craftbukkit",
            "io.papermc", "com.destroystokyo", "net.kyori", "net.milkbowl", "me.clip"};

    @Test
    void theApiNamesNothingButItselfTheJdkAndBukkit() throws IOException {
        Path root = Paths.get("src", "main", "java");
        List<String> found = new ArrayList<>();
        int files;
        try (Stream<Path> walk = Files.walk(root)) {
            List<Path> sources = new ArrayList<>();
            walk.filter(p -> p.toString().endsWith(".java")).forEach(sources::add);
            files = sources.size();
            for (Path source : sources) {
                String text = new String(Files.readAllBytes(source), StandardCharsets.UTF_8);
                for (String name : FORBIDDEN) if (text.contains(name)) found.add(source.getFileName() + " names " + name);
                if (text.indexOf('\u2014') >= 0) found.add(source.getFileName() + " has an em-dash");
            }
        }
        assertFalse(files < 10, "the API sources were not found");
        assertEquals(new ArrayList<String>(), found);
    }
}
