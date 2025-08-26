
package com.example.dimensional_shard.registry;

import com.example.dimensional_shard.world.block.DimensionalShardBlockEntity;
import net.minecraft.world.level.block.entity.BlockEntityType;
import net.minecraftforge.registries.DeferredRegister;
import net.minecraftforge.registries.ForgeRegistries;
import net.minecraftforge.registries.RegistryObject;

public class ModBlockEntities {
    public static final DeferredRegister<BlockEntityType<?>> REGISTRY = DeferredRegister.create(ForgeRegistries.BLOCK_ENTITY_TYPES, com.example.dimensional_shard.DimensionalShardMod.MOD_ID);

    public static final RegistryObject<BlockEntityType<DimensionalShardBlockEntity>> DIMENSIONAL_SHARD_BE = REGISTRY.register("dimensional_shard_be",
            () -> BlockEntityType.Builder.of(DimensionalShardBlockEntity::new, ModBlocks.DIMENSIONAL_SHARD_TABLE.get()).build(null));
}
