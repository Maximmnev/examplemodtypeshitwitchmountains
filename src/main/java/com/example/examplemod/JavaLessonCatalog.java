package com.example.examplemod;

import net.minecraft.core.component.DataComponents;
import net.minecraft.network.chat.Component;
import net.minecraft.world.item.CreativeModeTab;
import net.minecraft.world.item.Item;
import net.minecraft.world.item.ItemStack;

import java.util.ArrayList;
import java.util.HashMap;
import java.util.List;
import java.util.Map;

// Subtopic: Java collections and data-driven catalogs. This class groups one
// visible lesson-card object for every subtopic in the 14 requested sections.
public final class JavaLessonCatalog {
    private static final List<JavaLesson> LESSONS = createLessons();
    private static final Map<String, JavaLesson> LESSONS_BY_CARD_TITLE = indexLessons();

    private JavaLessonCatalog() {
        // Prevent construction: the catalog is shared static lesson data.
    }

    // Add one uniquely named card stack per lesson to the in-game creative tab.
    public static void addLessonCards(CreativeModeTab.Output output, Item cardItem) {
        for (JavaLesson lesson : LESSONS) {
            ItemStack card = new ItemStack(cardItem);
            card.set(DataComponents.CUSTOM_NAME, Component.literal(lesson.cardTitle()));
            output.accept(card);
        }
    }

    // Resolve a card's custom display name back to its lesson when the player uses it.
    public static JavaLesson findLesson(ItemStack stack) {
        Component customName = stack.get(DataComponents.CUSTOM_NAME);
        return customName == null ? null : LESSONS_BY_CARD_TITLE.get(customName.getString());
    }

    // Let the executable demo items reuse the lesson title for their own item names.
    public static JavaLesson getLesson(int sectionNumber, int lessonNumber) {
        for (JavaLesson lesson : LESSONS) {
            if (lesson.sectionNumber() == sectionNumber && lesson.lessonNumber() == lessonNumber) {
                return lesson;
            }
        }
        throw new IllegalArgumentException("No lesson " + sectionNumber + "." + lessonNumber);
    }

    // Build an immutable ordered list so creative-tab display order stays predictable.
    private static List<JavaLesson> createLessons() {
        List<JavaLesson> lessons = new ArrayList<>();
        addJavaFundamentals(lessons);
        addObjectOrientedProgramming(lessons);
        addCollectionsAndStructures(lessons);
        addAlgorithmsAndMath(lessons);
        addDesignPatterns(lessons);
        addEventsAndLifecycle(lessons);
        addEntitiesAndAi(lessons);
        addBlocksItemsAndInventories(lessons);
        addWorldGeneration(lessons);
        addClientServerNetworking(lessons);
        addRenderingAndAnimation(lessons);
        addFilesAndPersistence(lessons);
        addFunctionalJava(lessons);
        addConcurrency(lessons);
        return List.copyOf(lessons);
    }

    // Use the card title as a stable lookup key for the item-use demonstration.
    private static Map<String, JavaLesson> indexLessons() {
        Map<String, JavaLesson> lessonsByTitle = new HashMap<>();
        for (JavaLesson lesson : LESSONS) {
            lessonsByTitle.put(lesson.cardTitle(), lesson);
        }
        return Map.copyOf(lessonsByTitle);
    }

