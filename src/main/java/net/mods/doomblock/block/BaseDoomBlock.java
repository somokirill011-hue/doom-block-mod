package net.mods.doomblock.block;

import net.minecraft.core.BlockPos;
import net.minecraft.core.Direction;
import net.minecraft.core.particles.DustParticleOptions;
import net.minecraft.server.level.ServerLevel;
import net.minecraft.world.InteractionResult;
import net.minecraft.world.entity.Entity;
import net.minecraft.world.entity.player.Player;
import net.minecraft.world.inventory.AbstractContainerMenu;
import net.minecraft.world.item.context.BlockPlaceContext;
import net.minecraft.world.level.BlockGetter;
import net.minecraft.world.level.Level;
import net.minecraft.world.level.block.Block;
import net.minecraft.world.level.block.SoundType;
import net.minecraft.world.level.block.state.BlockBehaviour;
import net.minecraft.world.level.block.state.BlockState;
import net.minecraft.world.level.block.state.StateDefinition;
import net.minecraft.world.level.block.state.properties.BooleanProperty;
import net.minecraft.world.level.block.state.properties.NoteBlockInstrument;
import net.minecraft.world.level.block.entity.BlockEntity;
import net.minecraft.world.phys.BlockHitResult;
import net.minecraft.world.phys.shapes.VoxelShape;
import net.minecraft.world.phys.shapes.CollisionContext;
import net.minecraft.world.Containers;
import com.google.common.collect.ImmutableMap;
import net.mods.doomblock.procedures.RightClickOnDoomBlocksProcedure;
import net.mods.doomblock.procedures.RightClickOnDoomBlockWithItemPlanksProcedure;
import net.mods.doomblock.procedures.RightClickOnDoomBlockOpenGUIProcedure;
import net.mods.doomblock.init.DoomBlockModGameRules;

import net.minecraft.world.MenuProvider;
import net.minecraft.util.RandomSource;
import org.joml.Vector3f;
import net.minecraft.world.Container;
import net.minecraft.world.level.block.EntityBlock;
import net.minecraft.world.phys.shapes.Shapes;
import net.minecraft.world.level.block.state.properties.Property;

public abstract class BaseDoomBlock extends Block implements EntityBlock {
    public static final BooleanProperty KILL = BooleanProperty.create("kill");
    public static final BooleanProperty KILLING_WITH_A_TOUCH = BooleanProperty.create("killing_with_a_touch");
    public static final BooleanProperty PARTICLES = BooleanProperty.create("particles");
    public static final BooleanProperty CHEST = BooleanProperty.create("chest");

    private final ImmutableMap<BlockState, VoxelShape> shapes = this.makeShapes();

    protected BaseDoomBlock() {
        super(BlockBehaviour.Properties.of()
                .sound(SoundType.METAL)
                .strength(4.8f, 11.78f)
                .requiresCorrectToolForDrops()
                .instrument(NoteBlockInstrument.IRON_XYLOPHONE));
        this.registerDefaultState(this.stateDefinition.any()
                .setValue(KILL, false)
                .setValue(KILLING_WITH_A_TOUCH, false)
                .setValue(PARTICLES, true)
                .setValue(CHEST, false));
    }

    @Override
    protected void createBlockStateDefinition(StateDefinition.Builder<Block, BlockState> builder) {
        super.createBlockStateDefinition(builder);
        builder.add(KILL, KILLING_WITH_A_TOUCH, PARTICLES, CHEST);
    }

