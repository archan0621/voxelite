package kr.co.voxelite.entity;

import com.badlogic.gdx.math.MathUtils;
import com.badlogic.gdx.math.Vector3;
import kr.co.voxelite.physics.AABB;

/** A movable body whose position is the center of its feet. */
public abstract class Entity {
    public static final float GRAVITY = -20f;
    public static final float JUMP_VELOCITY = 7f;
    public static final float TERMINAL_VELOCITY = -50f;

    private final Vector3 position;
    private final Vector3 velocity = new Vector3();
    private final AABB aabb;
    private boolean onGround = true;
    private boolean gravityEnabled = true;
    private float remainingPhysicsTime;

    protected Entity(Vector3 startPosition, float width, float height) {
        if (!Float.isFinite(width) || !Float.isFinite(height) || width <= 0 || height <= 0) {
            throw new IllegalArgumentException("Body width and height must be finite and positive");
        }
        position = new Vector3(startPosition);
        aabb = createCollisionBox(startPosition, width, height);
    }

    protected static AABB createCollisionBox(Vector3 feet, float width, float height) {
        return new AABB(new Vector3(feet.x, feet.y + height / 2f, feet.z),
            width / 2f, height / 2f, width / 2f);
    }

    public void setPosition(float x, float y, float z) {
        position.set(x, y, z);
        aabb.setCenter(x, y + aabb.getHalfHeight(), z);
    }

    public void setPosition(Vector3 position) {
        setPosition(position.x, position.y, position.z);
    }

    public Vector3 getPosition() { return position; }
    public Vector3 getVelocity() { return velocity; }
    public AABB getAABB() { return aabb; }
    public boolean isOnGround() { return onGround; }
    public boolean isGravityEnabled() { return gravityEnabled; }
    public void setOnGround(boolean onGround) { this.onGround = onGround; }
    protected void setGravityEnabled(boolean enabled) { gravityEnabled = enabled; }

    public boolean collidesWithBlock(Vector3 blockPosition) {
        return blockPosition != null && aabb.intersects(createBlockAABB(blockPosition));
    }

    /** Each body carries its own substep remainder between frames. */
    public float getRemainingPhysicsTime() { return remainingPhysicsTime; }
    public void setRemainingPhysicsTime(float seconds) { remainingPhysicsTime = seconds; }

    protected static AABB createBlockAABB(Vector3 blockPosition) {
        return new AABB(new Vector3(
            MathUtils.floor(blockPosition.x),
            MathUtils.floor(blockPosition.y),
            MathUtils.floor(blockPosition.z)
        ), 0.5f);
    }
}