    // Subtopic group 1: Java language fundamentals.
    private static void addJavaFundamentals(List<JavaLesson> lessons) {
        // Subtopic: variables and types.
        lessons.add(new JavaLesson(1, 1, "Java Fundamentals", "Variables and types", "double health = 120.0;", "A boss stores its current health in a typed number."));
        // Subtopic: operators and expressions.
        lessons.add(new JavaLesson(1, 2, "Java Fundamentals", "Operators and expressions", "double damage = baseDamage * 1.25;", "A damage expression applies a 25 percent bonus."));
        // Subtopic: conditions.
        lessons.add(new JavaLesson(1, 3, "Java Fundamentals", "Conditions", "if (target != null) attack(target);", "Only attack when the boss has a target."));
        // Subtopic: loops.
        lessons.add(new JavaLesson(1, 4, "Java Fundamentals", "Loops", "for (int i = 0; i < 5; i++) spawnParticle();", "Create five particles for one attack effect."));
        // Subtopic: methods.
        lessons.add(new JavaLesson(1, 5, "Java Fundamentals", "Methods", "void roar() { playRoarSound(); }", "Call a named action when the boss begins its roar."));
        // Subtopic: arrays and strings.
        lessons.add(new JavaLesson(1, 6, "Java Fundamentals", "Arrays and strings", "String[] phases = {\"idle\", \"attack\"};", "Store the names of two simple boss phases."));
        // Subtopic: enumerations.
        lessons.add(new JavaLesson(1, 7, "Java Fundamentals", "Enumerations", "enum BossPhase { IDLE, ATTACK }", "Represent the boss phase with one of a fixed set of values."));
        // Subtopic: records and immutable data.
        lessons.add(new JavaLesson(1, 8, "Java Fundamentals", "Records", "record Loot(String itemId, int count) {}", "Describe one loot drop as a small immutable data object."));
        // Subtopic: null and Optional.
        lessons.add(new JavaLesson(1, 9, "Java Fundamentals", "Null and Optional", "Optional<Player> target = Optional.ofNullable(findTarget());", "Represent the possibility that no player target was found."));
        // Subtopic: scope and access modifiers.
        lessons.add(new JavaLesson(1, 10, "Java Fundamentals", "Scope and access modifiers", "private int health; public int getHealth() { return health; }", "Keep health private and expose it through a public getter."));
    }

    // Subtopic group 2: object-oriented programming.
    private static void addObjectOrientedProgramming(List<JavaLesson> lessons) {
        // Subtopic: classes and objects.
        lessons.add(new JavaLesson(2, 1, "Object-Oriented Programming", "Classes and objects", "class Warden { int health = 120; }", "Create a Warden object from a class blueprint."));
        // Subtopic: constructors.
        lessons.add(new JavaLesson(2, 2, "Object-Oriented Programming", "Constructors", "Warden(int health) { this.health = health; }", "Pass the starting health when creating a boss object."));
        // Subtopic: encapsulation.
        lessons.add(new JavaLesson(2, 3, "Object-Oriented Programming", "Encapsulation", "private int health; void hurt(int damage) { health -= damage; }", "Change boss health through its own controlled method."));
        // Subtopic: inheritance.
        lessons.add(new JavaLesson(2, 4, "Object-Oriented Programming", "Inheritance", "class Warden extends Monster { }", "Reuse the base mob behavior provided by Monster."));
        // Subtopic: interfaces and abstract classes.
        lessons.add(new JavaLesson(2, 5, "Object-Oriented Programming", "Interfaces and abstract classes", "interface BossAttack { void perform(); }", "Define a shared contract for different boss attacks."));
        // Subtopic: polymorphism.
        lessons.add(new JavaLesson(2, 6, "Object-Oriented Programming", "Polymorphism", "Mob boss = new MountainBossEntity(type, level);", "Use a boss through the common Mob type."));
        // Subtopic: object composition.
        lessons.add(new JavaLesson(2, 7, "Object-Oriented Programming", "Object composition", "class Boss { final BossStats stats; }", "Give the boss a separate object that owns its stats."));
    }

