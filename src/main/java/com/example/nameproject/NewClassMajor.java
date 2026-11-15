package com.example.nameproject;
// Подгрузить в проект библиотеки MinCraft: ./gradlew genIntellijRuns
// Можно сперва проверить мод запустив его в тестовом режиме: ./gradlew runClient
// Эта команда собирает проект в jar файл: ./gradlew build
// Мод для майнкрафта 1.18.2
import com.mojang.logging.LogUtils;
import net.minecraft.tags.BlockTags;
import net.minecraft.world.entity.LivingEntity;
import net.minecraft.world.item.*;
import net.minecraft.world.item.crafting.Ingredient;
import net.minecraft.world.level.block.Block;
import net.minecraft.world.level.block.Blocks;
import net.minecraft.world.level.block.SoundType;
import net.minecraft.world.level.block.state.BlockBehaviour;
import net.minecraft.world.level.material.Material;
import net.minecraft.world.level.material.MaterialColor;
import net.minecraftforge.common.ForgeTier;
import net.minecraftforge.common.MinecraftForge;
import net.minecraftforge.eventbus.api.IEventBus;
import net.minecraftforge.eventbus.api.SubscribeEvent;
import net.minecraftforge.fml.common.Mod;
import net.minecraftforge.fml.event.lifecycle.FMLCommonSetupEvent;
import net.minecraftforge.event.server.ServerStartingEvent;
import net.minecraftforge.fml.javafmlmod.FMLJavaModLoadingContext;
import net.minecraftforge.registries.DeferredRegister;
import net.minecraftforge.registries.ForgeRegistries;
import net.minecraftforge.registries.RegistryObject;
import org.slf4j.Logger;
import com.example.nameproject.artillery.ArtilleryItem;

// Главный класс
@Mod("nameproject")
public class NewClassMajor
{

    private static final Logger LOGGER = LogUtils.getLogger();
    public static final String MOD_ID = "nameproject"; // Идентификатор мода

    // Задаем объекты для регистрации предметов и блоков
    public static final DeferredRegister<Item> ITEMS = DeferredRegister.create(ForgeRegistries.ITEMS, MOD_ID);
    public static final DeferredRegister<Block> BLOCKS = DeferredRegister.create(ForgeRegistries.BLOCKS, MOD_ID);

    // Регистрируем первый блок
    public static final RegistryObject<Block> BLOCK_ONE  = BLOCKS.register("block_one",
            // Задаем свойства похожие на железо
            () -> new Block(BlockBehaviour.Properties.of(Material.METAL, MaterialColor.METAL)
                    .sound(SoundType.METAL) // Звук как у метала
                    .strength(2.0f, 100.0f).requiresCorrectToolForDrops()));
                    // Прочность 2 и устойчивость к взрывам 100
                    // requiresCorrectToolForDrops - что можно было дропать блок только определенной киркой
    // Для дропа обязательно задай параметры в папке mineable два файла отвечает за то чем можно ломать
    // например железной киркой и выше

    //Регистрация предмета
    public static final RegistryObject<Item> ITEM_ONE = ITEMS.register("block_one",
            () -> new BlockItem(BLOCK_ONE.get(),
                    new Item.Properties().tab(ExampleTab.EXAMPLE_TAB)));

    // Регистрация второго блока
    public static final RegistryObject<Block> BLOCK_TWO  = BLOCKS.register("block_two",
            () -> new Block(BlockBehaviour.Properties.of(Material.METAL, MaterialColor.METAL)
                    .sound(SoundType.METAL)
                    .strength(2.0f, 100.0f).requiresCorrectToolForDrops()));

    // Регистрация второго предмета, не обращай внимание, что переменная не используется, она
    // может понадобиться потом при крафте
    public static final RegistryObject<Item> ITEM_TWO = ITEMS.register("block_two",
            () -> new BlockItem(BLOCK_TWO.get(),
                    new Item.Properties().tab(ExampleTab.EXAMPLE_TAB)));

    public static final RegistryObject<Item> ARTILLERY_TABLET =
            ITEMS.register("artillery_tablet",
                    () -> new ArtilleryItem(new Item.Properties()
                            .tab(ExampleTab.EXAMPLE_TAB)
                            .stacksTo(1)
                            .rarity(Rarity.EPIC)));

    // Метод предоставляет интерфейс для взаимодействия с игрой
    public NewClassMajor()
    {

        IEventBus iEventBus = FMLJavaModLoadingContext.get().getModEventBus();

        ITEMS.register(iEventBus);
        BLOCKS.register(iEventBus);

        iEventBus.addListener(this::setup);

        MinecraftForge.EVENT_BUS.register(this);
    }

    // Метод для логирования, запускается до создания мира при загрузке всех зависимостей по каналу
    private void setup(final FMLCommonSetupEvent event) {
        LOGGER.info("HELLO FROM PREINIT");
        LOGGER.info("DIRT BLOCK >> {}", Blocks.DIRT.getRegistryName());

        event.enqueueWork(() -> {
            LOGGER.info("=== DEBUG INFO ===");
            LOGGER.info("Block ONE ID: {}", BLOCK_ONE.getId());
            LOGGER.info("Block TWO ID: {}", BLOCK_TWO.getId());
            LOGGER.info("Material: {}", BLOCK_ONE.get().defaultBlockState().getMaterial());
            LOGGER.info("Requires tool: {}", BLOCK_ONE.get().defaultBlockState().requiresCorrectToolForDrops());
            LOGGER.info("===================");
        });
    }

    @SubscribeEvent
    public void onServerStarting(ServerStartingEvent event)
    {
        LOGGER.info("Сервер запущен с модом Mod Super Blocks");
    }

    // Создает вкладку мода
    public static class ExampleTab{
        public static final CreativeModeTab EXAMPLE_TAB = new CreativeModeTab("exampleTab") {
            @Override
            public ItemStack makeIcon() {
                return new ItemStack(ITEM_ONE.get());
            }
        };
    }

    public static final Tier SUPER_METAL_TIER = new ForgeTier(
          4,
            2000,
            10.0F,
            10.0F,
            15,
            BlockTags.NEEDS_DIAMOND_TOOL,
            ()-> Ingredient.of(ITEM_ONE.get())

    );

    // Регистрация меча
    // Меч
    public static final RegistryObject<Item> SUPER_SWORD = ITEMS.register("super_sword",
            () -> new SwordItem(
                    SUPER_METAL_TIER,
                    10,
                    4.0F,
                    new Item.Properties()
                            .tab(ExampleTab.EXAMPLE_TAB)
                            .stacksTo(1)
                            .durability(15000)
                            .rarity(Rarity.EPIC)
            )

            {
                @Override
                public boolean hurtEnemy(ItemStack stack, LivingEntity target, LivingEntity attacker) {
                    // Устанавливаем откидывание для меча
                    target.knockback(6.0F,
                            attacker.getX() - target.getX(),
                            attacker.getZ() - target.getZ());
                    return super.hurtEnemy(stack, target, attacker);
                }
            }
    );

}

// Краткий экскурс все описание предметов находится во вкладке resources:
// Папка data содержит файлы необходимые для дропа, первые два файла содержат
// информацию чем можно ломать и что будет дропаться
// остальные два файла также необходимы для дропа это таблица лота содержит описание предметов ппи дропе
// файлы в nameproject описывают предметы и блоки и их текстуру и конструкцию
