package archives.tater.lockedloaded.loot.condition

import com.mojang.serialization.MapCodec
import net.minecraft.world.level.storage.loot.LootContext
import net.minecraft.world.level.storage.loot.ValidationContext
import net.minecraft.world.level.storage.loot.predicates.LootItemCondition

class SingletonLootCondition(val test: (LootContext) -> Boolean) : LootItemCondition, LootItemCondition.Builder {
    val codec: MapCodec<SingletonLootCondition> = MapCodec.unit(this)

    override fun codec(): MapCodec<out LootItemCondition> = codec

    override fun constantValue(context: LootItemCondition.ConstantConditionEvaluationContext): Boolean? = null

    override fun test(context: LootContext): Boolean = test.invoke(context)

    override fun build(): LootItemCondition = this

    override fun validate(context: ValidationContext) {}
}