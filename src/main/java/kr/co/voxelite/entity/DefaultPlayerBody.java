package kr.co.voxelite.entity;

import com.badlogic.gdx.math.Vector3;
import kr.co.voxelite.physics.AABB;
import kr.co.voxelite.physics.PhysicsBody;

public class DefaultPlayerBody extends PhysicsBody implements PlayerView {
    public static final float WIDTH = 0.6f;
    public static final float HEIGHT = 1.8f;
    public static final float EYE_HEIGHT = 1.62f;
    private final float eyeHeight;

    public DefaultPlayerBody(Vector3 startPosition) {
        this(startPosition, WIDTH, HEIGHT, EYE_HEIGHT);
    }

    protected DefaultPlayerBody(Vector3 startPosition, float width, float height, float eyeHeight) {
        super(startPosition, width, height);
        this.eyeHeight = eyeHeight;
    }

    @Override
    public PhysicsBody getBody() {
        return this;
    }

    @Override
    public Vector3 getEyePosition() {
        Vector3 feet = getPosition();
        return new Vector3(feet.x, feet.y + eyeHeight, feet.z);
    }

    /** Collision box for a default Voxelite player. */
    public static AABB createCollisionAABB(Vector3 playerPosition) {
        return createCollisionBox(playerPosition, WIDTH, HEIGHT);
    }

    public static boolean collidesWithBlockAt(Vector3 playerPosition, Vector3 blockPosition) {
        return playerPosition != null
            && blockPosition != null
            && createCollisionAABB(playerPosition).intersects(createBlockAABB(blockPosition));
    }
}
