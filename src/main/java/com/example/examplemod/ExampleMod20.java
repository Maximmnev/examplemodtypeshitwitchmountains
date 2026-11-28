package com.example.examplemod;

import net.minecraft.resources.Identifier;
import net.minecraft.resources.ResourceKey;
import net.minecraft.world.entity.EntityType;
import net.minecraft.world.entity.MobCategory;
import net.minecraft.world.item.*;
import net.minecraft.world.item.enchantment.Enchantment;
import net.minecraft.world.level.block.DirtPathBlock;
import net.neoforged.neoforge.event.entity.EntityAttributeCreationEvent;
import net.neoforged.neoforge.event.entity.EntityAttributeModificationEvent;
import org.apache.logging.log4j.LogManager;
import org.slf4j.Logger;

import com.mojang.logging.LogUtils;

import net.minecraft.core.registries.BuiltInRegistries;
import net.minecraft.core.registries.Registries;
import net.minecraft.network.chat.Component;
import net.minecraft.world.food.FoodProperties;
import net.minecraft.world.level.block.Block;
import net.minecraft.world.level.block.Blocks;
import net.minecraft.world.level.block.state.BlockBehaviour;
import net.minecraft.world.level.material.MapColor;
import net.neoforged.api.distmarker.Dist;
import net.neoforged.bus.api.IEventBus;
import net.neoforged.bus.api.SubscribeEvent;
import net.neoforged.fml.common.Mod;
import net.neoforged.fml.config.ModConfig;
import net.neoforged.fml.ModContainer;
import net.neoforged.fml.event.lifecycle.FMLCommonSetupEvent;
import net.neoforged.neoforge.common.NeoForge;
import net.neoforged.neoforge.event.BuildCreativeModeTabContentsEvent;
import net.neoforged.neoforge.event.server.ServerStartingEvent;
import net.neoforged.neoforge.registries.DeferredBlock;
import net.neoforged.neoforge.registries.DeferredHolder;
import net.neoforged.neoforge.registries.DeferredItem;
import net.neoforged.neoforge.registries.DeferredRegister;

import java.util.List;
import java.util.function.Supplier;

// The value here should match an entry in the META-INF/neoforge.mods.toml file
@Mod(ExampleMod20.MODID)
public class ExampleMod20 {
    // Define mod id in a common place for everything to reference
    public static final String MODID = "examplemod20";
    // Directly reference a slf4j logger
    public static final Logger LOGGER = LogUtils.getLogger();
    // Create a Deferred Register to hold Blocks which will all be registered under the "examplemod20" namespace
    public static final DeferredRegister.Blocks BLOCKS = DeferredRegister.createBlocks(MODID);
    // Create a Deferred Register to hold Items which will all be registered under the "examplemod20" namespace
    public static final DeferredRegister.Items ITEMS = DeferredRegister.createItems(MODID);
    // Create a Deferred Register to hold CreativeModeTabs which will all be registered under the "examplemod20" namespace
    public static final DeferredRegister<CreativeModeTab> CREATIVE_MODE_TABS = DeferredRegister.create(Registries.CREATIVE_MODE_TAB, MODID);

    // Creates a new Block with the id "examplemod20:example_block", combining the namespace and path
    public static final DeferredBlock<Block> EXAMPLE_BLOCK = BLOCKS.registerSimpleBlock("example_block", p -> p.mapColor(MapColor.STONE));
    // Creates a new BlockItem with the id "examplemod20:example_block", combining the namespace and path
    public static final DeferredItem<BlockItem> EXAMPLE_BLOCK_ITEM = ITEMS.registerSimpleBlockItem("example_block", EXAMPLE_BLOCK);

    // Creates a new food item with the id "examplemod20:example_id", nutrition 1 and saturation 2
    public static final DeferredItem<Item> EXAMPLE_ITEM = ITEMS.registerSimpleItem("example_item", p -> p.food(new FoodProperties.Builder()
            .alwaysEdible().nutrition(1).saturationModifier(2f).build()));
    public static final DeferredRegister.Entities ENTITY_TYPES =
            DeferredRegister.createEntities(ExampleMod20.MODID);
    public static final DeferredBlock<Block> BRIDGEBILD_BLOCK = BLOCKS.register("bridge_builder",
            registryname -> new BridgeBuilderBlock(BlockBehaviour.Properties.of().destroyTime(2.0f).setId(ResourceKey.create(Registries.BLOCK, registryname))));
    public static final DeferredItem<BlockItem> BRIDGEBILD_BLOCK_ITEM = ITEMS.registerSimpleBlockItem("bridgebild_block_item",BRIDGEBILD_BLOCK );


