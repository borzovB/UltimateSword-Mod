package com.example.nameproject;
//.\gradlew.bat runClient
// Класс отвечает за мониторинг дропа для меча
import net.minecraft.world.entity.item.ItemEntity;
import net.minecraft.world.entity.player.Player;
import net.minecraft.world.item.ItemStack;
import net.minecraftforge.event.entity.living.LivingDropsEvent;
import net.minecraftforge.eventbus.api.SubscribeEvent;
import net.minecraftforge.fml.common.Mod;

@Mod.EventBusSubscriber(modid = "nameproject", bus = Mod.EventBusSubscriber.Bus.FORGE)
public class EventHandler {

    @SubscribeEvent
    // Сам контроллер дропа
    public static void onLivingDrops(LivingDropsEvent event) {
        // Проверкам что урон получен от игрока
        if (!(event.getSource().getDirectEntity() instanceof Player player)) return;

        // Получаем предмет которым был получен дроп
        ItemStack itemStack = player.getMainHandItem();

        if(itemStack.getItem().getRegistryName()!=null){
            // Если дроп получен предметом, предмет в руке игрока
            String regName = itemStack.getItem().getRegistryName().toString();
            // Сравниваем id предмета и id созданного меча, чтобы увеличенный дроп не относился
            // ко всем видам инструментов
            if(regName.equals("nameproject:super_sword")){
                // Просто умножаем количество в КАЖДОМ существующем дропе
                for (ItemEntity drop : event.getDrops()) {
                    ItemStack stack = drop.getItem();
                    if (!stack.isEmpty()) {
                        // Утраиваем количество прямо в стеке
                        int newCount = stack.getCount() * 30;
                        stack.setCount(newCount);
                    }
                }
                System.out.println("Увеличить дроп");
            }
        }

    }
}