    // Subtopic group 3: collections and data structures.
    private static void addCollectionsAndStructures(List<JavaLesson> lessons) {
        // Subtopic: List.
        lessons.add(new JavaLesson(3, 1, "Collections and Data Structures", "List", "List<Player> targets = new ArrayList<>();", "Keep an ordered list of players detected by a boss."));
        // Subtopic: Set.
        lessons.add(new JavaLesson(3, 2, "Collections and Data Structures", "Set", "Set<UUID> seen = new HashSet<>();", "Track unique player IDs without recording one twice."));
        // Subtopic: Map.
        lessons.add(new JavaLesson(3, 3, "Collections and Data Structures", "Map", "Map<UUID, Integer> scores = new HashMap<>();", "Associate each player ID with a score."));
        // Subtopic: queues and stacks.
        lessons.add(new JavaLesson(3, 4, "Collections and Data Structures", "Queues and stacks", "Queue<String> attacks = new ArrayDeque<>();", "Queue boss attacks so the next scheduled action runs first."));
        // Subtopic: HashMap and HashSet.
        lessons.add(new JavaLesson(3, 5, "Collections and Data Structures", "HashMap and HashSet", "Map<String, Integer> cooldowns = new HashMap<>();", "Look up an attack cooldown quickly by its name."));
        // Subtopic: generics.
        lessons.add(new JavaLesson(3, 6, "Collections and Data Structures", "Generics", "class Slot<T> { T item; }", "Use one typed inventory-slot class for different item types."));
        // Subtopic: trees and graphs.
        lessons.add(new JavaLesson(3, 7, "Collections and Data Structures", "Trees and graphs", "Map<BlockPos, List<BlockPos>> paths = new HashMap<>();", "Represent connected block positions as a pathfinding graph."));
    }

    // Subtopic group 4: algorithms and mathematics.
    private static void addAlgorithmsAndMath(List<JavaLesson> lessons) {
        // Subtopic: searching and sorting.
        lessons.add(new JavaLesson(4, 1, "Algorithms and Mathematics", "Searching and sorting", "players.sort(Comparator.comparingDouble(p -> p.distanceTo(boss)));", "Sort nearby players so the closest one is considered first."));
        // Subtopic: random number generation.
        lessons.add(new JavaLesson(4, 2, "Algorithms and Mathematics", "Random number generation", "int attack = level.getRandom().nextInt(3);", "Choose one of three boss attacks at random."));
        // Subtopic: coordinates and distances.
        lessons.add(new JavaLesson(4, 3, "Algorithms and Mathematics", "Coordinates and distances", "double distance = Math.sqrt(dx * dx + dy * dy + dz * dz);", "Measure how far a player is from the boss."));
        // Subtopic: vectors and directions.
        lessons.add(new JavaLesson(4, 4, "Algorithms and Mathematics", "Vectors and directions", "Vec3 direction = target.subtract(origin).normalize();", "Get a unit direction vector for a projectile."));
        // Subtopic: collision and hit detection.
        lessons.add(new JavaLesson(4, 5, "Algorithms and Mathematics", "Collision and hit detection", "boolean hit = hitBox.contains(projectile.position());", "Check whether a projectile point lies inside a hit box."));
        // Subtopic: pathfinding algorithms.
        lessons.add(new JavaLesson(4, 6, "Algorithms and Mathematics", "Pathfinding algorithms", "Queue<BlockPos> open = new ArrayDeque<>();", "Use a queue as the frontier for a simple breadth-first search."));
        // Subtopic: procedural generation.
        lessons.add(new JavaLesson(4, 7, "Algorithms and Mathematics", "Procedural generation", "BlockPos pos = origin.offset(randomX, 0, randomZ);", "Calculate a repeatable candidate position for a structure piece."));
        // Subtopic: optimization of repeated calculations.
        lessons.add(new JavaLesson(4, 8, "Algorithms and Mathematics", "Optimization", "if (tickCount % 20 == 0) updateTarget();", "Recalculate a costly target choice once per second instead of every tick."));
    }

