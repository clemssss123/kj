
package com.example.dimensional_shard.registry;

import com.example.dimensional_shard.DimensionalShardMod;
import com.example.dimensional_shard.world.block.DimensionalShardBlock;
import net.minecraft.world.level.block.Block;
import net.minecraft.world.level.block.state.BlockBehaviour;
import net.minecraft.world.level.material.MapColor;
import net.minecraftforge.registries.DeferredRegister;
import net.minecraftforge.registries.ForgeRegistries;
import net.minecraftforge.registries.RegistryObject;

public class ModBlocks {
    public static final DeferredRegister<Block> REGISTRY = DeferredRegister.create(ForgeRegistries.BLOCKS, DimensionalShardMod.MOD_ID);

    public static final RegistryObject<Block> DIMENSIONAL_SHARD_TABLE = REGISTRY.register("dimensional_shard_table",
            () -> new DimensionalShardBlock(BlockBehaviour.Properties.of().mapColor(MapColor.COLOR_PURPLE).strength(5.0F, 1200.0F).lightLevel(s -> 7).noOcclusion()));
}
