package net.mods.doomblock.block;

import net.minecraft.core.BlockPos;
import net.minecraft.world.entity.Entity;
import net.minecraft.world.level.Level;
import net.minecraft.world.level.block.entity.BlockEntity;

import net.minecraft.world.level.block.state.BlockState;
import net.minecraft.core.Direction;
import org.joml.Vector3f;
import net.minecraft.core.particles.DustParticleOptions;
import net.minecraft.util.RandomSource;
import net.minecraft.world.damagesource.DamageTypes;
import net.minecraft.world.level.block.state.properties.Property;
import net.minecraft.world.level.block.state.properties.BooleanProperty;
import net.minecraft.world.item.context.BlockPlaceContext;
import net.minecraft.world.level.block.state.StateDefinition;
import net.minecraft.world.level.block.state.properties.NoteBlockInstrument;
import net.minecraft.world.level.block.SoundType;
import net.minecraft.world.level.block.state.BlockBehaviour;
import net.minecraft.world.level.block.Block;
import net.minecraft.world.damagesource.DamageSource;

public class DoomBlock extends Block {
    public static final BooleanProperty KILL = BooleanProperty.create("kill");

    public DoomBlock() {
        super(BlockBehaviour.Properties.of()
                .sound(SoundType.METAL)
                .strength(4.8f, 11.78f)
                .requiresCorrectToolForDrops()
                .instrument(NoteBlockInstrument.IRON_XYLOPHONE));
        this.registerDefaultState(this.stateDefinition.any()
                .setValue(KILL, false));
    }

    @Override
    protected void createBlockStateDefinition(StateDefinition.Builder<Block, BlockState> builder) {
        super.createBlockStateDefinition(builder);
        builder.add(KILL);
    }

    @Override
    public BlockState getStateForPlacement(BlockPlaceContext context) {
        BlockState state = super.getStateForPlacement(context);
        if (state == null) return null;

        Level level = context.getLevel();
        BlockPos pos = context.getClickedPos();

        boolean hasSignal = level.hasNeighborSignal(pos);

        return state
            .setValue(KILL, hasSignal);
    }

	@Override
	public void neighborChanged(BlockState blockstate, Level world, BlockPos pos, Block neighborBlock, BlockPos fromPos, boolean moving) {
	    super.neighborChanged(blockstate, world, pos, neighborBlock, fromPos, moving);

	    if (world.isClientSide()) return;

	    int signal = world.getBestNeighborSignal(pos);
	    boolean shouldBeActiveByRedstone = signal > 0;
	    boolean isKillCurrentlyActive = blockstate.getValue(KILL);

	    if (shouldBeActiveByRedstone == isKillCurrentlyActive) {
	        return;
	    }
	
	    BlockState newState = blockstate
	            .setValue(KILL, shouldBeActiveByRedstone);
	
	    world.setBlockAndUpdate(pos, newState);
	}

    @Override
    public void onPlace(BlockState blockstate, Level world, BlockPos pos, BlockState oldState, boolean moving) {
        super.onPlace(blockstate, world, pos, oldState, moving);
        if (!world.isClientSide()) {
            world.scheduleTick(pos, this, 2);
        }
    }

	@Override
	public void stepOn(Level world, BlockPos pos, BlockState blockstate, Entity entity) {
		super.stepOn(world, pos, blockstate, entity);
        Block block = blockstate.getBlock();
	    boolean isKillEnabled = getBoolProperty(blockstate, block, "kill");
	    if (isKillEnabled) {
			entity.hurt(new DamageSource(world.holderOrThrow(DamageTypes.GENERIC_KILL)), 500);
	    }
    }

    private static boolean getBoolProperty(BlockState state, Block block, String name) {
        Property<?> prop = block.getStateDefinition().getProperty(name);
        if (prop instanceof BooleanProperty boolProp) {
            return state.getValue(boolProp);
        }
        return false;
    }

	@Override
	public void animateTick(BlockState state, Level level, BlockPos pos, RandomSource rand) {
	    boolean kill = state.getValue(KILL);
	
	    if (!kill) return;
	
	    Vector3f color = DustParticleOptions.REDSTONE_PARTICLE_COLOR;
	    int totalParticles = 6;
	
	    Direction[] horizontalDirections = {
	        Direction.NORTH,
	        Direction.EAST,
	        Direction.SOUTH,
	        Direction.WEST
	    };
	
	    for (int i = 0; i < totalParticles; i++) {
	        Direction side = horizontalDirections[rand.nextInt(horizontalDirections.length)];

	        float edgeOffset = rand.nextFloat();
	        float posOnSide = edgeOffset < 0.5F ? 0.15F : 0.85F;
	
	        double offsetX = side.getStepX() * (posOnSide - 0.5);
	        double offsetZ = side.getStepZ() * (posOnSide - 0.5);

	        double outwardX = side.getStepX() * 0.08;
	        double outwardZ = side.getStepZ() * 0.08;
	
	        double spawnY = pos.getY() + 0.75;
	
	        double spawnX = pos.getX() + 0.5 + offsetX + outwardX;
	        double spawnZ = pos.getZ() + 0.5 + offsetZ + outwardZ;
	
	        double velX = (rand.nextFloat() - 0.5F) * 0.04;
	        double velY = (rand.nextFloat() - 0.5F) * 0.04;
	        double velZ = (rand.nextFloat() - 0.5F) * 0.04;
	
	        level.addParticle(
	            new DustParticleOptions(color, 1.0F),
	            spawnX, spawnY, spawnZ,
	            velX, velY, velZ
	        );
	    }
	}
}
