package com.example.examplemod;

import com.google.gson.JsonParser;
import net.minecraft.core.BlockPos;
import net.minecraft.core.component.DataComponents;
import net.minecraft.nbt.CompoundTag;
import net.minecraft.core.particles.ParticleOptions;
import net.minecraft.core.particles.ParticleTypes;
import net.minecraft.core.registries.Registries;
import net.minecraft.network.chat.Component;
import net.minecraft.resources.ResourceKey;
import net.minecraft.server.level.ServerLevel;
import net.minecraft.sounds.SoundEvents;
import net.minecraft.sounds.SoundSource;
import net.minecraft.world.entity.Entity;
import net.minecraft.world.entity.EntitySpawnReason;
import net.minecraft.world.entity.EntityType;
import net.minecraft.world.entity.ai.attributes.Attributes;
import net.minecraft.world.entity.player.Player;
import net.minecraft.world.item.CreativeModeTab;
import net.minecraft.world.item.Item;
import net.minecraft.world.item.ItemStack;
import net.minecraft.world.item.component.CustomData;
import net.minecraft.world.item.Items;
import net.minecraft.world.level.block.Blocks;
import net.minecraft.world.phys.AABB;
import net.minecraft.world.phys.Vec3;
import net.neoforged.neoforge.registries.DeferredItem;
import net.neoforged.neoforge.registries.DeferredRegister;

import java.io.IOException;
import java.io.InputStream;
import java.util.ArrayDeque;
import java.util.ArrayList;
import java.util.Comparator;
import java.util.Deque;
import java.util.HashMap;
import java.util.HashSet;
import java.util.List;
import java.util.Map;
import java.util.Optional;
import java.util.Queue;
import java.util.Set;
import java.util.UUID;
import java.util.concurrent.CompletableFuture;
import java.util.concurrent.atomic.AtomicInteger;
import java.util.function.Consumer;
import java.util.function.Function;
import java.util.function.Predicate;
import java.util.function.Supplier;

// Subtopic: registries, collections, and strategy-based behavior. This class
// registers one independently usable item object for each of the 101 subtopics.
public final class JavaTopicDemoRegistry {
    private JavaTopicDemoRegistry() {
        // Prevent construction: all methods operate on static registry helpers.
    }

    // Register all executable demo items and preserve their order in the creative tab.
    public static List<DeferredItem<JavaTopicDemoItem>> registerAll(DeferredRegister.Items itemRegister) {
        List<DeferredItem<JavaTopicDemoItem>> demos = new ArrayList<>(101);
        registerJavaFundamentals(itemRegister, demos);
        registerObjectOrientedProgramming(itemRegister, demos);
        registerCollectionsAndStructures(itemRegister, demos);
        registerAlgorithmsAndMath(itemRegister, demos);
        registerDesignPatterns(itemRegister, demos);
        registerEventsAndLifecycle(itemRegister, demos);
        registerEntitiesAndAi(itemRegister, demos);
        registerBlocksItemsAndInventories(itemRegister, demos);
        registerWorldGeneration(itemRegister, demos);
        registerClientServerNetworking(itemRegister, demos);
        registerRenderingAndAnimation(itemRegister, demos);
        registerFilesAndPersistence(itemRegister, demos);
        registerFunctionalJava(itemRegister, demos);
        registerConcurrency(itemRegister, demos);
        return List.copyOf(demos);
    }

    // Add every registered demo item to a creative tab so it is easy to try.
    public static void addToCreativeTab(CreativeModeTab.Output output, List<DeferredItem<JavaTopicDemoItem>> demos) {
        for (DeferredItem<JavaTopicDemoItem> demo : demos) {
            output.accept(demo.get());
        }
    }

    // Link one item's registry ID and behavior to the lesson number it demonstrates.
    private static void register(DeferredRegister.Items itemRegister,
                                 List<DeferredItem<JavaTopicDemoItem>> demos,
                                 int section, int number, JavaTopicDemoItem.DemoAction action) {
        JavaLesson lesson = JavaLessonCatalog.getLesson(section, number);
        String id = String.format("java_demo_%02d_%02d", section, number);
        String name = String.format("Java %02d.%02d — %s", section, number, lesson.subtopic());
        demos.add(itemRegister.register(id, key -> {
            Item.Properties properties = new Item.Properties().setId(ResourceKey.create(Registries.ITEM, key));
            // Subtopic: item durability. This one demo tool wears down by one point per use.
            if (section == 8 && number == 6) properties.durability(16);
            return new JavaTopicDemoItem(name, action, properties);
        }));
    }

    // Send a short result after the item has performed its actual Java operation.
    private static void feedback(Player player, String message) {
        player.sendSystemMessage(Component.literal(message));
    }

    // Put an observable particle effect at an entity's current position.
    private static void sparkle(ServerLevel level, Entity entity, ParticleOptions particle, int count) {
        level.sendParticles(particle, entity.getX(), entity.getY() + 1.0D, entity.getZ(),
                count, 0.25D, 0.35D, 0.25D, 0.01D);
    }

    // Spawn a pig through the entity factory and place it safely beside the player.
    private static void spawnNamedPig(ServerLevel level, Player player, String name) {
        var pig = EntityType.PIG.create(level, EntitySpawnReason.SPAWN_ITEM_USE);
        if (pig != null) {
            pig.setCustomName(Component.literal(name));
            pig.snapTo(player.getX() + 1.5D, player.getY(), player.getZ(), player.getYRot(), 0.0F);
            level.addFreshEntity(pig);
        }
    }

    // Spawn the mod's real hostile boss as an observable AI example.
    private static void spawnMountainWarden(ServerLevel level, Player player) {
        MountainBossEntity boss = ExampleMod20.MOUNTAIN_WARDEN.get().create(level, EntitySpawnReason.SPAWN_ITEM_USE);
        if (boss != null) {
            boss.snapTo(player.getX() + 3.0D, player.getY(), player.getZ(), player.getYRot(), 0.0F);
            level.addFreshEntity(boss);
        }
    }

    // Place a demonstration block in the first empty space in front of the player.
    private static void placeBlockInFront(ServerLevel level, Player player, net.minecraft.world.level.block.Block block) {
        BlockPos pos = player.blockPosition().relative(player.getDirection());
        if (level.getBlockState(pos).isAir()) {
            level.setBlock(pos, block.defaultBlockState(), 3);
        }
    }

