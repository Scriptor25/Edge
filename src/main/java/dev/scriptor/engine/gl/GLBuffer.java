package dev.scriptor.engine.gl;

import dev.scriptor.engine.IDestructible;
import org.jetbrains.annotations.NotNull;

import java.nio.ByteBuffer;

import static org.lwjgl.opengl.GL15.glDeleteBuffers;
import static org.lwjgl.opengl.GL45.glCreateBuffers;
import static org.lwjgl.opengl.GL45.glNamedBufferData;

public class GLBuffer implements IDestructible {

    private final int handle;

    public GLBuffer() {
        this.handle = glCreateBuffers();
    }

    public int getHandle() {
        return handle;
    }

    public @NotNull GLBuffer data(final @NotNull ByteBuffer data, final int usage) {
        glNamedBufferData(handle, data, usage);
        return this;
    }

    @Override
    public void destroy() {
        glDeleteBuffers(handle);
    }
}
