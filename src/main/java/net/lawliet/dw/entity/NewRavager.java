package net.lawliet.dw.entity;

import net.lawliet.dw.entity.ai.navigation.RavagerGroundPathNavigation;

import net.minecraft.world.entity.EntityType;
import net.minecraft.world.entity.ai.goal.target.NearestAttackableTargetGoal;
import net.minecraft.world.entity.ai.navigation.PathNavigation;
import net.minecraft.world.entity.animal.golem.IronGolem;
import net.minecraft.world.entity.monster.Ravager;
import net.minecraft.world.entity.npc.villager.AbstractVillager;
import net.minecraft.world.entity.player.Player;
import net.minecraft.world.level.Level;

public class NewRavager extends Ravager
{
    public NewRavager(EntityType<? extends Ravager> type, Level level)
    {
        super(type, level);
    }

    @Override
    protected void registerGoals()
    {
        super.registerGoals();

        // Remove vanilla nearest attackable target goals.
        this.targetSelector.removeAllGoals(
            goal -> goal instanceof NearestAttackableTargetGoal<?>
        );

        // Players
        this.targetSelector.addGoal(
            3,
            new NearestAttackableTargetGoal<>(
                this,
                Player.class,
                true,
                true
            )
        );

        // Adult villagers
        this.targetSelector.addGoal(
            4,
            new NearestAttackableTargetGoal<>(
                this,
                AbstractVillager.class,
                10,
                true,
                true,
                (target, level) -> !target.isBaby()
            )
        );

        // Iron golems
        this.targetSelector.addGoal(
            5,
            new NearestAttackableTargetGoal<>(
                this,
                IronGolem.class,
                true,
                true
            )
        );
    }

    @Override
    protected PathNavigation createNavigation(Level level)
    {
        return new RavagerGroundPathNavigation(this, level);
    }
}