    // Subtopic group 5: object-oriented design patterns.
    private static void addDesignPatterns(List<JavaLesson> lessons) {
        // Subtopic: Factory pattern.
        lessons.add(new JavaLesson(5, 1, "Design Patterns", "Factory pattern", "Entity entity = type.create(level, EntitySpawnReason.SPAWN_ITEM_USE);", "Create a mob through its registered entity type."));
        // Subtopic: Builder pattern.
        lessons.add(new JavaLesson(5, 2, "Design Patterns", "Builder pattern", "Item.Properties props = new Item.Properties().stacksTo(1);", "Configure an item by chaining property-setting methods."));
        // Subtopic: Strategy pattern.
        lessons.add(new JavaLesson(5, 3, "Design Patterns", "Strategy pattern", "BossAttack attack = new SlamAttack();", "Swap one boss attack implementation for another."));
        // Subtopic: Observer pattern and events.
        lessons.add(new JavaLesson(5, 4, "Design Patterns", "Observer pattern and events", "eventBus.addListener(this::onBossDeath);", "React to a boss-death event without polling every tick."));
        // Subtopic: state machines.
        lessons.add(new JavaLesson(5, 5, "Design Patterns", "State machines", "phase = health < maxHealth / 2 ? Phase.ANGRY : Phase.CALM;", "Switch the boss to an angry phase below half health."));
        // Subtopic: Singleton pattern.
        lessons.add(new JavaLesson(5, 6, "Design Patterns", "Singleton pattern", "private static final BossRegistry INSTANCE = new BossRegistry();", "Share one immutable registry helper instead of many copies."));
        // Subtopic: dependency injection.
        lessons.add(new JavaLesson(5, 7, "Design Patterns", "Dependency injection", "BossController(BossAttack attack) { this.attack = attack; }", "Pass the chosen attack into the controller instead of constructing it there."));
        // Subtopic: SOLID and separation of responsibilities.
        lessons.add(new JavaLesson(5, 8, "Design Patterns", "SOLID and separation of responsibilities", "class BossLootTable { Loot getDrop(RandomSource random) { return choose(random); } }", "Keep loot selection separate from movement and combat logic."));
    }

    // Subtopic group 6: events and the game lifecycle.
    private static void addEventsAndLifecycle(List<JavaLesson> lessons) {
        // Subtopic: event-driven programming.
        lessons.add(new JavaLesson(6, 1, "Events and Game Lifecycle", "Event-driven programming", "NeoForge.EVENT_BUS.addListener(this::onBlockBreak);", "Run mod logic in response to a block-break event."));
        // Subtopic: event handlers.
        lessons.add(new JavaLesson(6, 2, "Events and Game Lifecycle", "Event handlers", "void onBlockBreak(BlockEvent.BreakEvent event) { }", "Inspect the player and block in a break-event callback."));
        // Subtopic: listener registration.
        lessons.add(new JavaLesson(6, 3, "Events and Game Lifecycle", "Listener registration", "modBus.addListener(this::registerAttributes);", "Subscribe the boss-attribute setup method during mod loading."));
        // Subtopic: ticks and periodic updates.
        lessons.add(new JavaLesson(6, 4, "Events and Game Lifecycle", "Ticks and periodic updates", "if (tickCount % 20 == 0) chooseNextAttack();", "Run a boss decision once per second at 20 game ticks per second."));
        // Subtopic: mod, world, and entity lifecycles.
        lessons.add(new JavaLesson(6, 5, "Events and Game Lifecycle", "Mod, world, and entity lifecycles", "void onAddedToLevel() { startBossTracking(); }", "Start tracking when a boss enters a world."));
        // Subtopic: task priorities.
        lessons.add(new JavaLesson(6, 6, "Events and Game Lifecycle", "Task priorities", "goalSelector.addGoal(1, new MeleeAttackGoal(this, 1.0, false));", "Give melee pursuit higher priority than idle wandering."));
        // Subtopic: cancelling or modifying default behavior.
        lessons.add(new JavaLesson(6, 7, "Events and Game Lifecycle", "Cancelling or modifying default behavior", "if (event.getState().is(Blocks.STONE)) event.setCanceled(true);", "Cancel a matching block-break event to protect a demo block."));
    }