    // A reusable method demonstrates method calls while producing a visible signal.
    private static void playSignal(ServerLevel level, Player player) {
        sparkle(level, player, ParticleTypes.NOTE, 4);
        player.playSound(SoundEvents.EXPERIENCE_ORB_PICKUP, 0.8F, 1.2F);
        feedback(player, "A helper method played the signal.");
    }

    // Enum values select a small set of concrete visual effects.
    private enum DemoSignal {
        SPARK, HEART, FLAME
    }

    // A named callback demonstrates how an event handler delegates its event-specific work.
    private static void handleUseEvent(ServerLevel level, Player player) {
        sparkle(level, player, ParticleTypes.NOTE, 4);
        feedback(player, "The item-use event handler ran on the server.");
    }

    // Subtopic group 1: Java language fundamentals.
    private static void registerJavaFundamentals(DeferredRegister.Items registry, List<DeferredItem<JavaTopicDemoItem>> demos) {
        // Subtopic: variables and types. The item calculates typed values and emits that many particles.
        register(registry, demos, 1, 1, (level, player) -> {
            int particleCount = 3;
            double healthValue = particleCount * 2.0D;
            sparkle(level, player, ParticleTypes.HAPPY_VILLAGER, particleCount);
            feedback(player, "int particles=" + particleCount + "; double value=" + healthValue);
        });
        // Subtopic: operators and expressions. Arithmetic determines the actual number of emeralds given.
        register(registry, demos, 1, 2, (level, player) -> {
            int rewardCount = 1 + 2 * 2;
            player.addItem(new ItemStack(Items.EMERALD, rewardCount));
            feedback(player, "Operator precedence calculated an emerald reward of " + rewardCount + ".");
        });
        // Subtopic: conditions. Sneaking selects between two different item effects.
        register(registry, demos, 1, 3, (level, player) -> {
            if (player.isShiftKeyDown()) {
                player.addItem(new ItemStack(Items.GOLD_INGOT));
                feedback(player, "The true branch gave you a gold ingot.");
            } else {
                sparkle(level, player, ParticleTypes.FLAME, 3);
                feedback(player, "The false branch emitted flames; sneak to take the true branch.");
            }
        });
        // Subtopic: loops. A for-loop creates five separate visible particle bursts.
        register(registry, demos, 1, 4, (level, player) -> {
            for (int index = 0; index < 5; index++) {
                level.sendParticles(ParticleTypes.CRIT, player.getX() + index * 0.25D,
                        player.getY() + 1.0D, player.getZ(), 1, 0.0D, 0.0D, 0.0D, 0.0D);
            }
        });
        // Subtopic: methods. This item calls a reusable method that performs sound and particle effects.
        register(registry, demos, 1, 5, JavaTopicDemoRegistry::playSignal);
        // Subtopic: arrays and strings. An array value chooses which particle effect is emitted.
        register(registry, demos, 1, 6, (level, player) -> {
            String[] effects = {"crit", "heart", "flame"};
            String selected = effects[level.getRandom().nextInt(effects.length)];
            ParticleOptions particle = selected.equals("heart") ? ParticleTypes.HEART
                    : selected.equals("flame") ? ParticleTypes.FLAME : ParticleTypes.CRIT;
            sparkle(level, player, particle, 4);
            feedback(player, "Selected array entry: " + selected);
        });
        // Subtopic: enumerations. A switch maps a finite enum value to a real effect.
        register(registry, demos, 1, 7, (level, player) -> {
            DemoSignal signal = DemoSignal.HEART;
            switch (signal) {
                case SPARK -> sparkle(level, player, ParticleTypes.CRIT, 4);
                case HEART -> sparkle(level, player, ParticleTypes.HEART, 4);
                case FLAME -> sparkle(level, player, ParticleTypes.FLAME, 4);
            }
        });
        // Subtopic: records. A local record stores the item and count used to create a drop.
        register(registry, demos, 1, 8, (level, player) -> {
            record Drop(Item item, int count) { }
            Drop reward = new Drop(Items.GOLD_INGOT, 2);
            player.addItem(new ItemStack(reward.item(), reward.count()));
            feedback(player, "Record-created drop: " + reward.count() + " gold ingots.");
        });
        // Subtopic: null and Optional. The optional target is checked before particles are sent to it.
        register(registry, demos, 1, 9, (level, player) -> {
            Optional<? extends Player> target = level.players().stream()
                    .filter(candidate -> candidate != player)
                    .min(Comparator.comparingDouble(candidate -> candidate.distanceTo(player)));
            target.ifPresentOrElse(
                    candidate -> sparkle(level, candidate, ParticleTypes.HEART, 5),
                    () -> feedback(player, "Optional is empty: no other player is nearby."));
        });
        // Subtopic: scope and access modifiers. A private field is read through its public getter.
        register(registry, demos, 1, 10, (level, player) -> {
            class PrivateCounter {
                private int charges = 3;
                public int getCharges() { return charges; }
            }
            PrivateCounter counter = new PrivateCounter();
            player.addItem(new ItemStack(Items.BREAD, counter.getCharges()));
            feedback(player, "The public getter read a private charge count of " + counter.getCharges() + ".");
        });
    }

