package com.sculkplague.infection;

import net.minecraft.nbt.NbtCompound;
import net.minecraft.nbt.NbtElement;
import net.minecraft.nbt.NbtList;
import net.minecraft.server.world.ServerWorld;
import net.minecraft.util.math.BlockPos;
import net.minecraft.world.PersistentState;
import net.minecraft.world.PersistentStateManager;

import java.util.HashMap;
import java.util.Map;

public class InfectionPersistentState extends PersistentState {
    private final Map<BlockPos, Long> scheduledInfections = new HashMap<>();
    private final Map<BlockPos, Long> lastInfectionTime = new HashMap<>();

    public InfectionPersistentState() {
    }

    public static InfectionPersistentState get(ServerWorld world) {
        PersistentStateManager manager = world.getPersistentStateManager();
        return manager.getOrCreate(
            InfectionPersistentState::fromNbt,
            InfectionPersistentState::new,
            "sculkplague_infection"
        );
    }

    public static InfectionPersistentState fromNbt(NbtCompound nbt) {
        InfectionPersistentState state = new InfectionPersistentState();
        
        NbtList scheduledList = nbt.getList("ScheduledInfections", NbtElement.COMPOUND_TYPE);
        for (int i = 0; i < scheduledList.size(); i++) {
            NbtCompound entry = scheduledList.getCompound(i);
            BlockPos pos = BlockPos.fromLong(entry.getLong("Pos"));
            long time = entry.getLong("Time");
            state.scheduledInfections.put(pos, time);
        }
        
        NbtList cooldownList = nbt.getList("LastInfectionTime", NbtElement.COMPOUND_TYPE);
        for (int i = 0; i < cooldownList.size(); i++) {
            NbtCompound entry = cooldownList.getCompound(i);
            BlockPos pos = BlockPos.fromLong(entry.getLong("Pos"));
            long time = entry.getLong("Time");
            state.lastInfectionTime.put(pos, time);
        }
        
        return state;
    }

    @Override
    public NbtCompound writeNbt(NbtCompound nbt) {
        NbtList scheduledList = new NbtList();
        for (Map.Entry<BlockPos, Long> entry : scheduledInfections.entrySet()) {
            NbtCompound compound = new NbtCompound();
            compound.putLong("Pos", entry.getKey().asLong());
            compound.putLong("Time", entry.getValue());
            scheduledList.add(compound);
        }
        nbt.put("ScheduledInfections", scheduledList);
        
        NbtList cooldownList = new NbtList();
        for (Map.Entry<BlockPos, Long> entry : lastInfectionTime.entrySet()) {
            NbtCompound compound = new NbtCompound();
            compound.putLong("Pos", entry.getKey().asLong());
            compound.putLong("Time", entry.getValue());
            cooldownList.add(compound);
        }
        nbt.put("LastInfectionTime", cooldownList);
        
        return nbt;
    }

    public Map<BlockPos, Long> getScheduledInfections() {
        return scheduledInfections;
    }

    public Map<BlockPos, Long> getLastInfectionTime() {
        return lastInfectionTime;
    }
}
