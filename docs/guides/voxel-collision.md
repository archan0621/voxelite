# Minecraft-style voxel collision detection

Voxelite models a body with an axis-aligned bounding box centered above its feet. Its physics uses fixed substeps and resolves movement along Y, X and Z. Set body positions through the entity setter so the box moves with the feet.

Before integrating your own controls, test landing, jumping into a ceiling, sliding along a wall, walking off a ledge and moving through blocks marked non-solid. In the current core, `canWalkOneBlock` and `canClimbOneBlock` query footing and clearance without moving an entity. Call `updatePhysics(delta)` to advance player physics when your own loop owns it. [PhysicsSystem](https://github.com/archan0621/voxelite/blob/v0.1.0/src/main/java/kr/co/voxelite/physics/PhysicsSystem.java)