    // Subtopic group 2: object-oriented programming.
    private static void registerObjectOrientedProgramming(DeferredRegister.Items registry, List<DeferredItem<JavaTopicDemoItem>> demos) {
        // Subtopic: classes and objects. Create a small object whose method performs the visible effect.
        register(registry, demos, 2, 1, (level, player) -> {
            class SparklingTotem {
                void activate() { sparkle(level, player, ParticleTypes.END_ROD, 5); }
            }
            new SparklingTotem().activate();
        });
        // Subtopic: constructors. Constructor arguments select the particle used by a signal object.
        register(registry, demos, 2, 2, (level, player) -> {
            class Signal {
                private final ParticleOptions particle;
                Signal(ParticleOptions particle) { this.particle = particle; }
                ParticleOptions particle() { return particle; }
            }
            Signal signal = new Signal(ParticleTypes.HAPPY_VILLAGER);
            sparkle(level, player, signal.particle(), 5);
        });
        // Subtopic: encapsulation. A private counter changes only through its public method.
        register(registry, demos, 2, 3, (level, player) -> {
            class EncapsulatedCharge {
                private int value = 3;
                public int spend() { return --value; }
            }
            EncapsulatedCharge charge = new EncapsulatedCharge();
            int remaining = charge.spend();
            player.addItem(new ItemStack(Items.GOLD_NUGGET, remaining));
        });
        // Subtopic: inheritance. A specialized signal inherits shared positioning and overrides its particle.
        register(registry, demos, 2, 4, (level, player) -> {
            class BaseSignal {
                ParticleOptions particle() { return ParticleTypes.CRIT; }
                void emit() { sparkle(level, player, particle(), 5); }
            }
            class FlameSignal extends BaseSignal {
                @Override ParticleOptions particle() { return ParticleTypes.FLAME; }
            }
            new FlameSignal().emit();
        });
        // Subtopic: interfaces and abstract classes. An abstract action is exposed through Runnable.
        register(registry, demos, 2, 5, (level, player) -> {
            abstract class RewardAction { abstract void give(); }
            RewardAction action = new RewardAction() {
                @Override void give() { player.addItem(new ItemStack(Items.BREAD, 2)); }
            };
            Runnable contract = action::give;
            contract.run();
        });
        // Subtopic: polymorphism. An abstract effect reference calls the concrete implementation at runtime.
        register(registry, demos, 2, 6, (level, player) -> {
            abstract class Effect { abstract void apply(); }
            Effect effect = new Effect() {
                @Override void apply() { sparkle(level, player, ParticleTypes.HEART, 5); }
            };
            effect.apply();
        });
        // Subtopic: object composition. A pouch object contains two item stacks and delivers both together.
        register(registry, demos, 2, 7, (level, player) -> {
            class RewardPouch {
                private final List<ItemStack> contents = List.of(
                        new ItemStack(Items.APPLE), new ItemStack(Items.GOLD_INGOT));
                void open() { contents.forEach(player::addItem); }
            }
            new RewardPouch().open();
        });
    }

    // Subtopic group 3: collections and data structures.
    private static void registerCollectionsAndStructures(DeferredRegister.Items registry, List<DeferredItem<JavaTopicDemoItem>> demos) {
        // Subtopic: List. An ordered list of particle types is processed in sequence.
        register(registry, demos, 3, 1, (level, player) -> {
            List<ParticleOptions> effects = List.of(ParticleTypes.CRIT, ParticleTypes.HEART, ParticleTypes.NOTE);
            for (ParticleOptions effect : effects) sparkle(level, player, effect, 2);
        });
        // Subtopic: Set. A set stores each nearby player's UUID only once.
        register(registry, demos, 3, 2, (level, player) -> {
            Set<UUID> nearbyPlayers = new HashSet<>();
            for (Player nearby : level.players()) nearbyPlayers.add(nearby.getUUID());
            sparkle(level, player, ParticleTypes.HAPPY_VILLAGER, nearbyPlayers.size() + 1);
            feedback(player, "Unique nearby player IDs: " + nearbyPlayers.size());
        });
        // Subtopic: Map. Each item type maps to a reward count and is added to the inventory.
        register(registry, demos, 3, 3, (level, player) -> {
            Map<Item, Integer> rewards = new HashMap<>();
            rewards.put(Items.APPLE, 2);
            rewards.put(Items.GOLD_NUGGET, 4);
            rewards.forEach((item, count) -> player.addItem(new ItemStack(item, count)));
        });
        // Subtopic: queues and stacks. A deque processes a FIFO effect and a LIFO effect.
        register(registry, demos, 3, 4, (level, player) -> {
            Deque<ParticleOptions> effects = new ArrayDeque<>();
            effects.addLast(ParticleTypes.CRIT);
            effects.addLast(ParticleTypes.FLAME);
            effects.push(ParticleTypes.HEART);
            sparkle(level, player, effects.removeFirst(), 3);
            sparkle(level, player, effects.pop(), 3);
        });
        // Subtopic: HashMap and HashSet. Fast lookups track unique players and their visit counts.
        register(registry, demos, 3, 5, (level, player) -> {
            Map<UUID, Integer> visits = new HashMap<>();
            Set<UUID> unique = new HashSet<>();
            for (Player nearby : level.players()) {
                unique.add(nearby.getUUID());
                visits.merge(nearby.getUUID(), 1, Integer::sum);
            }
            feedback(player, "HashSet size=" + unique.size() + ", this player's visits="
                    + visits.getOrDefault(player.getUUID(), 0));
        });
        // Subtopic: generics. The same typed box class safely stores an ItemStack.
        register(registry, demos, 3, 6, (level, player) -> {
            class Box<T> {
                private final T value;
                Box(T value) { this.value = value; }
                T value() { return value; }
            }
            Box<ItemStack> box = new Box<>(new ItemStack(Items.DIAMOND));
            player.addItem(box.value());
        });
        // Subtopic: trees and graphs. Breadth-first search walks a tiny graph and emits one spark per node.
        register(registry, demos, 3, 7, (level, player) -> {
            Map<Integer, List<Integer>> graph = Map.of(0, List.of(1, 2), 1, List.of(3), 2, List.of(3), 3, List.of());
            Queue<Integer> open = new ArrayDeque<>();
            Set<Integer> visited = new HashSet<>();
            open.add(0);
            while (!open.isEmpty()) {
                int node = open.remove();
                if (visited.add(node)) {
                    sparkle(level, player, ParticleTypes.END_ROD, 1);
                    open.addAll(graph.getOrDefault(node, List.of()));
                }
            }
            feedback(player, "Breadth-first search visited " + visited.size() + " graph nodes.");
        });
    }