    public static final Supplier<EntityType<PinkSlimeEntity>> MY_ENTITY = ENTITY_TYPES.registerEntityType(
            "redpurplesomething", PinkSlimeEntity::new, MobCategory.MISC,
            builder -> builder.sized(4.0f, 4.0f).eyeHeight(3f));
    // Register the boss under examplemod20:mountain_warden. MONSTER makes it
    // hostile; the dimensions and eye height control its collision and view point.
    public static final Supplier<EntityType<MountainBossEntity>> MOUNTAIN_WARDEN = ENTITY_TYPES.registerEntityType(
            "mountain_warden", MountainBossEntity::new, MobCategory.MONSTER,
            builder -> builder.sized(1.5f, 2.4f).eyeHeight(2.1f));

    // Create a usable spawn egg and store its entity type in the 26.1 spawn-egg
    // item component. setId receives a ResourceKey so NeoForge can register it.
    public static final DeferredItem<SpawnEggItem> MOUNTAIN_WARDEN_SPAWN_EGG = ITEMS.register(
            "mountain_warden_spawn_egg",
            key -> new SpawnEggItem(new Item.Properties().spawnEgg(MOUNTAIN_WARDEN.get())
                    .setId(ResourceKey.create(Registries.ITEM, key))));

    // Subtopic: Java registries and reusable classes. One card item type is
    // used for 101 distinctly named lesson stacks in the Java Learning Lab tab.
    public static final DeferredItem<JavaLessonCardItem> JAVA_LESSON_CARD = ITEMS.register(
            "java_lesson_card",
            key -> new JavaLessonCardItem(new Item.Properties().stacksTo(1)
                    .setId(ResourceKey.create(Registries.ITEM, key))));

    // Subtopic: item registries and executable objects. Each entry is its own registered item with its own action.
    public static final List<DeferredItem<JavaTopicDemoItem>> JAVA_TOPIC_DEMO_ITEMS =
            JavaTopicDemoRegistry.registerAll(ITEMS);
    // Creates a creative tab with the id "examplemod20:example_tab" for the example item, that is placed after the combat tab
    public static final DeferredHolder<CreativeModeTab, CreativeModeTab> EXAMPLE_TAB = CREATIVE_MODE_TABS.register("example_tab", () -> CreativeModeTab.builder()
            .title(Component.translatable("itemGroup.examplemod20")) //The language key for the title of your CreativeModeTab
            .withTabsBefore(CreativeModeTabs.COMBAT)
            .icon(() -> Items.PLAYER_HEAD.getDefaultInstance())
            .displayItems((parameters, output) -> {
                output.accept(EXAMPLE_ITEM.get());
                // This former combined line is retained as a comment for reference.
                // It was replaced by separate active lines so the new boss egg can
                // be added clearly without duplicating the block item in the tab.
                // output.accept(BRIDGEBILD_BLOCK_ITEM.get());// Add the example item to the tab. For your own tabs, this method is preferred over the event
                output.accept(BRIDGEBILD_BLOCK_ITEM.get());
                // Put the boss spawn egg in this custom tab so it can be tested in-game.
                output.accept(MOUNTAIN_WARDEN_SPAWN_EGG.get());
            }).build());

    // Subtopic: Minecraft UI and reusable object instances. Each lesson is a
    // named ItemStack in this dedicated tab, not a separate registry type.
    public static final DeferredHolder<CreativeModeTab, CreativeModeTab> JAVA_LEARNING_TAB =
            CREATIVE_MODE_TABS.register("java_learning_lab", () -> CreativeModeTab.builder()
                    .title(Component.translatable("itemGroup.examplemod20.java_learning"))
                    .withTabsBefore(CreativeModeTabs.COMBAT)
                    .icon(() -> Items.BOOK.getDefaultInstance())
                    .displayItems((parameters, output) ->
                            JavaLessonCatalog.addLessonCards(output, JAVA_LESSON_CARD.get()))
                    .build());

