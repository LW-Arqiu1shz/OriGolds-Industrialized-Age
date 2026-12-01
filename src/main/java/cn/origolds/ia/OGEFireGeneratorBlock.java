package cn.origolds.ia;

import net.minecraft.world.level.block.Block;
import net.minecraft.world.level.block.state.BlockBehaviour;
import net.minecraft.world.level.block.state.BlockState;
import net.minecraft.world.level.block.state.StateDefinition;
import net.minecraft.world.level.block.state.properties.BlockStateProperties;
import net.minecraft.world.level.block.state.properties.BooleanProperty;

/**
 * 金源火力发电机方块：和熔炉一样，只有正在烧燃料时才发光。
 *
 * <p>是否在烧由方块状态 {@link #LIT} 表示，方块实体在燃烧开始/结束时改写它；
 * 亮度在 {@link ModBlocks} 里按 {@link #LIT} 取值（烧着 13，不烧 0）。</p>
 */
public class OGEFireGeneratorBlock extends OGEMachineBlock {

    public static final BooleanProperty LIT = BlockStateProperties.LIT;

    public OGEFireGeneratorBlock(int producePerSecond, int capacity, BlockBehaviour.Properties properties) {
        super(producePerSecond, capacity, OGEMachineKind.FIRE, properties);
        registerDefaultState(stateDefinition.any().setValue(LIT, false));
    }

    @Override
    protected void createBlockStateDefinition(StateDefinition.Builder<Block, BlockState> builder) {
        super.createBlockStateDefinition(builder);
        builder.add(LIT);
    }
}