    // Subtopic group 4: algorithms and mathematics.
    private static void registerAlgorithmsAndMath(DeferredRegister.Items registry, List<DeferredItem<JavaTopicDemoItem>> demos) {
        // Subtopic: searching and sorting. Sort players by distance and mark the nearest result.
        register(registry, demos, 4, 1, (level, player) -> {
            List<Player> players = new ArrayList<>(level.players());
            players.sort(Comparator.comparingDouble(candidate -> candidate.distanceTo(player)));
            if (!players.isEmpty()) sparkle(level, players.getFirst(), ParticleTypes.HAPPY_VILLAGER, 5);
        });
        // Subtopic: random number generation. A random index chooses the reward and its particle signal.
        register(registry, demos, 4, 2, (level, player) -> {
            int choice = level.getRandom().nextInt(3);
            Item reward = choice == 0 ? Items.APPLE : choice == 1 ? Items.GOLD_INGOT : Items.EMERALD;
            player.addItem(new ItemStack(reward));
            sparkle(level, player, choice == 0 ? ParticleTypes.HEART : ParticleTypes.HAPPY_VILLAGER, 4);
        });
        // Subtopic: coordinates and distances. Calculate the distance to a point and branch on its range.
        register(registry, demos, 4, 3, (level, player) -> {
            BlockPos marker = player.blockPosition().offset(5, 0, 0);
            double distance = player.position().distanceTo(Vec3.atCenterOf(marker));
            sparkle(level, player, distance < 6.0D ? ParticleTypes.HEART : ParticleTypes.CRIT, 4);
            feedback(player, "Distance to the demo marker: " + String.format("%.2f", distance) + " blocks.");
        });
        // Subtopic: vectors and directions. Normalize the look vector and place particles along it.
        register(registry, demos, 4, 4, (level, player) -> {
            Vec3 direction = player.getLookAngle().normalize();
            Vec3 end = player.position().add(direction.scale(3.0D)).add(0.0D, 1.0D, 0.0D);
            level.sendParticles(ParticleTypes.END_ROD, end.x, end.y, end.z, 8, 0.15D, 0.15D, 0.15D, 0.02D);
        });
        // Subtopic: collision and hit detection. Test a point against an expanded bounding box.
        register(registry, demos, 4, 5, (level, player) -> {
            AABB hitBox = player.getBoundingBox().inflate(0.5D);
            boolean hit = hitBox.contains(player.position());
            if (hit) player.addItem(new ItemStack(Items.ARROW));
            feedback(player, "Bounding-box point hit: " + hit);
        });
        // Subtopic: pathfinding. A bounded breadth-first search visits neighboring block positions.
        register(registry, demos, 4, 6, (level, player) -> {
            Queue<BlockPos> frontier = new ArrayDeque<>();
            Set<BlockPos> visited = new HashSet<>();
            frontier.add(player.blockPosition());
            while (!frontier.isEmpty() && visited.size() < 4) {
                BlockPos node = frontier.remove();
                if (visited.add(node)) {
                    level.sendParticles(ParticleTypes.CRIT, node.getX() + 0.5D, node.getY() + 1.0D,
                            node.getZ() + 0.5D, 1, 0.0D, 0.0D, 0.0D, 0.0D);
                    frontier.add(node.east());
                }
            }
        });
        // Subtopic: procedural generation. Random polar coordinates create a visible particle ring.
        register(registry, demos, 4, 7, (level, player) -> {
            for (int point = 0; point < 8; point++) {
                double angle = Math.PI * 2.0D * point / 8.0D;
                double x = player.getX() + Math.cos(angle) * 2.0D;
                double z = player.getZ() + Math.sin(angle) * 2.0D;
                level.sendParticles(ParticleTypes.END_ROD, x, player.getY() + 1.0D, z,
                        1, 0.0D, 0.0D, 0.0D, 0.0D);
            }
        });
        // Subtopic: optimization. computeIfAbsent caches one collision query for repeated use.
        register(registry, demos, 4, 8, (level, player) -> {
            Map<BlockPos, Boolean> airCache = new HashMap<>();
            BlockPos pos = player.blockPosition().above();
            boolean firstRead = airCache.computeIfAbsent(pos, key -> level.getBlockState(key).isAir());
            boolean cachedRead = airCache.computeIfAbsent(pos, key -> level.getBlockState(key).isAir());
            sparkle(level, player, firstRead && cachedRead ? ParticleTypes.HAPPY_VILLAGER : ParticleTypes.SMOKE, 3);
        });
    }

    // A shared counter gives the state-machine item a visible transition across repeated uses.
    private static final AtomicInteger PHASE_INDEX = new AtomicInteger();

    // Subtopic: Singleton pattern. One shared object owns a counter for all demo-item uses.
    private static final class DemoSingleton {
        private static final DemoSingleton INSTANCE = new DemoSingleton();
        private final AtomicInteger uses = new AtomicInteger();
        private int nextUse() { return uses.incrementAndGet(); }
    }

    // States used by the state-machine demonstration item.
    private enum DemoPhase {
        SEARCH, APPROACH, ATTACK
    }

    // Subtopic group 5: object-oriented design patterns.
    private static void registerDesignPatterns(DeferredRegister.Items registry, List<DeferredItem<JavaTopicDemoItem>> demos) {
        // Subtopic: Factory pattern. The factory helper constructs and spawns a named entity.
        register(registry, demos, 5, 1, (level, player) -> spawnNamedPig(level, player, "Factory Pig"));
        // Subtopic: Builder pattern. Chained component construction configures a reward before it is given.
        register(registry, demos, 5, 2, (level, player) -> {
            ItemStack reward = new ItemStack(Items.DIAMOND);
            reward.set(net.minecraft.core.component.DataComponents.CUSTOM_NAME,
                    Component.literal("Built").append(" Java Reward"));
            player.addItem(reward);
        });
        // Subtopic: Strategy pattern. Choose one interchangeable action implementation at runtime.
        register(registry, demos, 5, 3, (level, player) -> {
            JavaTopicDemoItem.DemoAction strategy = player.isShiftKeyDown()
                    ? JavaTopicDemoRegistry::playSignal
                    : (world, user) -> user.addItem(new ItemStack(Items.EMERALD));
            strategy.execute(level, player);
        });
        // Subtopic: Observer pattern and events. Registered listeners receive one published signal.
        register(registry, demos, 5, 4, (level, player) -> {
            List<Consumer<Player>> listeners = new ArrayList<>();
            listeners.add(user -> user.sendSystemMessage(Component.literal("Listener received the signal.")));
            listeners.add(user -> sparkle(level, user, ParticleTypes.NOTE, 3));
            listeners.forEach(listener -> listener.accept(player));
        });
        // Subtopic: state machines. Each use advances a state and selects its corresponding effect.
        register(registry, demos, 5, 5, (level, player) -> {
            DemoPhase[] phases = DemoPhase.values();
            DemoPhase phase = phases[Math.floorMod(PHASE_INDEX.getAndIncrement(), phases.length)];
            switch (phase) {
                case SEARCH -> sparkle(level, player, ParticleTypes.HAPPY_VILLAGER, 3);
                case APPROACH -> sparkle(level, player, ParticleTypes.CRIT, 3);
                case ATTACK -> sparkle(level, player, ParticleTypes.FLAME, 5);
            }
            feedback(player, "Boss demo phase: " + phase);
        });
        // Subtopic: Singleton pattern. Repeated uses mutate the one shared singleton instance.
        register(registry, demos, 5, 6, (level, player) -> {
            int uses = DemoSingleton.INSTANCE.nextUse();
            sparkle(level, player, ParticleTypes.END_ROD, Math.min(uses, 8));
            feedback(player, "Shared singleton activation count: " + uses);
        });
        // Subtopic: dependency injection. The controller receives its effect implementation in its constructor.
        register(registry, demos, 5, 7, (level, player) -> {
            class SignalController {
                private final JavaTopicDemoItem.DemoAction effect;
                SignalController(JavaTopicDemoItem.DemoAction effect) { this.effect = effect; }
                void activate(ServerLevel world, Player user) { effect.execute(world, user); }
            }
            new SignalController(JavaTopicDemoRegistry::playSignal).activate(level, player);
        });
        // Subtopic: SOLID and separation of responsibilities. A separate service owns reward delivery.
        register(registry, demos, 5, 8, (level, player) -> {
            class RewardService {
                void give(Player user) { user.addItem(new ItemStack(Items.GOLD_INGOT, 2)); }
            }
            new RewardService().give(player);
        });
    }