    // Subtopic group 7: entities, artificial intelligence, and game balance.
    private static void addEntitiesAndAi(List<JavaLesson> lessons) {
        // Subtopic: custom entities.
        lessons.add(new JavaLesson(7, 1, "Entities, AI, and Game Balance", "Custom entities", "class Warden extends Monster { }", "Create a hostile mob using Minecraft's Monster base class."));
        // Subtopic: entity attributes.
        lessons.add(new JavaLesson(7, 2, "Entities, AI, and Game Balance", "Entity attributes", "builder.add(Attributes.MAX_HEALTH, 120.0);", "Give a boss more health than an ordinary mob."));
        // Subtopic: AI goals and tasks.
        lessons.add(new JavaLesson(7, 3, "Entities, AI, and Game Balance", "AI goals and tasks", "goalSelector.addGoal(0, new FloatGoal(this));", "Add a movement goal that helps a mob stay afloat."));
        // Subtopic: target selection and tracking.
        lessons.add(new JavaLesson(7, 4, "Entities, AI, and Game Balance", "Target selection and tracking", "targetSelector.addGoal(1, new NearestAttackableTargetGoal<>(this, Player.class, true));", "Choose a visible nearby player as the boss target."));
        // Subtopic: melee and ranged attacks.
        lessons.add(new JavaLesson(7, 5, "Entities, AI, and Game Balance", "Melee and ranged attacks", "goalSelector.addGoal(1, new MeleeAttackGoal(this, 1.0, false));", "Make a hostile mob close distance and attack with melee."));
        // Subtopic: boss states and phases.
        lessons.add(new JavaLesson(7, 6, "Entities, AI, and Game Balance", "Boss states and phases", "if (health < maxHealth / 2) phase = Phase.ANGRY;", "Switch to a faster boss phase below half health."));
        // Subtopic: effects, resistances, and damage reactions.
        lessons.add(new JavaLesson(7, 7, "Entities, AI, and Game Balance", "Effects and damage reactions", "if (isOnFire()) clearFire();", "React to fire damage with a custom defensive rule."));
        // Subtopic: rewards and loot tables.
        lessons.add(new JavaLesson(7, 8, "Entities, AI, and Game Balance", "Rewards and loot tables", "ItemStack reward = new ItemStack(Items.DIAMOND);", "Choose a reward item to drop when the boss is defeated."));
    }

    // Subtopic group 8: blocks, items, and inventories.
    private static void addBlocksItemsAndInventories(List<JavaLesson> lessons) {
        // Subtopic: registering blocks and items.
        lessons.add(new JavaLesson(8, 1, "Blocks, Items, and Inventories", "Registering blocks and items", "ITEMS.registerSimpleItem(\"crystal_shard\");", "Register a custom crystal item that appears in the item registry."));
        // Subtopic: block properties.
        lessons.add(new JavaLesson(8, 2, "Blocks, Items, and Inventories", "Block properties", "BlockBehaviour.Properties.of().strength(2.0F);", "Set how long a custom stone block takes to break."));
        // Subtopic: item use behavior.
        lessons.add(new JavaLesson(8, 3, "Blocks, Items, and Inventories", "Item use behavior", "public InteractionResult use(Level level, Player player, InteractionHand hand)", "Make a wand perform an action when the player uses it."));
        // Subtopic: inventories and slots.
        lessons.add(new JavaLesson(8, 4, "Blocks, Items, and Inventories", "Inventories and slots", "ItemStack slot = inventory.getItem(0);", "Read the first slot in a chest or machine inventory."));
        // Subtopic: recipes and crafting.
        lessons.add(new JavaLesson(8, 5, "Blocks, Items, and Inventories", "Recipes and crafting", "output.accept(new ItemStack(ModItems.CRYSTAL.get()));", "Define the item produced by a crafting recipe."));
        // Subtopic: durability, effects, and enchantments.
        lessons.add(new JavaLesson(8, 6, "Blocks, Items, and Inventories", "Durability, effects, and enchantments", "new Item.Properties().durability(250);", "Give a pickaxe a limited number of uses."));
        // Subtopic: interactions with blocks and players.
        lessons.add(new JavaLesson(8, 7, "Blocks, Items, and Inventories", "Interactions with blocks and players", "InteractionResult useWithoutItem(BlockState state, Level level, BlockPos pos)", "Open a machine when a player clicks its block without holding an item."));
    }

