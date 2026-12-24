package dev.scriptor.engine.data;

import dev.scriptor.engine.Box;
import dev.scriptor.engine.IDestructible;
import dev.scriptor.engine.Ref;
import dev.scriptor.engine.gl.GLBuffer;
import dev.scriptor.engine.gl.GLVertexArray;
import org.jetbrains.annotations.NotNull;
import org.joml.Vector2f;
import org.joml.Vector3f;
import org.joml.Vector3fc;
import org.joml.Vector4fc;

import java.nio.ByteBuffer;
import java.nio.ByteOrder;
import java.util.ArrayList;
import java.util.List;

import static org.lwjgl.opengl.GL11.*;
import static org.lwjgl.opengl.GL15.GL_STATIC_DRAW;
import static org.lwjgl.system.MemoryUtil.NULL;

public class Mesh implements IDestructible {

    public static @NotNull Ref<Mesh> get(final @NotNull String id) {
        return Ref.get(Mesh.class, id);
    }

    public static @NotNull Ref<Mesh> create(final @NotNull String id) {
        return Ref.create(Mesh.class, id, new Mesh());
    }

    private final @NotNull List<Vertex> vertices = new ArrayList<>();
    private final @NotNull List<Integer> indices = new ArrayList<>();

    private final @NotNull GLVertexArray vao = new GLVertexArray();
    private final @NotNull GLBuffer vbo = new GLBuffer();
    private final @NotNull GLBuffer ebo = new GLBuffer();

    private Mesh() {
        vao
                .attribute(0, 0, 3, GL_FLOAT, false, Vertex.OFFSET_POSITION)
                .attribute(1, 0, 2, GL_FLOAT, false, Vertex.OFFSET_TEXTURE)
                .attribute(2, 0, 3, GL_FLOAT, false, Vertex.OFFSET_NORMAL)
                .attribute(3, 0, 4, GL_FLOAT, false, Vertex.OFFSET_COLOR);
    }

    public @NotNull Box getBox() {
        final var min = new Vector3f(Float.POSITIVE_INFINITY, Float.POSITIVE_INFINITY, Float.POSITIVE_INFINITY);
        final var max = new Vector3f(Float.NEGATIVE_INFINITY, Float.NEGATIVE_INFINITY, Float.NEGATIVE_INFINITY);

        for (final var vertex : vertices) {
            final var position = vertex.position();

            min.set(
                    Math.min(min.x(), position.x()),
                    Math.min(min.y(), position.y()),
                    Math.min(min.z(), position.z())
            );
            max.set(
                    Math.max(max.x(), position.x()),
                    Math.max(max.y(), position.y()),
                    Math.max(max.z(), position.z())
            );
        }

        return new Box(min, max);
    }

    public void clear() {
        vertices.clear();
        indices.clear();
    }

    public void add(final @NotNull Vertex vertex) {
        vertices.add(vertex);
    }

    public void add(final @NotNull Vertex... vertices) {
        for (final var vertex : vertices)
            add(vertex);
    }

    public void add(final int index) {
        indices.add(index);
    }

    public void add(final int... indices) {
        for (final var index : indices)
            add(index);
    }

    public void addQuad(
            final @NotNull Vector3fc origin,
            final @NotNull Vector3fc edge0,
            final @NotNull Vector3fc edge1,
            final @NotNull Vector4fc color
    ) {
        final var first = vertices.size();

        final var ne0 = edge0.normalize(new Vector3f());
        final var ne1 = edge1.normalize(new Vector3f());
        final var normal = ne0.cross(ne1, new Vector3f());

        add(new Vertex(origin, new Vector2f(0, 0), normal, color));
        add(new Vertex(origin.add(edge0, new Vector3f()), new Vector2f(0, 1), normal, color));
        add(new Vertex(origin.add(edge0, new Vector3f()).add(edge1), new Vector2f(1, 1), normal, color));
        add(new Vertex(origin.add(edge1, new Vector3f()), new Vector2f(1, 0), normal, color));

        add(first, first + 1, first + 2, first + 2, first + 3, first);
    }

    public void apply() {
        final var vb = ByteBuffer
                .allocateDirect(Vertex.BYTES * vertices.size())
                .order(ByteOrder.nativeOrder());
        vertices.forEach(vertex -> vertex.get(vb));
        vb.flip();

        vbo.data(vb, GL_STATIC_DRAW);

        final var ib = ByteBuffer
                .allocateDirect(Integer.BYTES * indices.size())
                .order(ByteOrder.nativeOrder());
        indices.forEach(ib::putInt);
        ib.flip();

        ebo.data(ib, GL_STATIC_DRAW);

        vao
                .vertexBuffer(0, vbo, 0L, Vertex.BYTES)
                .elementBuffer(ebo);
    }

    public void draw() {
        vao.bind();

        glDrawElements(GL_TRIANGLES, indices.size(), GL_UNSIGNED_INT, NULL);

        vao.unbind();
    }

    @Override
    public void destroy() {
        vao.destroy();
        ebo.destroy();
        vbo.destroy();
    }
}
