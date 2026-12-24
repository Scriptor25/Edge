package dev.scriptor.engine;

import org.jetbrains.annotations.NotNull;
import org.joml.Vector3f;
import org.joml.Vector3fc;

public record Box(@NotNull Vector3fc min, @NotNull Vector3fc max) {

    public static final @NotNull Box EMPTY = new Box(
            new Vector3f(Float.POSITIVE_INFINITY, Float.POSITIVE_INFINITY, Float.POSITIVE_INFINITY),
            new Vector3f(Float.NEGATIVE_INFINITY, Float.NEGATIVE_INFINITY, Float.NEGATIVE_INFINITY)
    );

    public @NotNull Vector3fc getCenter() {
        return new Vector3f()
                .add(max)
                .sub(min)
                .mul(0.5f)
                .add(min);
    }

    public float getInnerRadius() {
        final var dx = max.x() - min.x();
        final var dy = max.y() - min.y();
        final var dz = max.z() - min.z();

        return Math.min(dx, Math.min(dy, dz)) * 0.5f;
    }

    public float getOuterRadius() {
        final var dx = max.x() - min.x();
        final var dy = max.y() - min.y();
        final var dz = max.z() - min.z();

        return Math.max(dx, Math.max(dy, dz)) * 0.5f;
    }
}