    // Subtopic group 6: events and the game lifecycle.
    private static void registerEventsAndLifecycle(DeferredRegister.Items registry, List<DeferredItem<JavaTopicDemoItem>> demos) {
        // Subtopic: event-driven programming. Minecraft calls this action when the player uses this item.
        register(registry, demos, 6, 1, (level, player) -> sparkle(level, player, ParticleTypes.NOTE, 4));
        // Subtopic: event handlers. A dedicated handler method processes the item's use event.
        register(registry, demos, 6, 2, JavaTopicDemoRegistry::handleUseEvent);
        // Subtopic: listener registration. Register a listener, then publish a small demo event to it.
        register(registry, demos, 6, 3, (level, player) -> {
            List<Consumer<Player>> listeners = new ArrayList<>();
            Consumer<Player> particleListener = user -> sparkle(level, user, ParticleTypes.END_ROD, 3);
            listeners.add(particleListener);
            listeners.forEach(listener -> listener.accept(player));
        });
        // Subtopic: ticks and periodic updates. The effect is selected from the current 20-tick phase.
        register(registry, demos, 6, 4, (level, player) -> {
            long tickPhase = level.getGameTime() % 20L;
            if (tickPhase < 10L) sparkle(level, player, ParticleTypes.CRIT, 4);
            else sparkle(level, player, ParticleTypes.HEART, 4);
            feedback(player, "Current tick phase: " + tickPhase);
        });
        // Subtopic: mod, world, and entity lifecycles. The factory creates and adds a new live entity.
        register(registry, demos, 6, 5, (level, player) -> spawnNamedPig(level, player, "Lifecycle Pig"));
        // Subtopic: task priorities. The spawned Warden uses its registered AI goals and priority numbers.
        register(registry, demos, 6, 6, JavaTopicDemoRegistry::spawnMountainWarden);
        // Subtopic: cancelling or modifying default behavior. The custom item's SUCCESS result handles the interaction.
        register(registry, demos, 6, 7, (level, player) -> {
            placeBlockInFront(level, player, Blocks.GLOWSTONE);
            feedback(player, "The demo item handled the use action instead of passing it to a default action.");
        });
    }

    // Subtopic group 7: entities, artificial intelligence, and game balance.
    private static void registerEntitiesAndAi(DeferredRegister.Items registry, List<DeferredItem<JavaTopicDemoItem>> demos) {
        // Subtopic: custom entities. This item creates the mod's actual Mountain Warden entity.
        register(registry, demos, 7, 1, JavaTopicDemoRegistry::spawnMountainWarden);
        // Subtopic: entity attributes. Set a spawned zombie's maximum-health attribute before adding it.
        register(registry, demos, 7, 2, (level, player) -> {
            var zombie = EntityType.ZOMBIE.create(level, EntitySpawnReason.SPAWN_ITEM_USE);
            if (zombie != null) {
                var health = zombie.getAttribute(Attributes.MAX_HEALTH);
                if (health != null) {
                    health.setBaseValue(40.0D);
                    zombie.setHealth(40.0F);
                }
                zombie.setCustomName(Component.literal("40 Health Attribute Demo"));
                zombie.snapTo(player.getX() + 2.0D, player.getY(), player.getZ(), player.getYRot(), 0.0F);
                level.addFreshEntity(zombie);
            }
        });
        // Subtopic: AI goals and tasks. The spawned boss runs its Float, MeleeAttack, stroll, and look goals.
        register(registry, demos, 7, 3, JavaTopicDemoRegistry::spawnMountainWarden);
        // Subtopic: target selection and tracking. Spawn the hostile mob so its nearest-player goal can acquire a target.
        register(registry, demos, 7, 4, JavaTopicDemoRegistry::spawnMountainWarden);
        // Subtopic: melee and ranged attacks. Spawn both the mod's melee boss and a vanilla ranged skeleton.
        register(registry, demos, 7, 5, (level, player) -> {
            spawnMountainWarden(level, player);
            var skeleton = EntityType.SKELETON.create(level, EntitySpawnReason.SPAWN_ITEM_USE);
            if (skeleton != null) {
                skeleton.setCustomName(Component.literal("Ranged AI Demo"));
                skeleton.snapTo(player.getX() + 4.0D, player.getY(), player.getZ(), player.getYRot(), 0.0F);
                level.addFreshEntity(skeleton);
            }
        });
        // Subtopic: boss states and phases. Repeated uses advance the shared phase state and change particles.
        register(registry, demos, 7, 6, (level, player) -> {
            DemoPhase[] phases = DemoPhase.values();
            DemoPhase phase = phases[Math.floorMod(PHASE_INDEX.getAndIncrement(), phases.length)];
            ParticleOptions effect = phase == DemoPhase.ATTACK ? ParticleTypes.FLAME
                    : phase == DemoPhase.APPROACH ? ParticleTypes.CRIT : ParticleTypes.HEART;
            sparkle(level, player, effect, 5);
            feedback(player, "Current boss phase: " + phase);
        });
        // Subtopic: effects, resistances, and damage reactions. Clear remaining fire ticks as a simple reaction.
        register(registry, demos, 7, 7, (level, player) -> {
            player.setRemainingFireTicks(0);
            sparkle(level, player, ParticleTypes.HEART, 4);
            feedback(player, "The demo damage reaction cleared the player's fire ticks.");
        });
        // Subtopic: rewards and loot tables. Choose a count and give the resulting reward stack.
        register(registry, demos, 7, 8, (level, player) -> {
            int count = 1 + level.getRandom().nextInt(3);
            player.addItem(new ItemStack(Items.DIAMOND, count));
            feedback(player, "Boss reward example: " + count + " diamond(s).");
        });
    }

