package net.lawliet.dw.pathfinder;

import net.minecraft.world.level.pathfinder.Node;
import net.minecraft.world.level.pathfinder.WalkNodeEvaluator;
import net.minecraft.world.phys.AABB;
import org.jspecify.annotations.Nullable;

public class BigEntityWalkNodeEvaluator extends WalkNodeEvaluator {
    @Override
    protected boolean isNeighborValid(@Nullable Node neighbor, Node current) {
        if (neighbor == null) {
            return super.isNeighborValid(null, current);
        }
        AABB box = this.mob.getDimensions(this.mob.getPose()).makeBoundingBox(neighbor.x + 0.5, neighbor.y, neighbor.z + 0.5).inflate(0.1);
        return super.isNeighborValid(neighbor, current) && this.mob.level().noCollision(this.mob, box);
    }

    @Override
    protected boolean isDiagonalValid(Node pos, @Nullable Node ew, @Nullable Node ns) {
//        if (ns != null && ew != null && ns.y <= pos.y && ew.y <= pos.y) {
//            return super.isDiagonalValid(pos, null, null);
//        }
        AABB box = this.mob.getDimensions(this.mob.getPose()).makeBoundingBox(pos.x + 0.5, pos.y, pos.z + 0.5).inflate(0.1, 0, 0.1);
        return super.isDiagonalValid(pos, ew, ns) && this.mob.level().noCollision(this.mob, box);
    }
}
