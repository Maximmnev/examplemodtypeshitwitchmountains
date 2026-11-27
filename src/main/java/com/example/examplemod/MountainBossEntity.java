package com.example.examplemod;

import net.minecraft.world.entity.EntityType;
import net.minecraft.world.entity.ai.attributes.AttributeSupplier;
import net.minecraft.world.entity.ai.attributes.Attributes;
import net.minecraft.world.entity.ai.goal.FloatGoal;
import net.minecraft.world.entity.ai.goal.LookAtPlayerGoal;
import net.minecraft.world.entity.ai.goal.MeleeAttackGoal;
import net.minecraft.world.entity.ai.goal.RandomLookAroundGoal;
import net.minecraft.world.entity.ai.goal.WaterAvoidingRandomStrollGoal;
import net.minecraft.world.entity.ai.goal.target.HurtByTargetGoal;
import net.minecraft.world.entity.ai.goal.target.NearestAttackableTargetGoal;
import net.minecraft.world.entity.monster.Monster;
import net.minecraft.world.entity.player.Player;
import net.minecraft.world.level.Level;

// A hostile mob used as the mod's first simple boss. The entity's model and
// texture are supplied by MountainWardenRenderer on the client side.
public class MountainBossEntity extends Monster {
    // NeoForge calls this constructor from the registered EntityType when the
    // boss is created, for example by its spawn egg or the /summon command.
    public MountainBossEntity(EntityType<? extends Monster> type, Level level) {
        super(type, level);
    }

    // Registers movement and targeting behavior. Lower numeric priorities run
    // before higher priorities when two goals want to control the same action.
    @Override
    protected void registerGoals() {
        // Keep the boss afloat if it falls into water.
        this.goalSelector.addGoal(0, new FloatGoal(this));
        // Follow and hit its current target at normal movement speed. The false
        // value means it does not keep navigating toward targets it cannot see.
        this.goalSelector.addGoal(1, new MeleeAttackGoal(this, 1.0D, false));
        // Wander slowly when there is no target to pursue.
        this.goalSelector.addGoal(2, new WaterAvoidingRandomStrollGoal(this, 0.8D));
        // Turn to watch nearby players, even when it is not actively attacking.
        this.goalSelector.addGoal(3, new LookAtPlayerGoal(this, Player.class, 16.0F));
        // Give the boss a small idle behavior when nothing else is happening.
        this.goalSelector.addGoal(4, new RandomLookAroundGoal(this));

        // Retaliate against whoever damages it.
        this.targetSelector.addGoal(1, new HurtByTargetGoal(this));
        // Players are this boss's intended target; true allows normal sight checks.
        this.targetSelector.addGoal(2, new NearestAttackableTargetGoal<>(this, Player.class, true));
    }

    // Base combat stats for this entity type. NeoForge applies this builder
    // during attribute registration in ExampleMod20.registerAttrs().
    public static AttributeSupplier.Builder createAttributes() {
        return Monster.createMonsterAttributes()
                .add(Attributes.MAX_HEALTH, 120.0D) // Six times a player's base health.
                .add(Attributes.MOVEMENT_SPEED, 0.28D) // Faster than a zombie, but not a sprinting player.
                .add(Attributes.ATTACK_DAMAGE, 10.0D) // Damage per successful melee hit.
                .add(Attributes.FOLLOW_RANGE, 40.0D) // How far away it can notice a target.
                .add(Attributes.KNOCKBACK_RESISTANCE, 0.75D); // Reduces knockback by 75%.
    }
}