    // Subtopic group 8: blocks, items, and inventories.
    private static void registerBlocksItemsAndInventories(DeferredRegister.Items registry, List<DeferredItem<JavaTopicDemoItem>> demos) {
        // Subtopic: registering blocks and items. This registered demo item gives a separate vanilla item object.
        register(registry, demos, 8, 1, (level, player) -> player.addItem(new ItemStack(Items.COMPASS)));
        // Subtopic: block properties. Read a block's destroy speed, then place a visible block in the world.
        register(registry, demos, 8, 2, (level, player) -> {
            BlockPos pos = player.blockPosition().relative(player.getDirection());
            float destroySpeed = Blocks.OBSIDIAN.defaultBlockState().getDestroySpeed(level, pos);
            placeBlockInFront(level, player, Blocks.OBSIDIAN);
            feedback(player, "Obsidian destroy speed: " + destroySpeed);
        });
        // Subtopic: item use behavior. The item's use method grants a blaze powder and emits a spark.
        register(registry, demos, 8, 3, (level, player) -> {
            player.addItem(new ItemStack(Items.BLAZE_POWDER));
            sparkle(level, player, ParticleTypes.FLAME, 4);
        });
        // Subtopic: inventories and slots. Add an item to the player's real inventory.
        register(registry, demos, 8, 4, (level, player) -> {
            player.getInventory().add(new ItemStack(Items.CHEST));
            feedback(player, "A chest item was inserted into the player inventory.");
        });
        // Subtopic: recipes and crafting. Two ingredients are transformed into four crafted torches.
        register(registry, demos, 8, 5, (level, player) -> {
            int coal = 1;
            int sticks = 1;
            int craftedTorches = (coal + sticks) * 2;
            player.addItem(new ItemStack(Items.TORCH, craftedTorches));
            feedback(player, "Simple recipe output: " + craftedTorches + " torches.");
        });
        // Subtopic: durability, effects, and enchantments. This registered demo tool loses durability on every use.
        register(registry, demos, 8, 6, (level, player) -> {
            sparkle(level, player, ParticleTypes.CRIT, 2);
            feedback(player, "This tool has 16 durability and wears down when used.");
        });
        // Subtopic: interactions with blocks and players. The item places a gold block if the target space is empty.
        register(registry, demos, 8, 7, (level, player) -> {
            placeBlockInFront(level, player, Blocks.GOLD_BLOCK);
            feedback(player, "The item checked the space and placed a gold block if it was air.");
        });
    }

    // Subtopic group 9: world and content generation.
    private static void registerWorldGeneration(DeferredRegister.Items registry, List<DeferredItem<JavaTopicDemoItem>> demos) {
        // Subtopic: biomes and dimensions. The current dimension selects which reward is delivered.
        register(registry, demos, 9, 1, (level, player) -> {
            boolean overworld = level.dimension().equals(net.minecraft.world.level.Level.OVERWORLD);
            player.addItem(new ItemStack(overworld ? Items.OAK_SAPLING : Items.ENDER_PEARL));
            feedback(player, "Dimension check selected the " + (overworld ? "Overworld" : "non-Overworld") + " reward.");
        });
        // Subtopic: structures and world generation. Build a small visible glass structure from a chosen origin.
        register(registry, demos, 9, 2, (level, player) -> {
            BlockPos origin = player.blockPosition().offset(3, 0, 3);
            for (int x = 0; x < 3; x++) {
                for (int z = 0; z < 3; z++) {
                    BlockPos pos = origin.offset(x, 0, z);
                    if (level.getBlockState(pos).isAir()) level.setBlock(pos, Blocks.GLASS.defaultBlockState(), 3);
                }
            }
        });
        // Subtopic: ore and block placement. Place one diamond ore block only in an empty space.
        register(registry, demos, 9, 3, (level, player) -> placeBlockInFront(level, player, Blocks.DIAMOND_ORE));
        // Subtopic: mob spawn conditions. Darkness is checked before a zombie is created.
        register(registry, demos, 9, 4, (level, player) -> {
            BlockPos spawnPos = player.blockPosition().offset(3, 0, 0);
            if (level.getMaxLocalRawBrightness(spawnPos) < 8) {
                var zombie = EntityType.ZOMBIE.create(level, EntitySpawnReason.SPAWN_ITEM_USE);
                if (zombie != null) {
                    zombie.snapTo(spawnPos.getX() + 0.5D, spawnPos.getY(), spawnPos.getZ() + 0.5D, player.getYRot(), 0.0F);
                    level.addFreshEntity(zombie);
                }
            } else {
                feedback(player, "The demo spawn condition failed: this location is too bright.");
            }
        });
        // Subtopic: procedural templates. Relative offsets build a simple three-block marker.
        register(registry, demos, 9, 5, (level, player) -> {
            BlockPos origin = player.blockPosition().offset(2, 0, 2);
            for (int offset = 0; offset < 3; offset++) {
                BlockPos piece = origin.offset(offset, 0, 0);
                if (level.getBlockState(piece).isAir()) level.setBlock(piece, Blocks.OAK_PLANKS.defaultBlockState(), 3);
            }
        });
        // Subtopic: recipes, tags, and loot tables. An item tag groups plank variants for one reward rule.
        register(registry, demos, 9, 6, (level, player) -> {
            ItemStack samplePlank = new ItemStack(Items.OAK_PLANKS);
            if (samplePlank.is(net.minecraft.tags.ItemTags.PLANKS)) {
                player.addItem(new ItemStack(Items.STICK, 4));
            }
        });
        // Subtopic: configuration. A mod config value controls a bounded reward count.
        register(registry, demos, 9, 7, (level, player) -> {
            int configured = Config.MAGIC_NUMBER.getAsInt();
            int rewardCount = Math.max(1, Math.min(4, configured));
            player.addItem(new ItemStack(Items.GOLD_NUGGET, rewardCount));
            feedback(player, "Config-controlled gold nugget count: " + rewardCount);
        });
    }

