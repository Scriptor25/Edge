package dev.scriptor.edge;

import dev.scriptor.engine.Cycle;
import dev.scriptor.engine.Engine;
import dev.scriptor.engine.component.Model;
import dev.scriptor.engine.component.Transform;
import dev.scriptor.engine.data.IUniform;
import org.jetbrains.annotations.NotNull;
import org.jetbrains.annotations.Nullable;

import static dev.scriptor.edge.Constant.*;

public class Cube extends Cycle {

    private float speed = 10.0f;

    public Cube(final @NotNull Engine engine, final @Nullable Cycle parent) {
        super(engine, parent);
    }

    public float getSpeed() {
        return speed;
    }

    public @NotNull Cube setSpeed(final float speed) {
        if (this.speed != speed) {
            this.speed = speed;

            getComponent(Model.class)
                    .getMaterial()
                    .ok(material -> material
                            .uniform(SPEED, IUniform.Uniform1f.class)
                            .set(speed));
        }

        return this;
    }

    @Override
    protected void onStart() {
        addComponent(Transform.class);

        addComponent(Model.class, RAINBOW_CUBE, CUBE)
                .getMaterial()
                .ok(material -> material
                        .uniform(SPEED, IUniform.Uniform1f.class)
                        .set(speed));
    }
}