    @Override
    public BlockState getStateForPlacement(BlockPlaceContext context) {
        BlockState state = super.getStateForPlacement(context);
        if (state == null) return null;

        Level level = context.getLevel();
        BlockPos pos = context.getClickedPos();

        boolean hasSignal = level.hasNeighborSignal(pos);

        return state
            .setValue(KILL, hasSignal)
            .setValue(KILLING_WITH_A_TOUCH, false)
            .setValue(PARTICLES, true)
            .setValue(CHEST, false);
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

    protected abstract void onEntityInside(BlockState state, Level world, BlockPos pos, Entity entity);
    protected abstract void onStepOn(BlockState state, Level world, BlockPos pos, Entity entity);

	@Override
	public void entityInside(BlockState blockstate, Level world, BlockPos pos, Entity entity) {
	    super.entityInside(blockstate, world, pos, entity);
		if (world.getLevelData().getGameRules().getBoolean(DoomBlockModGameRules.DOOM_BLOCKS_WORK) == true) {
	        BlockState state = world.getBlockState(pos);
	        Block block = state.getBlock();
		    boolean isKillEnabled = getBoolProperty(state, block, "kill");
		    boolean isTouchKillEnabled = getBoolProperty(state, block, "killing_with_a_touch");
	
		    if (!isKillEnabled) {
		        return;
		    }
	
		    if (isTouchKillEnabled) {
		        onEntityInside(blockstate, world, pos, entity);
		    }
		}
	}
	
	@Override
	public void stepOn(Level world, BlockPos pos, BlockState blockstate, Entity entity) {
	    super.stepOn(world, pos, blockstate, entity);
		if (world.getLevelData().getGameRules().getBoolean(DoomBlockModGameRules.DOOM_BLOCKS_WORK) == true) {
	        BlockState state = world.getBlockState(pos);
	        Block block = state.getBlock();
		    boolean isKillEnabled = getBoolProperty(state, block, "kill");
		    if (isKillEnabled) {
		        onStepOn(blockstate, world, pos, entity);
		    }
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
    public InteractionResult useWithoutItem(BlockState state, Level world, BlockPos pos, Player player, BlockHitResult hit) {
        if (!world.isClientSide()) {
            double x = pos.getX();
            double y = pos.getY();
            double z = pos.getZ();
            RightClickOnDoomBlocksProcedure.execute(world, x, y, z, player);
            RightClickOnDoomBlockWithItemPlanksProcedure.execute(world, x, y, z, player);
            RightClickOnDoomBlockOpenGUIProcedure.execute(world, x, y, z, player);
        }
        return InteractionResult.SUCCESS;
    }

	@Override
	public void animateTick(BlockState state, Level level, BlockPos pos, RandomSource rand) {
	    boolean kill = state.getValue(KILL);
	    boolean particles = state.getValue(PARTICLES);
	
	    if (!kill || !particles) return;
	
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

    @Override
    public MenuProvider getMenuProvider(BlockState state, Level worldIn, BlockPos pos) {
        BlockEntity tileEntity = worldIn.getBlockEntity(pos);
        return tileEntity instanceof MenuProvider menuProvider ? menuProvider : null;
    }

    @Override
    public boolean triggerEvent(BlockState state, Level world, BlockPos pos, int eventID, int eventParam) {
        super.triggerEvent(state, world, pos, eventID, eventParam);
        BlockEntity blockEntity = world.getBlockEntity(pos);
        return blockEntity != null && blockEntity.triggerEvent(eventID, eventParam);
    }

	@Override
	public void onRemove(BlockState state, Level world, BlockPos pos, BlockState newState, boolean isMoving) {
	    if (state.getBlock() != newState.getBlock()) {
	        BlockEntity blockEntity = world.getBlockEntity(pos);
	        if (blockEntity instanceof Container container) {
	            Containers.dropContents(world, pos, container);
	            world.updateNeighbourForOutputSignal(pos, this);
	        }
	        super.onRemove(state, world, pos, newState, isMoving);
	    }
	}

	@Override
	public boolean hasAnalogOutputSignal(BlockState state) {
	    return true;
	}

	@Override
	public int getAnalogOutputSignal(BlockState blockState, Level world, BlockPos pos) {
	    BlockEntity tileentity = world.getBlockEntity(pos);
	    if (tileentity instanceof Container container)
	        return AbstractContainerMenu.getRedstoneSignalFromContainer(container);
	    else
	        return 0;
	}

	@Override
	public abstract BlockEntity newBlockEntity(BlockPos pos, BlockState state);

    private ImmutableMap<BlockState, VoxelShape> makeShapes() {
        return this.getShapeForEachState(state -> {
            if (state.getValue(CHEST)) {
                return Shapes.or(box(0.01, 0.01, 0.01, 15.99, 15.99, 15.99),
                        box(6, 16, 5, 10, 20, 9),
                        box(7.605, 18.125, 4.75, 8.355, 19.375, 5));
            }
            return box(0.01, 0.01, 0.01, 15.99, 15.99, 15.99);
        });
    }

    @Override
    public VoxelShape getShape(BlockState state, BlockGetter world, BlockPos pos, CollisionContext context) {
        return shapes.get(state);
    }
}