    // Subtopic group 10: client/server separation and networking.
    private static void registerClientServerNetworking(DeferredRegister.Items registry, List<DeferredItem<JavaTopicDemoItem>> demos) {
        // Subtopic: client-side and server-side logic. The base item runs its action only when it has ServerLevel.
        register(registry, demos, 10, 1, (level, player) -> {
            player.addItem(new ItemStack(Items.ENDER_PEARL));
            sparkle(level, player, ParticleTypes.HAPPY_VILLAGER, 3);
        });
        // Subtopic: network packets. Minecraft sends the player's item-use interaction to the server before this action runs.
        register(registry, demos, 10, 2, (level, player) -> {
            player.addItem(new ItemStack(Items.PAPER));
            feedback(player, "The server handled this item-use request received from the client.");
        });
        // Subtopic: synchronizing entity state. A server-spawned named boss is tracked and synchronized to clients.
        register(registry, demos, 10, 3, (level, player) -> {
            spawnMountainWarden(level, player);
            feedback(player, "The server created a tracked boss entity for nearby clients.");
        });
        // Subtopic: serializing data for transmission. Pack and unpack a block position as a long value.
        register(registry, demos, 10, 4, (level, player) -> {
            BlockPos original = player.blockPosition();
            long encoded = original.asLong();
            BlockPos decoded = BlockPos.of(encoded);
            level.sendParticles(ParticleTypes.END_ROD, decoded.getX() + 0.5D, decoded.getY() + 1.0D,
                    decoded.getZ() + 0.5D, 5, 0.1D, 0.1D, 0.1D, 0.01D);
            feedback(player, "Position round-trip: " + original.equals(decoded));
        });
        // Subtopic: server authority. Only this server-side action changes the player's health.
        register(registry, demos, 10, 5, (level, player) -> {
            player.setHealth(Math.min(player.getMaxHealth(), player.getHealth() + 2.0F));
            sparkle(level, player, ParticleTypes.HEART, 4);
        });
        // Subtopic: entity tracking. Adding this pig to ServerLevel makes Minecraft track it for nearby clients.
        register(registry, demos, 10, 6, (level, player) -> spawnNamedPig(level, player, "Tracked Pig"));
        // Subtopic: network errors and race conditions. Schedule work on the server thread and re-check the chunk.
        register(registry, demos, 10, 7, (level, player) -> {
            BlockPos pos = player.blockPosition().relative(player.getDirection());
            level.getServer().execute(() -> {
                if (level.hasChunkAt(pos) && level.getBlockState(pos).isAir()) {
                    level.setBlock(pos, Blocks.SEA_LANTERN.defaultBlockState(), 3);
                }
            });
        });
    }

    // Subtopic group 11: rendering, models, and animation.
    private static void registerRenderingAndAnimation(DeferredRegister.Items registry, List<DeferredItem<JavaTopicDemoItem>> demos) {
        // Subtopic: models and textures. Summon the Warden to see its existing model and texture in the world.
        register(registry, demos, 11, 1, JavaTopicDemoRegistry::spawnMountainWarden);
        // Subtopic: entity renderers. The renderer registration draws this spawned boss on the client.
        register(registry, demos, 11, 2, JavaTopicDemoRegistry::spawnMountainWarden);
        // Subtopic: render states. The spawned entity is converted to LivingEntityRenderState by its renderer.
        register(registry, demos, 11, 3, JavaTopicDemoRegistry::spawnMountainWarden);
        // Subtopic: rotation, scaling, and translation. The Warden renderer applies these transforms visibly.
        register(registry, demos, 11, 4, JavaTopicDemoRegistry::spawnMountainWarden);
        // Subtopic: matrices and transformations. PoseStack matrix operations are used by the Warden renderer.
        register(registry, demos, 11, 5, JavaTopicDemoRegistry::spawnMountainWarden);
        // Subtopic: animation interpolation. The renderer uses interpolated age for the pulsing and bobbing motion.
        register(registry, demos, 11, 6, JavaTopicDemoRegistry::spawnMountainWarden);
        // Subtopic: particles and visual effects. Send synchronized critical-hit particles around the player.
        register(registry, demos, 11, 7, (level, player) -> sparkle(level, player, ParticleTypes.CRIT, 12));
        // Subtopic: sounds. Play a positional sound when the player activates this item.
        register(registry, demos, 11, 8, (level, player) -> {
            player.playSound(SoundEvents.EXPERIENCE_ORB_PICKUP, 1.0F, 0.8F);
            sparkle(level, player, ParticleTypes.NOTE, 3);
        });
    }