    // Subtopic group 9: world and content generation.
    private static void addWorldGeneration(List<JavaLesson> lessons) {
        // Subtopic: biomes and dimensions.
        lessons.add(new JavaLesson(9, 1, "World and Content Generation", "Biomes and dimensions", "if (level.dimension() == Level.OVERWORLD)", "Restrict a feature to the Overworld dimension."));
        // Subtopic: structures and world generation.
        lessons.add(new JavaLesson(9, 2, "World and Content Generation", "Structures and world generation", "placeStructure(level, origin);", "Place a small ruin at a selected world-generation position."));
        // Subtopic: ore and block placement.
        lessons.add(new JavaLesson(9, 3, "World and Content Generation", "Ore and block placement", "level.setBlock(pos, ModBlocks.CRYSTAL_ORE.defaultBlockState(), 3);", "Place a custom ore block at a generated position."));
        // Subtopic: mob spawn conditions.
        lessons.add(new JavaLesson(9, 4, "World and Content Generation", "Mob spawn conditions", "if (level.getMaxLocalRawBrightness(pos) < 8) spawnMob();", "Allow a hostile mob to spawn only in dark locations."));
        // Subtopic: procedural templates.
        lessons.add(new JavaLesson(9, 5, "World and Content Generation", "Procedural templates", "BlockPos piece = origin.offset(randomX, 0, randomZ);", "Place a room piece at an offset from a structure origin."));
        // Subtopic: recipes, tags, and loot tables.
        lessons.add(new JavaLesson(9, 6, "World and Content Generation", "Recipes, tags, and loot tables", "if (stack.is(ModTags.Items.CRYSTALS)) unlockRecipe();", "Use an item tag so several crystals count for one recipe."));
        // Subtopic: configuration of generated content.
        lessons.add(new JavaLesson(9, 7, "World and Content Generation", "Configuration", "int attempts = config.oreAttempts().get();", "Let a config value control how often ore generates."));
    }

    // Subtopic group 10: client/server separation and networking.
    private static void addClientServerNetworking(List<JavaLesson> lessons) {
        // Subtopic: client-side and server-side logic.
        lessons.add(new JavaLesson(10, 1, "Client, Server, and Networking", "Client-side and server-side logic", "if (level.isClientSide()) renderParticles();", "Draw particles on the client while the server owns game rules."));
        // Subtopic: network packets.
        lessons.add(new JavaLesson(10, 2, "Client, Server, and Networking", "Network packets", "CHANNEL.sendToServer(new ActivateWandPacket(pos));", "Send a wand activation request from the client to the server."));
        // Subtopic: synchronizing entity state.
        lessons.add(new JavaLesson(10, 3, "Client, Server, and Networking", "Synchronizing entity state", "entityData.set(BOSS_PHASE, phase.ordinal());", "Synchronize a boss phase so clients can display the right animation."));
        // Subtopic: serializing data for transmission.
        lessons.add(new JavaLesson(10, 4, "Client, Server, and Networking", "Serialization for transmission", "buffer.writeInt(attackPower);", "Encode an attack value in a network packet."));
        // Subtopic: server authority.
        lessons.add(new JavaLesson(10, 5, "Client, Server, and Networking", "Server authority", "if (!level.isClientSide()) target.hurt(source, damage);", "Apply damage on the server to keep multiplayer results consistent."));
        // Subtopic: tracking which players can see entities.
        lessons.add(new JavaLesson(10, 6, "Client, Server, and Networking", "Entity tracking", "if (player.distanceTo(entity) < trackingRange) addViewer(player);", "Only send boss updates to players tracking the entity."));
        // Subtopic: network errors and race conditions.
        lessons.add(new JavaLesson(10, 7, "Client, Server, and Networking", "Network errors and race conditions", "if (level.hasChunkAt(pos)) scheduleOnServer(() -> useBlock(pos));", "Check that a chunk is available before a delayed server action."));
    }