    // Subtopic: in-game registries and UI. This tab exposes all uniquely usable topic-demo items.
    public static final DeferredHolder<CreativeModeTab, CreativeModeTab> JAVA_TOPIC_DEMOS_TAB =
            CREATIVE_MODE_TABS.register("java_topic_demos", () -> CreativeModeTab.builder()
                    .title(Component.translatable("itemGroup.examplemod20.java_topic_demos"))
                    .withTabsBefore(CreativeModeTabs.COMBAT)
                    .icon(() -> Items.BLAZE_ROD.getDefaultInstance())
                    .displayItems((parameters, output) ->
                            JavaTopicDemoRegistry.addToCreativeTab(output, JAVA_TOPIC_DEMO_ITEMS))
                    .build());

    public static final ResourceKey<Enchantment> AMAFUNNYENCHANTMENT =
            ResourceKey.create(
                    Registries.ENCHANTMENT,
                    Identifier.fromNamespaceAndPath(ExampleMod20.MODID, "imafunnyenchantment")
            );
    public static final ResourceKey<Enchantment> CROSSBOWING =
            ResourceKey.create(
                    Registries.ENCHANTMENT,
                    Identifier.fromNamespaceAndPath(ExampleMod20.MODID, "enchantnotfun")
            );



    // The constructor for the mod class is the first code that is run when your mod is loaded.
    // FML will recognize some parameter types like IEventBus or ModContainer and pass them in automatically.
    public ExampleMod20(IEventBus modEventBus, ModContainer modContainer) {
        // Register the commonSetup method for modloading
        modEventBus.addListener(this::commonSetup);
        modEventBus.addListener(this::registerAttrs);
        modEventBus.addListener(this::onAttributeModification);
        // Register the Deferred Register to the mod event bus so blocks get registered
        BLOCKS.register(modEventBus);
        // Register the Deferred Register to the mod event bus so items get registered
        ITEMS.register(modEventBus);
        // Register the Deferred Register to the mod event bus so tabs get registered
        CREATIVE_MODE_TABS.register(modEventBus);

        // Register ourselves for server and other game events we are interested in.
        // Note that this is necessary if and only if we want *this* class (ExampleMod20) to respond directly to events.
        // Do not add this line if there are no @SubscribeEvent-annotated functions in this class, like onServerStarting() below.
        NeoForge.EVENT_BUS.register(this);

        ENTITY_TYPES.register(modEventBus);
        ModAttributes.ATTRIBUTES.register(modEventBus);
        ModDataComponents.DATA_COMPONENTS.register(modEventBus);

        // Register the item to a creative tab
        modEventBus.addListener(this::addCreative);

        // Register our mod's ModConfigSpec so that FML can create and load the config file for us
        modContainer.registerConfig(ModConfig.Type.COMMON, Config.SPEC);
    }



    // EntityType registration and attribute registration are separate steps:
    // this event attaches the boss's health, speed, damage, and other stats.
    public void registerAttrs(EntityAttributeCreationEvent event) {
        event.put(MY_ENTITY.get(), PinkSlimeEntity.createAttributes().build());
        event.put(MOUNTAIN_WARDEN.get(), MountainBossEntity.createAttributes().build());
    }

    // Add this attribute to the player so the boots' modifier has an attribute to use;
    // otherwise getAttribute() returns null.
    private void onAttributeModification(EntityAttributeModificationEvent event) {
        event.add(EntityType.PLAYER, ModAttributes.AIR_JUMPS);
    }


    private void commonSetup(FMLCommonSetupEvent event) {
        // Some common setup code
        LOGGER.info("HELLO FROM COMMON SETUP");

        if (Config.LOG_DIRT_BLOCK.getAsBoolean()) {
            LOGGER.info("DIRT BLOCK >> {}", BuiltInRegistries.BLOCK.getKey(Blocks.DIRT));
        }

        LOGGER.info("{}{}", Config.MAGIC_NUMBER_INTRODUCTION.get(), Config.MAGIC_NUMBER.getAsInt());

        Config.ITEM_STRINGS.get().forEach((item) -> LOGGER.info("ITEM >> {}", item));
    }

    // Add the example block item to the building blocks tab
    private void addCreative(BuildCreativeModeTabContentsEvent event) {
        if (event.getTabKey() == CreativeModeTabs.BUILDING_BLOCKS) {
            event.accept(EXAMPLE_BLOCK_ITEM);
        }
    }


    // You can use SubscribeEvent and let the Event Bus discover methods to call
    @SubscribeEvent
    public void onServerStarting(ServerStartingEvent event) {
        // Do something when the server starts
        LOGGER.info("HELLO from server starting");
    }



}


