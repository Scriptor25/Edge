package dev.scriptor.engine.gl;

import dev.scriptor.engine.IDestructible;
import org.jetbrains.annotations.NotNull;

import static org.lwjgl.opengl.GL45.*;

public class GLVertexArray implements IDestructible {

    private final int handle;

    public GLVertexArray() {
        this.handle = glCreateVertexArrays();
    }

    public @NotNull GLVertexArray enable(final int index) {
        glEnableVertexArrayAttrib(handle, index);
        return this;
    }

    public @NotNull GLVertexArray binding(final int index, final int binding) {
        glVertexArrayAttribBinding(handle, index, binding);
        return this;
    }

    public @NotNull GLVertexArray format(
            final int index,
            final int size,
            final int type,
            final boolean normalized,
            final int offset
    ) {
        glVertexArrayAttribFormat(handle, index, size, type, normalized, offset);
        return this;
    }

    public @NotNull GLVertexArray attribute(
            final int index,
            final int binding,
            final int size,
            final int type,
            final boolean normalized,
            final int offset
    ) {
        return this
                .enable(index)
                .binding(index, binding)
                .format(index, size, type, normalized, offset);
    }

    public @NotNull GLVertexArray bind() {
        glBindVertexArray(handle);
        return this;
    }

    public @NotNull GLVertexArray vertexBuffer(
            final int binding,
            final @NotNull GLBuffer buffer,
            final long offset,
            final int stride
    ) {
        glVertexArrayVertexBuffer(handle, binding, buffer.getHandle(), offset, stride);
        return this;
    }

    public @NotNull GLVertexArray elementBuffer(final @NotNull GLBuffer buffer) {
        glVertexArrayElementBuffer(handle, buffer.getHandle());
        return this;
    }

    public void unbind() {
        glBindVertexArray(0);
    }

    @Override
    public void destroy() {
        glDeleteVertexArrays(handle);
    }
}
