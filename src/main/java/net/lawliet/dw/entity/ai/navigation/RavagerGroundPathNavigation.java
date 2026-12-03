package net.lawliet.dw.entity.ai.navigation;

import net.minecraft.world.entity.Mob;
import net.minecraft.world.entity.ai.navigation.GroundPathNavigation;
import net.minecraft.world.level.Level;

public class RavagerGroundPathNavigation extends GroundPathNavigation
{
    private static final float PATHFINDING_MULTIPLIER = 2.5F;

    public RavagerGroundPathNavigation(Mob mob, Level level)
    {
        super(mob, level);

        this.setMaxVisitedNodesMultiplier(PATHFINDING_MULTIPLIER);
    }
}
