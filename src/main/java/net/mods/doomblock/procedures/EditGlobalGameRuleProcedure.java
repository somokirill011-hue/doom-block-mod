package net.mods.doomblock.procedures;

import net.neoforged.neoforge.event.tick.PlayerTickEvent;
import net.neoforged.fml.common.EventBusSubscriber;
import net.neoforged.bus.api.SubscribeEvent;
import net.neoforged.bus.api.Event;

import net.mods.doomblock.inits.DoomBlockModGameRules;
import net.mods.doomblock.inits.DoomBlockModBlocks;
import net.mods.doomblock.inits.DoomBlocksList;
import net.mods.doomblock.DoomBlockMod;

import net.minecraft.world.phys.Vec3;
import net.minecraft.world.phys.Vec2;
import net.minecraft.world.level.block.entity.BlockEntity;
import net.minecraft.world.level.block.Blocks;
import net.minecraft.world.level.LevelAccessor;
import net.minecraft.world.level.Level;
import net.minecraft.world.level.gamerules.GameRules;
import net.minecraft.world.entity.player.Player;
import net.minecraft.world.entity.item.FallingBlockEntity;
import net.minecraft.world.entity.LightningBolt;
import net.minecraft.world.entity.EntityType;
import net.minecraft.world.entity.EntitySpawnReason;
import net.minecraft.world.entity.Entity;
import net.minecraft.sounds.SoundSource;
import net.minecraft.server.level.ServerLevel;
import net.minecraft.resources.Identifier;
import net.minecraft.network.chat.Component;
import net.minecraft.core.registries.BuiltInRegistries;
import net.minecraft.core.BlockPos;
import net.minecraft.commands.CommandSourceStack;
import net.minecraft.commands.CommandSource;
import net.minecraft.world.level.block.SignBlock;

import javax.annotation.Nullable;
import net.minecraft.nbt.Tag;
import net.minecraft.nbt.ListTag;
import net.minecraft.nbt.CompoundTag;
import net.minecraft.world.item.ItemStack;
import net.minecraft.advancements.AdvancementProgress;
import net.minecraft.advancements.AdvancementHolder;
import net.minecraft.server.level.ServerPlayer;
import net.minecraft.world.entity.LivingEntity;
import net.minecraft.world.item.Items;
import net.minecraft.world.level.block.state.BlockState;
import net.minecraft.world.level.block.Block;
import java.util.Set;
import java.util.Optional;
import net.minecraft.core.Holder;
import net.minecraft.world.clock.WorldClock;
import net.minecraft.server.permissions.LevelBasedPermissionSet;
import net.minecraft.world.clock.ServerClockManager;
import net.minecraft.world.entity.EntityTypes;

@EventBusSubscriber
public class EditGlobalGameRuleProcedure {
	@SubscribeEvent
	public static void onPlayerTick(PlayerTickEvent.Post event) {
		execute(event, event.getEntity().level(), event.getEntity().getX(), event.getEntity().getY(), event.getEntity().getZ(), event.getEntity());
	}

	public static void execute(LevelAccessor world, double x, double y, double z, Entity entity) {
		execute(null, world, x, y, z, entity);
	}

