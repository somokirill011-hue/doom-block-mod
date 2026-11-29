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
import java.util.List;
import net.minecraft.world.item.Item;
import net.minecraft.world.entity.EntitySpawnReason;
import net.minecraft.world.level.gamerules.GameRule;
import net.minecraft.world.clock.ServerClockManager;
import java.util.Optional;
import net.minecraft.core.Holder;
import net.minecraft.world.clock.WorldClock;
import net.minecraft.server.permissions.LevelBasedPermissionSet;
import net.minecraft.world.entity.EntityTypes;

@EventBusSubscriber
public class EditGlobalGameRuleProcedure {
	@SubscribeEvent
	public static void onPlayerTick(PlayerTickEvent.Post event) {
		execute(event, event.getEntity().level(), event.getEntity().getX(), event.getEntity().getY(), event.getEntity().getZ(), event.getEntity());
	}

	private static void execute(@Nullable Event event, Level world, double x, double y, double z, Entity entity) {
		List<ItemStack> requiredItems = List.of(
		    new ItemStack(Items.DIAMOND),
		    new ItemStack(Items.TRIDENT),
		    new ItemStack(Blocks.DRIPSTONE_BLOCK)
		);
		if ((entity instanceof Player _plr ? _plr.experienceLevel : 0) >= 20) {
			if ((world.getBlockState(BlockPos.containing(x, y + 2, z))).getBlock() == Blocks.DRIPSTONE_BLOCK) {
			boolean yPlus  = DoomBlocksList.isDoomBlock(world.getBlockState(BlockPos.containing(x, y + 1, z)).getBlock());
			boolean yMinus = DoomBlocksList.isDoomBlock(world.getBlockState(BlockPos.containing(x, y - 1, z)).getBlock());
			if (yPlus && yMinus) {
				boolean zPlus  = DoomBlocksList.isDoomBlock(world.getBlockState(BlockPos.containing(x, y, z + 1)).getBlock());
				boolean zMinus = DoomBlocksList.isDoomBlock(world.getBlockState(BlockPos.containing(x, y, z - 1)).getBlock());
				boolean xPlus  = DoomBlocksList.isDoomBlock(world.getBlockState(BlockPos.containing(x + 1, y, z)).getBlock());
				boolean xMinus = DoomBlocksList.isDoomBlock(world.getBlockState(BlockPos.containing(x - 1, y, z)).getBlock());
				if (zPlus && zMinus && xPlus && xMinus) {
					if (isSculkSensorAt(world, x, y - 2, z)) {
						if (isSculkSensorAt(world, x + 1, y - 2, z)) {
							if (isSculkSensorAt(world, x - 1, y - 2, z)) {
								if (isSculkSensorAt(world, x, y - 2, z - 1)) {
									if (isSculkSensorAt(world, x, y - 2, z + 1)) {
										if (isSculkSensorAt(world, x + 1, y - 2, z + 1)) {
											if (isSculkSensorAt(world, x - 1, y - 2, z - 1)) {
												if (isSculkSensorAt(world, x - 1, y - 2, z + 1)) {
													if (isSculkSensorAt(world, x + 1, y - 2, z - 1)) {
														if (hasAllItemsInInventory(entity, requiredItems)) {
															if ((entity instanceof LivingEntity _livEnt ? _livEnt.getMainHandItem() : ItemStack.EMPTY).getItem() == Blocks.DRIPSTONE_BLOCK.asItem()) {
																if (hasAllAdvancements(entity, "kill_all_mobs", "lightning_rod_with_villager_no_fire")) {
																	if (entity instanceof ServerPlayer _player && _player.level() instanceof ServerLevel level) {
																		AdvancementHolder _adv = level.getServer().getAdvancements().get(Identifier.parse("doom_block:doom_block_disable"));
																		if (_adv != null) {
																			AdvancementProgress _ap = _player.getAdvancements().getOrStartProgress(_adv);
																			if (!_ap.isDone()) {
																				for (String criteria : _ap.getRemainingCriteria())
																					_player.getAdvancements().award(_adv, criteria);
																				if (entity instanceof Player player) {
																					removeItem(player, Items.DIAMOND);
																					removeItem(player, Items.DRIPSTONE_BLOCK);
																					removeItem(player, Items.TRIDENT);
																					removeItem(player, Items.REDSTONE_BLOCK);
																				}
																				tnt(world, x, y, z);
																				DoomBlockMod.queueServerWork(20, () -> {
																					if (world instanceof ServerLevel _level) {
																						ServerClockManager _clockManager = _level.getServer().clockManager();
																						Optional<Holder<WorldClock>> _clock = _level.dimensionType().defaultClock();
																						if (_clock.isPresent())
																							_clockManager.setTotalTicks(_clock.get(), 18000);
																					}
																					
																				});
																				tnt(world, x, y, z);
																				DoomBlockMod.queueServerWork(40, () -> {
																					playSoundSirena(world, x, y, z);
																					if (entity instanceof Player _plr)
																						_plr.giveExperiencePoints(-(20));
																					spawnLightningBolt(world, x, y, z);
																					commandRun(world, x, y, z, "weather thunder");
																				});
																				DoomBlockMod.queueServerWork(100, () -> {
																					setGamerule(world, true, DoomBlockModGameRules.DOOM_BLOCKS_WORK.get());
																					commandDiamondBlock(world, x, y, z);
																					world.setBlock(BlockPos.containing(x, y + 4, z), Blocks.BEACON.defaultBlockState(), 3);
																				tnt(world, x, y, z);
																				});
																				DoomBlockMod.queueServerWork(120, () -> {
																					if (entity instanceof Player _plr && !_player.level().isClientSide())
																						_player.sendSystemMessage(Component.literal((Component.translatable("doomBlocksWorkFalse.send_message").getString())), false);
																					setGamerule(world, true, GameRules.ADVANCE_TIME);
																					if (world instanceof ServerLevel _level) {
																						FallingBlockEntity.fall(_level, BlockPos.containing(x, y + 12, z), DoomBlockModBlocks.DOOM.get().defaultBlockState());
																						Entity entityToSpawn = EntityTypes.TNT.spawn(_level, BlockPos.containing(x, y, z), EntitySpawnReason.TRIGGERED);
																					}
																				});
																				DoomBlockMod.queueServerWork(320, () -> {
																					displayMessage(entity, "00:10");
																					spawnLightningBolt(world, x, y, z);
																				});
																				DoomBlockMod.queueServerWork(1320, () -> {
																					displayMessage(entity, "01:00");
																					tnt(world, x, y, z);
																				});
																				DoomBlockMod.queueServerWork(2520, () -> {
																					displayMessage(entity, "02:00");
																					tnt(world, x, y, z);
																				});
																				DoomBlockMod.queueServerWork(3720, () -> {
																					displayMessage(entity, "03:00!");
																					tnt(world, x, y, z);
																				});
																				DoomBlockMod.queueServerWork(4920, () -> {
																					displayMessage(entity, "04:00!!");
																					tnt(world, x, y, z);
																				});
																				DoomBlockMod.queueServerWork(5520, () -> {
																					displayMessage(entity, "04:30!!!");
																					tntStrenth(world, x, y, z);
																				});
																				DoomBlockMod.queueServerWork(5920, () -> {
																					displayMessage(entity, "04:50!!!!!");
																				});
																				DoomBlockMod.queueServerWork(6120, () -> {
																					setGamerule(world, false, GameRules.ADVANCE_TIME);
																					setGamerule(world, true, DoomBlockModGameRules.DOOM_BLOCKS_WORK.get());
																					spawnLightningBolt(world, x, y, z);
																					if (entity instanceof Player _plr) {
																						_player.giveExperiencePoints(5);
																						if (!_plr.level().isClientSide())
																							_player.sendSystemMessage(Component.literal((Component.translatable("doomBlocksWorkTrue.send_message").getString())), false);
																					}
																					playSoundSirena(world, x, y, z);
																					commandRun(world, x, y, z, "fill ~4 ~ ~4 ~-4 ~1 ~-4 air");
																					commandRun(world, x, y, z, "fill ~3 ~1 ~3 ~-3 ~1 ~-3 air");
																					commandRun(world, x, y, z, "fill ~2 ~2 ~2 ~-2 ~2 ~-2 air");
																					commandRun(world, x, y, z, "fill ~1 ~3 ~1 ~1 ~3 ~1 air");
																					world.setBlock(BlockPos.containing(x, y + 4, z), Blocks.AIR.defaultBlockState(), 3);
																					tntStrenth(world, x, y, z);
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

	private static boolean hasAllItemsInInventory(Entity entity, List<ItemStack> requiredItems) {
	    if (!(entity instanceof Player player)) {
	        return false;
	    }
	
	    var inventory = player.getInventory();
	
	    for (ItemStack required : requiredItems) {
	        boolean found = inventory.contains(stack ->
	            !stack.isEmpty() && ItemStack.isSameItem(stack, required)
	        );
	        if (!found) {
	            return false;
	        }
	    }
	    return true;
	}

	private static void tnt(Level world, double x, double y, double z) {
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

	private static void commandDiamondBlock(Level world, double x, double y, double z) {
		if (world instanceof ServerLevel _level) {
			_level.getServer().getCommands().performPrefixedCommand(
					new CommandSourceStack(CommandSource.NULL, new Vec3(x, y, z), Vec2.ZERO, _level, LevelBasedPermissionSet.OWNER, "", Component.literal(""), _level.getServer(), null)
							.withSuppressedOutput(),
					"fill ~4 ~ ~4 ~-4 ~1 ~-4 diamond_block");
			_level.getServer().getCommands().performPrefixedCommand(
					new CommandSourceStack(CommandSource.NULL, new Vec3(x, y, z), Vec2.ZERO, _level, LevelBasedPermissionSet.OWNER, "", Component.literal(""), _level.getServer(), null)
							.withSuppressedOutput(),
					"fill ~3 ~1 ~3 ~-3 ~1 ~-3 diamond_block");
			_level.getServer().getCommands().performPrefixedCommand(
					new CommandSourceStack(CommandSource.NULL, new Vec3(x, y, z), Vec2.ZERO, _level, LevelBasedPermissionSet.OWNER, "", Component.literal(""), _level.getServer(), null)
							.withSuppressedOutput(),
					"fill ~2 ~2 ~2 ~-2 ~2 ~-2 diamond_block");
			_level.getServer().getCommands().performPrefixedCommand(
					new CommandSourceStack(CommandSource.NULL, new Vec3(x, y, z), Vec2.ZERO, _level, LevelBasedPermissionSet.OWNER, "", Component.literal(""), _level.getServer(), null)
							.withSuppressedOutput(),
					"fill ~1 ~3 ~1 ~1 ~3 ~1 diamond_block");
		}
	}

	private static void spawnLightningBolt(Level world, double x, double y, double z) {
		if (world instanceof ServerLevel _level) {
			LightningBolt entityToSpawn = EntityTypes.LIGHTNING_BOLT.create(_level, EntitySpawnReason.TRIGGERED);
			entityToSpawn.snapTo(Vec3.atBottomCenterOf(BlockPos.containing(x, y, z)));
			entityToSpawn.setVisualOnly(true);
			_level.addFreshEntity(entityToSpawn);
		}
	}

	private static void playSoundSirena(Level world, double x, double y, double z) {
		if (!world.isClientSide()) {
			world.playSound(null, BlockPos.containing(x, y, z), BuiltInRegistries.SOUND_EVENT.getValue(Identifier.parse("doom_block:sirena")), SoundSource.NEUTRAL, 1, 1);
		} else {
			world.playLocalSound(x, y, z, BuiltInRegistries.SOUND_EVENT.getValue(Identifier.parse("doom_block:sirena")), SoundSource.NEUTRAL, 1, 1, false);
		}
	}

	private static void commandRun(Level world, double x, double y, double z, String command) {
		if (world instanceof ServerLevel _level) {
			_level.getServer().getCommands().performPrefixedCommand(
			new CommandSourceStack(CommandSource.NULL, new Vec3(x, y, z), Vec2.ZERO, _level, LevelBasedPermissionSet.OWNER, "", Component.literal(""), _level.getServer(), null)
					.withSuppressedOutput(),
			command);
		}
	}

	private static void displayMessage(Entity entity, String message) {
		if (entity instanceof Player _plr && !_plr.level().isClientSide())
			_plr.sendSystemMessage(Component.literal(message));
	}

	private static void tntStrenth(Level world, double x, double y, double z) {
		if (!world.isClientSide())
			world.explode(null, x, y, z, 12, Level.ExplosionInteraction.BLOCK);
	}

	public static boolean isSculkSensorAt(Level world, double x, double y, double z) {
	    BlockPos pos = BlockPos.containing(x, y, z);
	    return world.getBlockState(pos).getBlock() == Blocks.SCULK_SENSOR;
	}

	public static void removeItem(Player player, Item item) {
	    ItemStack template = new ItemStack(item);
	    player.getInventory().clearOrCountMatchingItems(
	        stack -> !stack.isEmpty() && stack.getItem() == item,
	        1,
	        player.inventoryMenu.getCraftSlots()
	    );
	}

	private static boolean hasAllAdvancements(Entity entity, String... keys) {
	    if (entity instanceof ServerPlayer _plr0) {
	        for (String key : keys) {
	            AdvancementHolder adv = _plr0.level().getServer()
	                    .getAdvancements()
	                    .get(Identifier.parse("minecraft:adventure/" + key));
	
	            if (adv == null || !_plr0.getAdvancements().getOrStartProgress(adv).isDone()) {
	                return false;
	            }
	        }
	    }
	    return true;
	}

	private static void setGamerule(Level world, boolean value, GameRule<Boolean> rule) {
	    if (world instanceof ServerLevel serverLevel) {
	        serverLevel.getGameRules().set(rule, value, serverLevel.getServer());
	    }
	}
}