    // Subtopic group 12: files, data, and persistence.
    private static void registerFilesAndPersistence(DeferredRegister.Items registry, List<DeferredItem<JavaTopicDemoItem>> demos) {
        // Subtopic: file and resource reading. Read a mod resource and report its real byte count.
        register(registry, demos, 12, 1, (level, player) -> {
            try (InputStream input = JavaTopicDemoRegistry.class.getResourceAsStream("/assets/examplemod20/lang/en_us.json")) {
                if (input == null) feedback(player, "The language resource was not found.");
                else feedback(player, "Read " + input.readAllBytes().length + " bytes from the mod language resource.");
            } catch (IOException exception) {
                feedback(player, "Resource read failed: " + exception.getClass().getSimpleName());
            }
        });
        // Subtopic: JSON configuration. Parse a JSON value and use it to determine the actual reward count.
        register(registry, demos, 12, 2, (level, player) -> {
            int count = JsonParser.parseString("{\"rewardCount\":3}").getAsJsonObject()
                    .get("rewardCount").getAsInt();
            player.addItem(new ItemStack(Items.EMERALD, count));
            feedback(player, "JSON configured an emerald reward count of " + count + ".");
        });
        // Subtopic: saving world data. Custom item data is saved with this reward in the player's saved inventory.
        register(registry, demos, 12, 3, (level, player) -> {
            ItemStack savedToken = new ItemStack(Items.PAPER);
            CompoundTag savedData = new CompoundTag();
            savedData.putInt("uses", 1);
            CustomData.set(DataComponents.CUSTOM_DATA, savedToken, savedData);
            player.addItem(savedToken);
            feedback(player, "The token's custom data will be saved with the world inventory.");
        });
        // Subtopic: NBT and entity serialization. Store a phase value in a compound tag component.
        register(registry, demos, 12, 4, (level, player) -> {
            CompoundTag tag = new CompoundTag();
            tag.putInt("phase", 2);
            ItemStack token = new ItemStack(Items.PAPER);
            CustomData.set(DataComponents.CUSTOM_DATA, token, tag);
            player.addItem(token);
        });
        // Subtopic: saved-data versioning. Migrate an old tag version before storing the updated component.
        register(registry, demos, 12, 5, (level, player) -> {
            CompoundTag tag = new CompoundTag();
            tag.putInt("version", 1);
            if (tag.getIntOr("version", 0) < 2) {
                tag.putInt("uses", tag.getIntOr("uses", 0));
                tag.putInt("version", 2);
            }
            ItemStack versioned = new ItemStack(Items.PAPER);
            CustomData.set(DataComponents.CUSTOM_DATA, versioned, tag);
            player.addItem(versioned);
            feedback(player, "Migrated demo save data to version " + tag.getIntOr("version", 0) + ".");
        });
        // Subtopic: input validation. Clamp an unsafe value before it changes the reward count.
        register(registry, demos, 12, 6, (level, player) -> {
            int requested = -5;
            int validated = Math.max(1, Math.min(16, requested));
            player.addItem(new ItemStack(Items.GOLD_NUGGET, validated));
            feedback(player, "Validated reward count: " + validated);
        });
    }

    // Subtopic group 13: functional Java features.
    private static void registerFunctionalJava(DeferredRegister.Items registry, List<DeferredItem<JavaTopicDemoItem>> demos) {
        // Subtopic: lambda expressions. This lambda is the executable reward action for the item.
        register(registry, demos, 13, 1, (level, player) -> {
            Consumer<Player> reward = user -> user.addItem(new ItemStack(Items.APPLE));
            reward.accept(player);
        });
        // Subtopic: functional interfaces. Predicate<Player> stores the rule used to accept a player.
        register(registry, demos, 13, 2, (level, player) -> {
            Predicate<Player> alive = Player::isAlive;
            if (alive.test(player)) sparkle(level, player, ParticleTypes.HEART, 4);
        });
        // Subtopic: Stream API. Filter and sort players, then mark the nearest living player.
        register(registry, demos, 13, 3, (level, player) -> {
            List<Player> livingPlayers = level.players().stream().filter(Player::isAlive).map(candidate -> (Player) candidate).toList();
            livingPlayers.stream().min(Comparator.comparingDouble(candidate -> candidate.distanceTo(player)))
                    .ifPresent(candidate -> sparkle(level, candidate, ParticleTypes.HAPPY_VILLAGER, 4));
        });
        // Subtopic: Predicate, Function, Supplier, and Consumer. Each interface performs one part of a reward pipeline.
        register(registry, demos, 13, 4, (level, player) -> {
            Predicate<Player> allowed = Player::isAlive;
            Function<Player, UUID> idOf = Player::getUUID;
            Supplier<ItemStack> createReward = () -> new ItemStack(Items.EMERALD);
            Consumer<ItemStack> deliver = player::addItem;
            if (allowed.test(player)) {
                UUID playerId = idOf.apply(player);
                deliver.accept(createReward.get());
                feedback(player, "Functional pipeline delivered a reward to " + playerId + ".");
            }
        });
        // Subtopic: method references. Reuse Player.addItem as the action for each reward stack.
        register(registry, demos, 13, 5, (level, player) -> {
            List<ItemStack> rewards = List.of(new ItemStack(Items.BREAD), new ItemStack(Items.TORCH));
            rewards.forEach(player::addItem);
        });
    }

    // Subtopic group 14: threads and concurrency.
    private static void registerConcurrency(DeferredRegister.Items registry, List<DeferredItem<JavaTopicDemoItem>> demos) {
        // Subtopic: threads of execution. Compute plain data on a worker, then return to the server thread for feedback.
        register(registry, demos, 14, 1, (level, player) -> {
            var server = level.getServer();
            Thread worker = new Thread(() -> {
                int result = 20 + 22;
                server.execute(() -> feedback(player, "Worker-thread calculation returned " + result + "."));
            }, "java-demo-worker");
            worker.start();
        });
        // Subtopic: the main game thread. Schedule the world change through the server executor.
        register(registry, demos, 14, 2, (level, player) -> {
            var server = level.getServer();
            BlockPos pos = player.blockPosition().relative(player.getDirection());
            server.execute(() -> {
                if (level.hasChunkAt(pos) && level.getBlockState(pos).isAir()) {
                    level.setBlock(pos, Blocks.LANTERN.defaultBlockState(), 3);
                }
            });
        });
        // Subtopic: asynchronous operations. Compute a result asynchronously and schedule its visible use safely.
        register(registry, demos, 14, 3, (level, player) -> CompletableFuture.supplyAsync(() -> 6 * 7)
                .thenAccept(result -> level.getServer().execute(() -> {
                    sparkle(level, player, ParticleTypes.END_ROD, result / 7);
                    feedback(player, "Async calculation: " + result);
                })));
        // Subtopic: CompletableFuture. Chain a completion stage and resume on the server executor.
        register(registry, demos, 14, 4, (level, player) -> CompletableFuture.completedFuture("future complete")
                .thenApply(String::toUpperCase)
                .thenAccept(message -> level.getServer().execute(() -> feedback(player, message))));
        // Subtopic: synchronization and race conditions. AtomicInteger safely updates a shared counter.
        register(registry, demos, 14, 5, (level, player) -> {
            int count = DemoSingleton.INSTANCE.nextUse();
            sparkle(level, player, ParticleTypes.CRIT, Math.min(count, 8));
            feedback(player, "Atomic counter value: " + count);
        });
        // Subtopic: safe world access. Read and mutate a block only inside a server-thread task.
        register(registry, demos, 14, 6, (level, player) -> {
            var server = level.getServer();
            BlockPos pos = player.blockPosition().above();
            server.execute(() -> {
                if (level.hasChunkAt(pos)) {
                    boolean empty = level.getBlockState(pos).isAir();
                    feedback(player, "Server-thread world check: block is air = " + empty);
                }
            });
        });
    }
}