	private static void execute(@Nullable Event event, LevelAccessor world, double x, double y, double z, Entity entity) {
		if ((entity instanceof Player _plr ? _plr.experienceLevel : 0) >= 20) {
			if ((world.getBlockState(BlockPos.containing(x, y + 2, z))).getBlock() == Blocks.DRIPSTONE_BLOCK) {
			BlockState blockState1 = world.getBlockState(BlockPos.containing(x, y - 1, z));
			Block block1 = blockState1.getBlock();
			
			if (
			block1 == DoomBlockModBlocks.DOOM.get() ||
			block1 == DoomBlockModBlocks.RED_DOOM.get() ||
			block1 == DoomBlockModBlocks.ORANGE_DOOM.get() ||
			block1 == DoomBlockModBlocks.YELLOW_DOOM.get() ||
			block1 == DoomBlockModBlocks.LIME_DOOM.get() ||
			block1 == DoomBlockModBlocks.LIGHT_BLUE_DOOM.get() ||
			block1 == DoomBlockModBlocks.BLUE_DOOM.get() ||
			block1 == DoomBlockModBlocks.PURPLE_DOOM.get() ||
			block1 == DoomBlockModBlocks.MAGENTA_DOOM.get() ||
			block1 == DoomBlockModBlocks.PINK_DOOM.get() ||
			block1 == DoomBlockModBlocks.WHITE_DOOM.get()) {
				BlockState blockState2 = world.getBlockState(BlockPos.containing(x, y, z + 1));
				Block block2 = blockState2.getBlock();
	
				boolean zPlus  = DoomBlocksList.isDoomBlock(world.getBlockState(BlockPos.containing(x, y, z + 1)).getBlock());
				boolean zMinus = DoomBlocksList.isDoomBlock(world.getBlockState(BlockPos.containing(x, y, z - 1)).getBlock());
				boolean xPlus  = DoomBlocksList.isDoomBlock(world.getBlockState(BlockPos.containing(x + 1, y, z)).getBlock());
				boolean xMinus = DoomBlocksList.isDoomBlock(world.getBlockState(BlockPos.containing(x - 1, y, z)).getBlock());
				if (zPlus && zMinus && xPlus && xMinus) {
					if ((world.getBlockState(BlockPos.containing(x, y - 2, z))).getBlock() == Blocks.SCULK_SENSOR) {
						if ((world.getBlockState(BlockPos.containing(x + 1, y - 2, z))).getBlock() == Blocks.SCULK_SENSOR) {
							if ((world.getBlockState(BlockPos.containing(x - 1, y - 2, z))).getBlock() == Blocks.SCULK_SENSOR) {
								if ((world.getBlockState(BlockPos.containing(x, y - 2, z - 1))).getBlock() == Blocks.SCULK_SENSOR) {
									if ((world.getBlockState(BlockPos.containing(x, y - 2, z + 1))).getBlock() == Blocks.SCULK_SENSOR) {
										if ((world.getBlockState(BlockPos.containing(x + 1, y - 2, z + 1))).getBlock() == Blocks.SCULK_SENSOR) {
											if ((world.getBlockState(BlockPos.containing(x - 1, y - 2, z - 1))).getBlock() == Blocks.SCULK_SENSOR) {
												if ((world.getBlockState(BlockPos.containing(x - 1, y - 2, z + 1))).getBlock() == Blocks.SCULK_SENSOR) {
													if ((world.getBlockState(BlockPos.containing(x + 1, y - 2, z - 1))).getBlock() == Blocks.SCULK_SENSOR) {
														if (hasEntityInInventory(entity, new ItemStack(Blocks.REDSTONE_BLOCK))) {
															if (hasEntityInInventory(entity, new ItemStack(Items.DIAMOND))) {
																if (hasEntityInInventory(entity, new ItemStack(Items.TRIDENT))) {
																	if (entity instanceof ServerPlayer _plr0 && _plr0.level() instanceof ServerLevel _serverLevel0
																			&& _plr0.getAdvancements().getOrStartProgress(_serverLevel0.getServer().getAdvancements().get(Identifier.parse("minecraft:adventure/kill_all_mobs"))).isDone()) {
																		if (entity instanceof ServerPlayer _plr1 && _plr1.level() instanceof ServerLevel _serverLevel1
																				&& _plr1.getAdvancements().getOrStartProgress(_serverLevel1.getServer().getAdvancements().get(Identifier.parse("minecraft:adventure/lightning_rod_with_villager_no_fire"))).isDone()) {
																			if (entity instanceof ServerPlayer _player && _player.level() instanceof ServerLevel _level) {
																				AdvancementHolder _adv = _level.getServer().getAdvancements().get(Identifier.parse("doom_block:doom_block_disable"));
																				if (_adv != null) {
																					AdvancementProgress _ap = _player.getAdvancements().getOrStartProgress(_adv);
																					if (!_ap.isDone()) {
																						for (String criteria : _ap.getRemainingCriteria())
																							_player.getAdvancements().award(_adv, criteria);
																								if (entity instanceof Player _plr) {
																									ItemStack diamond = new ItemStack(Items.DIAMOND);
																									ItemStack trident = new ItemStack(Items.TRIDENT);
																									ItemStack redstone = new ItemStack(Blocks.REDSTONE_BLOCK);
																									ItemStack dripstone_block = new ItemStack(Blocks.DRIPSTONE_BLOCK);
																									_plr.getInventory().clearOrCountMatchingItems(
																									    p -> diamond.getItem().equals(p.getItem()),
																									    true,
																									    1,
																									    _plr.inventoryMenu.getCraftSlots()
																									);
																									_plr.getInventory().clearOrCountMatchingItems(
																									    p -> trident.getItem().equals(p.getItem()),
																									    true,
																									    1,
																									    _plr.inventoryMenu.getCraftSlots()
																									);
																									_plr.getInventory().clearOrCountMatchingItems(
																									    p -> dripstone_block.getItem().equals(p.getItem()),
																									    true,
																									    1,
																									    _plr.inventoryMenu.getCraftSlots()
																									);
																									_plr.getInventory().clearOrCountMatchingItems(
																									    p -> redstone.getItem().equals(p.getItem()),
																									    true,
																									    1,
																									    _plr.inventoryMenu.getCraftSlots()
																									);
																								}
																								doExplosionRing(world, x, y, z);
																								DoomBlockMod.queueServerWork(10, () -> {
																								});
																								DoomBlockMod.queueServerWork(20, () -> {
																									if (world instanceof ServerLevel _level1) {
																										ServerClockManager _clockManager = _level1.getServer().clockManager();
																										Optional<Holder<WorldClock>> _clock = _level1.dimensionType().defaultClock();
																										if (_clock.isPresent())
																											_clockManager.setTotalTicks(_clock.get(), 18000);
																										_level1.getGameRules().set(GameRules.ADVANCE_TIME, false, _level1.getServer());
																									}
																								});
																								doExplosionRing(world, x, y, z);
																								DoomBlockMod.queueServerWork(40, () -> {
																									if (world instanceof Level _level2) {
																										if (!_level.isClientSide()) {
																											_level2.playSound(null, BlockPos.containing(x, y, z), BuiltInRegistries.SOUND_EVENT.getValue(Identifier.parse("doom_block:sirena")), SoundSource.NEUTRAL, 1, 1);
																										} else {
																											_level2.playLocalSound(x, y, z, BuiltInRegistries.SOUND_EVENT.getValue(Identifier.parse("doom_block:sirena")), SoundSource.NEUTRAL, 1, 1, false);
																										}
																										LightningBolt entityToSpawn = EntityTypes.LIGHTNING_BOLT.create(_level2, EntitySpawnReason.TRIGGERED);
																										entityToSpawn.snapTo(Vec3.atBottomCenterOf(BlockPos.containing(x, y, z)));
																										entityToSpawn.setVisualOnly(true);
																										_level2.addFreshEntity(entityToSpawn);
																									}
																									if (world instanceof ServerLevel _l) {
																										_l.getServer().getCommands().performPrefixedCommand(
																							                new CommandSourceStack(CommandSource.NULL, new Vec3(x, y, z), Vec2.ZERO, _level, LevelBasedPermissionSet.OWNER, Component.literal(""), _level.getServer())
																							                .withSuppressedOutput(),
																												"weather thunder");
																									}
																									if (entity instanceof Player _plr)
																										_player.giveExperiencePoints(-(20));
																								});
																								DoomBlockMod.queueServerWork(100, () -> {
																									if (world instanceof ServerLevel _level3) {
																										_level3.getGameRules().set(DoomBlockModGameRules.DOOM_BLOCKS_WORK.get(), true, _level3.getServer());
																										_level3.getServer().getCommands().performPrefixedCommand(
																							                new CommandSourceStack(CommandSource.NULL, new Vec3(x, y, z), Vec2.ZERO, _level, LevelBasedPermissionSet.OWNER, Component.literal(""), _level.getServer())
																							                .withSuppressedOutput(),
																												"fill ~4 ~ ~4 ~-4 ~1 ~-4 diamond_block");
																										_level3.getServer().getCommands().performPrefixedCommand(
																							                new CommandSourceStack(CommandSource.NULL, new Vec3(x, y, z), Vec2.ZERO, _level, LevelBasedPermissionSet.OWNER, Component.literal(""), _level.getServer())
																							                .withSuppressedOutput(),
																												"fill ~3 ~1 ~3 ~-3 ~1 ~-3 diamond_block");
																										_level3.getServer().getCommands().performPrefixedCommand(
																							                new CommandSourceStack(CommandSource.NULL, new Vec3(x, y, z), Vec2.ZERO, _level, LevelBasedPermissionSet.OWNER, Component.literal(""), _level.getServer())
																							                .withSuppressedOutput(),
																												"fill ~2 ~2 ~2 ~-2 ~2 ~-2 diamond_block");
																										_level3.getServer().getCommands().performPrefixedCommand(
																							                new CommandSourceStack(CommandSource.NULL, new Vec3(x, y, z), Vec2.ZERO, _level, LevelBasedPermissionSet.OWNER, Component.literal(""), _level.getServer())
																							                .withSuppressedOutput(),
																												"fill ~1 ~3 ~1 ~1 ~3 ~1 diamond_block");
																										LightningBolt entityToSpawn = EntityTypes.LIGHTNING_BOLT.create(_level3, EntitySpawnReason.TRIGGERED);
																										entityToSpawn.snapTo(Vec3.atBottomCenterOf(BlockPos.containing(x, y, z)));
																										entityToSpawn.setVisualOnly(true);
																										_level3.addFreshEntity(entityToSpawn);
																									}
																									world.setBlock(BlockPos.containing(x, y + 4, z), Blocks.BEACON.defaultBlockState(), 3);
																								doExplosionRing(world, x, y, z);
																								});
																								DoomBlockMod.queueServerWork(120, () -> {
																									if (entity instanceof Player _plr && !_player.level().isClientSide())
																										_player.sendSystemMessage(Component.literal((Component.translatable("theBlockKillsTheEntityFalse.send_message").getString())), false);
																									if (world instanceof ServerLevel _level4) {
																										Entity entityToSpawn = EntityTypes.LIGHTNING_BOLT.spawn(_level4, BlockPos.containing(x, y, z), EntitySpawnReason.MOB_SUMMONED);
																										FallingBlockEntity.fall(_level4, BlockPos.containing(x, y + 12, z), DoomBlockModBlocks.DOOM.get().defaultBlockState());
																										_level4.getGameRules().set(GameRules.ADVANCE_TIME, true, _level4.getServer());
																									}
																								});
																								DoomBlockMod.queueServerWork(320, () -> {
																									if (world instanceof Level _level5) {
																										if (!_level5.isClientSide()) {
																											_level5.playSound(null, BlockPos.containing(x, y, z), BuiltInRegistries.SOUND_EVENT.getValue(Identifier.parse("doom_block:sirena")), SoundSource.NEUTRAL, 1, 1);
																										} else {
																											_level5.playLocalSound(x, y, z, BuiltInRegistries.SOUND_EVENT.getValue(Identifier.parse("doom_block:sirena")), SoundSource.NEUTRAL, 1, 1, false);
																										}
																										LightningBolt entityToSpawn = EntityTypes.LIGHTNING_BOLT.create(_level5, EntitySpawnReason.TRIGGERED);
																										entityToSpawn.snapTo(Vec3.atBottomCenterOf(BlockPos.containing(x, y, z)));
																										entityToSpawn.setVisualOnly(true);
																										_level5.addFreshEntity(entityToSpawn);
																									}
																									if (entity instanceof Player _plr && !_player.level().isClientSide())
																										_player.sendSystemMessage(Component.literal("00:10"), false);
																								});
																								DoomBlockMod.queueServerWork(1320, () -> {
																									if (entity instanceof Player _plr && !_player.level().isClientSide())
																										_player.sendSystemMessage(Component.literal("01:00"), false);
																								doExplosionRing(world, x, y, z);
																								});
																								DoomBlockMod.queueServerWork(2520, () -> {
																									if (entity instanceof Player _plr && !_player.level().isClientSide())
																										_player.sendSystemMessage(Component.literal("02:00"), false);
																								doExplosionRing(world, x, y, z);
																								});
																								DoomBlockMod.queueServerWork(3720, () -> {
																									if (entity instanceof Player _plr && !_player.level().isClientSide())
																										_player.sendSystemMessage(Component.literal("03:00!"), false);
																								doExplosionRing(world, x, y, z);
																								});
																								DoomBlockMod.queueServerWork(4920, () -> {
																									if (entity instanceof Player _plr && !_player.level().isClientSide())
																										_player.sendSystemMessage(Component.literal("04:00!!"), false);
																								doExplosionRing(world, x, y, z);
																								});
																								DoomBlockMod.queueServerWork(5520, () -> {
																									if (entity instanceof Player _plr && !_player.level().isClientSide())
																										_player.sendSystemMessage(Component.literal("04:30!!!"), false);
																								if (world instanceof Level _level7 && !_level7.isClientSide())
																									_level7.explode(null, x, y, z, 12, Level.ExplosionInteraction.BLOCK);
																								});
																								DoomBlockMod.queueServerWork(5920, () -> {
																									if (entity instanceof Player _plr && !_player.level().isClientSide())
																										_player.sendSystemMessage(Component.literal("04:50!!!!!"), false);
																								});
																								DoomBlockMod.queueServerWork(6120, () -> {
																									if (world instanceof ServerLevel _level6) {
																										_level6.getGameRules().set(GameRules.ADVANCE_TIME, false, _level6.getServer());
																										_level6.getGameRules().set(DoomBlockModGameRules.DOOM_BLOCKS_WORK.get(), true, _level6.getServer());
																										LightningBolt entityToSpawn = EntityTypes.LIGHTNING_BOLT.create(_level6, EntitySpawnReason.TRIGGERED);
																										entityToSpawn.snapTo(Vec3.atBottomCenterOf(BlockPos.containing(x, y, z)));
																										entityToSpawn.setVisualOnly(true);
																										_level6.addFreshEntity(entityToSpawn);
																									}
																									if (entity instanceof Player _plr)
																										_player.giveExperiencePoints(5);
																									if (entity instanceof Player _plr && !_player.level().isClientSide())
																										_player.sendSystemMessage(Component.literal((Component.translatable("theBlockKillsTheEntity\u0415\u043A\u0433\u0443.send_message").getString())), false);
																									if (world instanceof Level _level8) {
																										if (!_level8.isClientSide()) {
																											_level8.playSound(null, BlockPos.containing(x, y, z), BuiltInRegistries.SOUND_EVENT.getValue(Identifier.parse("doom_block:sirena")), SoundSource.NEUTRAL, 2, 2);
																										} else {
																											_level8.playLocalSound(x, y, z, BuiltInRegistries.SOUND_EVENT.getValue(Identifier.parse("doom_block:sirena")), SoundSource.NEUTRAL, 2, 2, false);
																										}
																									}
																									if (world instanceof ServerLevel _level9) {
																										_level9.getServer().getCommands().performPrefixedCommand(
																							                new CommandSourceStack(CommandSource.NULL, new Vec3(x, y, z), Vec2.ZERO, _level, LevelBasedPermissionSet.OWNER, Component.literal(""), _level.getServer())
																							                .withSuppressedOutput(),
																												"fill ~4 ~ ~4 ~-4 ~1 ~-4 air");
																										_level9.getServer().getCommands().performPrefixedCommand(
																							                new CommandSourceStack(CommandSource.NULL, new Vec3(x, y, z), Vec2.ZERO, _level, LevelBasedPermissionSet.OWNER, Component.literal(""), _level.getServer())
																							                .withSuppressedOutput(),
																												"fill ~3 ~1 ~3 ~-3 ~1 ~-3 air");
																										_level9.getServer().getCommands().performPrefixedCommand(
																							                new CommandSourceStack(CommandSource.NULL, new Vec3(x, y, z), Vec2.ZERO, _level, LevelBasedPermissionSet.OWNER, Component.literal(""), _level.getServer())
																							                .withSuppressedOutput(),
																												"fill ~2 ~2 ~2 ~-2 ~2 ~-2 air");
																										_level9.getServer().getCommands().performPrefixedCommand(
																							                new CommandSourceStack(CommandSource.NULL, new Vec3(x, y, z), Vec2.ZERO, _level, LevelBasedPermissionSet.OWNER, Component.literal(""), _level.getServer())
																							                .withSuppressedOutput(),
																												"fill ~1 ~3 ~1 ~1 ~3 ~1 air");
																									}
																									world.setBlock(BlockPos.containing(x, y + 4, z), Blocks.AIR.defaultBlockState(), 3);
																									if (world instanceof Level _level9 && !_level9.isClientSide())
																										_level.explode(null, x, y, z, 12, Level.ExplosionInteraction.BLOCK);
																									});
																								}
																				}
																			}
																				}
																			}
																}
															}
														}
													}
												}
											}
										}
									}
								}
							}
						}
					}
				}
			}
			}
		}
	}

