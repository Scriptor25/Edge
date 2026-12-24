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

    public Cube(final @NotNull Engine engine, final @Nullable Cycle parent) {
        super(engine, parent);
    }

    @Override
    protected void onStart() {
        addComponent(Transform.class);

        addComponent(Model.class, RAINBOW_CUBE, CUBE)
                .getMaterial()
                .ok(material -> material
                        .uniform(SPEED, IUniform.Uniform1f.class)
                        .set(10.0f));
    }
}