    // Subtopic group 11: rendering, models, and animation.
    private static void addRenderingAndAnimation(List<JavaLesson> lessons) {
        // Subtopic: models and textures.
        lessons.add(new JavaLesson(11, 1, "Rendering and Animation", "Models and textures", "Identifier texture = Identifier.fromNamespaceAndPath(MOD_ID, \"textures/entity/warden.png\");", "Choose the texture image used for the boss model."));
        // Subtopic: entity renderers.
        lessons.add(new JavaLesson(11, 2, "Rendering and Animation", "Entity renderers", "EntityRenderers.register(type, WardenRenderer::new);", "Connect a registered mob type to its client renderer."));
        // Subtopic: render states.
        lessons.add(new JavaLesson(11, 3, "Rendering and Animation", "Render states", "LivingEntityRenderState state = new LivingEntityRenderState();", "Pass the entity's display data to the rendering code."));
        // Subtopic: rotation, scaling, and translation.
        lessons.add(new JavaLesson(11, 4, "Rendering and Animation", "Rotation, scaling, and translation", "poseStack.translate(0.0F, 1.0F, 0.0F);", "Move the model upward before drawing it."));
        // Subtopic: matrices and transformations.
        lessons.add(new JavaLesson(11, 5, "Rendering and Animation", "Matrices and transformations", "poseStack.mulPose(Axis.YP.rotationDegrees(90.0F));", "Rotate the model to face another direction."));
        // Subtopic: animation interpolation.
        lessons.add(new JavaLesson(11, 6, "Rendering and Animation", "Animation interpolation", "float x = Mth.lerp(partialTick, previousX, currentX);", "Smoothly draw a moving boss between game ticks."));
        // Subtopic: particles and visual effects.
        lessons.add(new JavaLesson(11, 7, "Rendering and Animation", "Particles and visual effects", "level.addParticle(ParticleTypes.CRIT, x, y, z, 0, 0, 0);", "Show a brief hit particle when an attack connects."));
        // Subtopic: sounds.
        lessons.add(new JavaLesson(11, 8, "Rendering and Animation", "Sounds", "level.playSound(null, pos, roarSound, SoundSource.HOSTILE);", "Play a boss roar at its world position."));
    }

    // Subtopic group 12: files, data, and persistence.
    private static void addFilesAndPersistence(List<JavaLesson> lessons) {
        // Subtopic: file and resource reading.
        lessons.add(new JavaLesson(12, 1, "Files, Data, and Persistence", "File and resource reading", "try (var reader = Files.newBufferedReader(path)) { read(reader); }", "Read a small external data file for a custom structure."));
        // Subtopic: JSON configuration.
        lessons.add(new JavaLesson(12, 2, "Files, Data, and Persistence", "JSON configuration", "int maxHealth = json.get(\"maxHealth\").getAsInt();", "Load the boss health setting from a JSON configuration."));
        // Subtopic: saving world data.
        lessons.add(new JavaLesson(12, 3, "Files, Data, and Persistence", "Saving world data", "dataStorage.computeIfAbsent(factory, \"boss_progress\");", "Keep the defeated-boss record in the saved world."));
        // Subtopic: NBT and entity serialization.
        lessons.add(new JavaLesson(12, 4, "Files, Data, and Persistence", "NBT and entity serialization", "tag.putInt(\"phase\", phase);", "Write the boss phase into its save data."));
        // Subtopic: saved-data versioning.
        lessons.add(new JavaLesson(12, 5, "Files, Data, and Persistence", "Saved-data versioning", "if (version < CURRENT_VERSION) migrate(tag);", "Upgrade older boss-progress data when the mod format changes."));
        // Subtopic: input validation.
        lessons.add(new JavaLesson(12, 6, "Files, Data, and Persistence", "Input validation", "if (damage < 0) throw new IllegalArgumentException();", "Reject a negative damage value from a config or packet."));
    }