	private static void doExplosionRing(LevelAccessor world, double x, double y, double z) {
		if (world instanceof Level _level && !_level.isClientSide()) {
			_level.explode(null, x, y, z, 12, Level.ExplosionInteraction.BLOCK);
			_level.explode(null, (x - 16), y, z, 12, Level.ExplosionInteraction.BLOCK);
			_level.explode(null, (x + 16), y, z, 12, Level.ExplosionInteraction.BLOCK);
			_level.explode(null, x, y, (z - 16), 12, Level.ExplosionInteraction.BLOCK);
			_level.explode(null, x, y, (z + 16), 12, Level.ExplosionInteraction.BLOCK);
			_level.explode(null, (x - 16), y, (z - 16), 12, Level.ExplosionInteraction.BLOCK);
			_level.explode(null, (x + 16), y, (z + 16), 12, Level.ExplosionInteraction.BLOCK);
			_level.explode(null, (x - 16), y, (z + 16), 12, Level.ExplosionInteraction.BLOCK);
			_level.explode(null, (x + 16), y, (z - 16), 12, Level.ExplosionInteraction.BLOCK);
		}
	}

	private static boolean hasEntityInInventory(Entity entity, ItemStack itemstack) {
		if (entity instanceof Player player)
			return player.getInventory().contains(stack -> !stack.isEmpty() && ItemStack.isSameItem(stack, itemstack));
		return false;
	}
}