package cn.origolds.ia;

import net.minecraft.core.BlockPos;
import net.minecraft.world.level.Level;
import net.minecraft.world.level.block.Block;
import net.minecraft.world.level.block.entity.BlockEntity;
import net.minecraft.world.level.block.entity.BlockEntityType;
import net.minecraft.world.level.block.state.BlockState;

import javax.annotation.Nullable;
import java.util.function.Supplier;

/**
 * 机器界面的客户端“替身”方块实体。
 *
 * <p>界面的格子数必须和服务器一模一样，否则服务器发来的格子内容会越界，
 * 玩家直接被“网络协议错误”踢出（多人游戏里客户端偶尔拿不到那台机器的方块实体）。
 * 客户端拿不到时，就临时造一个同类型、不放进世界的方块实体顶上，
 * 格子和数据槽照常建出来，内容全靠服务器同步。服务端永远返回 {@code null}。</p>
 */
final class OGEMenuStandIn {

    private OGEMenuStandIn() {
    }

    @Nullable
    static <T extends BlockEntity> T client(Level level, BlockPos pos, BlockEntityType<T> type,
                                            Supplier<? extends Block> fallbackBlock) {
        if (!level.isClientSide()) {
            return null;
        }
        BlockState state = level.getBlockState(pos);
        if (!type.isValid(state)) {
            state = fallbackBlock.get().defaultBlockState();
        }
        T standIn = type.create(pos, state);
        if (standIn != null) {
            // 挂上客户端世界：让方块实体里“客户端只做镜像”的判断照常生效。
            standIn.setLevel(level);
        }
        return standIn;
    }
}
