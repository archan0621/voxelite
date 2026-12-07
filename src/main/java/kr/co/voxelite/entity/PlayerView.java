package kr.co.voxelite.entity;

import com.badlogic.gdx.math.Vector3;
import kr.co.voxelite.physics.PhysicsBody;

/** The body and viewpoint needed by clients and servers that host a player. */
public interface PlayerView {
    PhysicsBody getBody();

    Vector3 getEyePosition();
}
