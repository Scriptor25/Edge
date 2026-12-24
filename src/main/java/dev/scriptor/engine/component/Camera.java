package dev.scriptor.engine.component;

import dev.scriptor.engine.Cycle;
import org.jetbrains.annotations.NotNull;
import org.joml.Math;
import org.joml.Matrix4f;
import org.joml.Matrix4fc;

public class Camera extends Component {

    private float near = 0.3f;
    private float far = 100.0f;
    private boolean orthographic = false;
    private float viewY = 1.0f;
    private float fovY = 90.0f;
    private float aspect = 1.0f;

    private boolean dirty = true;
    private final Matrix4f matrix = new Matrix4f();

    public Camera(final @NotNull Cycle cycle) {
        super(cycle);
    }

    public float getNear() {
        return near;
    }

    public float getFar() {
        return far;
    }

    public boolean isOrthographic() {
        return orthographic;
    }

    public float getViewY() {
        return viewY;
    }

    public float getFovY() {
        return fovY;
    }

    public float getAspect() {
        return aspect;
    }

    public @NotNull Camera setNear(final float near) {
        this.dirty = true;
        this.near = near;
        return this;
    }

    public @NotNull Camera setFar(final float far) {
        this.dirty = true;
        this.far = far;
        return this;
    }

    public @NotNull Camera setOrthographic(final boolean orthographic) {
        this.dirty = true;
        this.orthographic = orthographic;
        return this;
    }

    public @NotNull Camera setViewY(final float viewy) {
        this.dirty = true;
        this.viewY = viewy;
        return this;
    }

    public @NotNull Camera setFovY(final float fovy) {
        this.dirty = true;
        this.fovY = fovy;
        return this;
    }

    public @NotNull Camera setAspect(final float aspect) {
        this.dirty = true;
        this.aspect = aspect;
        return this;
    }

    public @NotNull Matrix4fc getMatrix() {
        if (!dirty)
            return matrix;

        dirty = false;

        if (orthographic)
            matrix.setOrthoLH(-aspect * viewY, aspect * viewY, -viewY, viewY, near, far);
        else
            matrix.setPerspectiveLH(Math.toRadians(fovY), aspect, near, far);

        return matrix;
    }
}
