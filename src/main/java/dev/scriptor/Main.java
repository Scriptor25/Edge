package dev.scriptor;

import dev.scriptor.edge.Game;
import dev.scriptor.engine.Engine;
import org.jetbrains.annotations.NotNull;

public class Main {

    static void main(final @NotNull String @NotNull [] args) {
        final var engine = new Engine("Edge", 800, 600);
        engine.addCycle("edge", Game.class, null);
        engine.start();
        engine.destroy();
    }

    private Main() {
    }
}