    // Subtopic group 13: functional Java features.
    private static void addFunctionalJava(List<JavaLesson> lessons) {
        // Subtopic: lambda expressions.
        lessons.add(new JavaLesson(13, 1, "Functional Java", "Lambda expressions", "entity -> entity.isAlive()", "Filter out defeated mobs with a short predicate expression."));
        // Subtopic: functional interfaces.
        lessons.add(new JavaLesson(13, 2, "Functional Java", "Functional interfaces", "Predicate<LivingEntity> targetable = entity -> entity.isAlive();", "Represent the rule for whether a mob can be targeted."));
        // Subtopic: Stream API.
        lessons.add(new JavaLesson(13, 3, "Functional Java", "Stream API", "players.stream().filter(Player::isAlive).toList();", "Build a list containing only living players."));
        // Subtopic: Predicate, Function, Supplier, and Consumer.
        lessons.add(new JavaLesson(13, 4, "Functional Java", "Predicate, Function, Supplier, and Consumer", "Predicate<Entity> p = e -> e.isAlive(); Function<Entity, UUID> id = Entity::getUUID; Supplier<ItemStack> s = () -> new ItemStack(Items.DIAMOND); Consumer<ItemStack> c = stack -> player.addItem(stack);", "Filter a live entity, map it to its ID, create a reward, and pass the reward to a consumer."));
        // Subtopic: method references.
        lessons.add(new JavaLesson(13, 5, "Functional Java", "Method references", "Function<Entity, UUID> id = Entity::getUUID;", "Use the existing getUUID method as a function for each entity."));
    }

    // Subtopic group 14: threads and concurrency.
    private static void addConcurrency(List<JavaLesson> lessons) {
        // Subtopic: threads of execution.
        lessons.add(new JavaLesson(14, 1, "Threads and Concurrency", "Threads of execution", "Thread worker = new Thread(this::loadStructureData);", "Read optional structure data away from the game thread."));
        // Subtopic: the main game thread.
        lessons.add(new JavaLesson(14, 2, "Threads and Concurrency", "The main game thread", "server.execute(() -> level.setBlock(pos, state, 3));", "Schedule a world change on the server thread."));
        // Subtopic: asynchronous operations.
        lessons.add(new JavaLesson(14, 3, "Threads and Concurrency", "Asynchronous operations", "CompletableFuture.supplyAsync(this::readFile, ioExecutor);", "Load a large data file without freezing the game loop."));
        // Subtopic: CompletableFuture.
        lessons.add(new JavaLesson(14, 4, "Threads and Concurrency", "CompletableFuture", "future.thenAccept(data -> server.execute(() -> apply(data)));", "Apply loaded data later by scheduling its use on the server."));
        // Subtopic: synchronization and race conditions.
        lessons.add(new JavaLesson(14, 5, "Threads and Concurrency", "Synchronization and race conditions", "synchronized (lock) { sharedCounter++; }", "Protect a shared boss counter from simultaneous updates."));
        // Subtopic: safe access to the game world.
        lessons.add(new JavaLesson(14, 6, "Threads and Concurrency", "Safe game-world access", "server.execute(() -> level.getBlockState(pos));", "Read world state on the server thread, not from an arbitrary worker."));
    }
}
