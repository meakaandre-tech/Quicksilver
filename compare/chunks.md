# Chunk scenes (P2-4)

## core / churn

| round | side | finished | mspt avg | p99 | max | over 50 ms | load ms/tick (in tick) | save ms/tick (in tick) | autosave ms/tick | autosave ticks (ms) | slowest ticks |
|---|---|---|---|---|---|---|---|---|---|---|---|
| 1 | vanilla | yes | 15.626 | 182.427 | 2017.406 | 33 | 0.050 (0.043) | 1.432 (1.427) | 1.430 | - | 220: 2017.4, 87: 388.6, 103: 387.2, 128: 345.7, 36: 264.1 |
| 1 | quicksilver | yes | 15.089 | 164.826 | 1703.589 | 33 | 0.032 (0.030) | 1.465 (1.460) | 1.448 | - | 220: 1703.6, 128: 433.7, 87: 396.2, 103: 293.4, 26: 191.2 |
| 2 | vanilla | yes | 15.721 | 231.653 | 2018.229 | 31 | 0.043 (0.040) | 1.368 (1.360) | 1.358 | - | 220: 2018.2, 128: 540.7, 87: 407.5, 103: 300.0, 60: 245.1 |
| 2 | quicksilver | yes | 15.591 | 186.208 | 2162.908 | 33 | 0.063 (0.058) | 1.205 (1.200) | 1.190 | - | 220: 2162.9, 87: 457.0, 128: 379.7, 103: 291.9, 36: 199.9 |
| 3 | vanilla | yes | 16.331 | 210.061 | 2283.795 | 33 | 0.053 (0.050) | 1.402 (1.393) | 1.390 | - | 220: 2283.8, 128: 508.3, 87: 446.4, 103: 359.1, 31: 242.7 |
| 3 | quicksilver | yes | 14.716 | 179.948 | 1792.607 | 29 | 0.058 (0.053) | 1.145 (1.143) | 1.128 | - | 220: 1792.6, 103: 466.2, 128: 400.2, 87: 342.3, 36: 212.0 |

| measure | vanilla median | Quicksilver median | Quicksilver / vanilla, median of rounds (range) | gated: trimmed geometric mean of rounds |
|---|---|---|---|---|
| MSPT average | 15.721 | 15.089 | 0.966 (0.90 to 0.99) | 0.966 |
| MSPT p99 | 210.061 | 179.948 | 0.857 (0.80 to 0.90) | 0.857 |
| slowest tick (ms) | 2018.229 | 1792.607 | 0.844 (0.78 to 1.07) | 0.844 |
| ticks over 50 ms | 33 | 33 | 1.000 (0.88 to 1.06) | 1.000 |
| chunk load, ms per tick (server thread) | 0.050 | 0.058 | 1.094 (0.63 to 1.46) | 1.094 |
|   of it in the tick | 0.043 | 0.053 | 1.066 (0.69 to 1.46) | 1.066 |
| chunk save, ms per tick (server thread) | 1.402 | 1.205 | 0.881 (0.82 to 1.02) | 0.881 |
|   of it in the tick | 1.393 | 1.200 | 0.882 (0.82 to 1.02) | 0.882 |
| autosave, ms per tick | 1.390 | 1.190 | 0.876 (0.81 to 1.01) | 0.876 |
| save-all tick (ms, mean of the script's) | - | - | - (- to -) | - |
| save-all flush tick (ms) | - | - | - (- to -) | - |
| autosave tick (ms, the game's own) | - | - | - (- to -) | - |

<details><summary>vanilla round 1: server thread by phase (samples, about 1 ms each; window 9441 ms, 28212 samples outside, 0 untimed)</summary>

| phase | in tick (Java / native) | between ticks (Java / native) | ms per tick, all | allocated MB |
|---|---|---|---|---|
| autosave | 781 / 74 | 3 / 0 | 1.430 | 1626.7 |
| chunk save | 0 / 0 | 0 / 0 | 0.000 | 0.0 |
| entity save | 1 / 0 | 0 / 0 | 0.002 | 0.0 |
| POI save | 0 / 0 | 0 / 0 | 0.000 | 0.0 |
| chunk load | 11 / 0 | 1 / 0 | 0.020 | 44.1 |
| chunk to full (promote) | 15 / 0 | 1 / 0 | 0.027 | 1.5 |
| entity load | 0 / 0 | 2 / 0 | 0.003 | 0.0 |
| POI load | 0 / 0 | 0 / 0 | 0.000 | 0.0 |
| chunk unload | 18 / 1 | 0 / 0 | 0.032 | 1.0 |
| light | 0 / 0 | 0 / 0 | 0.000 | 16.6 |
| chunk system (tickets, holders, tasks) | 335 / 85 | 6 / 0 | 0.710 | 223.7 |
| tick, other | 196 / 3 | 0 / 0 | 0.332 | 52.6 |
| idle or other | 0 / 0 | 14 / 0 | 0.023 | 0.0 |

Top chunk methods (inclusive): MinecraftServer.runServer 1328, MinecraftServer.lambda$spin$0 1325, DedicatedServer.tickServer 1321, MinecraftServer.tickServer 1321, MinecraftServer.processPacketsAndTick 1321, Thread.run 1321, CiChunks.startTick 1091, Harness.startTick 1091, ServerTickEvents.lambda$static$1 1090, SaveAllCommand.lambda$register$0 858, MinecraftServer.saveEverything 858, ContextChain.runExecutable$mixinextras$wrapped$10 858, SaveAllCommand.saveAll 858, ContextChain.mixinextras$bridge$runExecutable$mixinextras$wrapped$10$11 858, CommandDispatcher.execute 857, ContextChain.executeAll 857, ContextChain.runExecutable 857, Harness.command 856, DedicatedServer.saveAllChunks 850, MinecraftServer.saveAllChunks 849, ServerLevel.save 743, ServerChunkCache.save 682, ChunkMap.saveAllChunks 682, ChunkMap.saveChunkIfNeeded 674, ChunkMap.save 658, SerializableChunkData.copyOf 647, LevelChunkSection.copy 344, LevelChunkSection.<init> 343, PalettedContainer.copy 343, PalettedContainer.<init> 311, PalettedContainer$Data.copy 298, MinecraftServer.tickChildren 232, ServerLevel.tick 232, Level.getChunk 231, ServerChunkCache.getChunk 231, ServerChunkCache.tick 229, LevelReader.getChunk 229, Level.getBlockState 228, LevelWriter.setBlock 186, Level.setBlock 186, CollectingNeighborUpdater.runUpdates 179, BlockBehaviour$BlockStateBase.updateNeighbourShapes 179, CollectingNeighborUpdater.shapeUpdate 179, CollectingNeighborUpdater.addAndRun 179, CollectingNeighborUpdater$ShapeUpdate.runNext 179, NeighborUpdater.executeShapeUpdate 179, Level.neighborShapeChanged 179, ServerChunkCache.runDistanceManagerUpdates 177, DistanceManager.runAllUpdates 170, DynamicGraphMinFixedPoint.runUpdates 136, LoadingChunkTracker.runDistanceUpdates 135, BlockableEventLoop.managedBlock 112, ChunkTracker.checkNeighborsAfterUpdate 108, DynamicGraphMinFixedPoint.checkNeighbor 105, DynamicGraphMinFixedPoint.checkEdge 99, BlockableEventLoop.waitForTasks 86, LevelStorageSource$LevelStorageAccess.saveDataTag 86, Thread.yield 85, Thread.yield0 85, LoadingChunkTracker.getLevel 85

Top chunk methods (self): PalettedContainer$Data.copy 287, Thread.yield0 85, Long2ObjectLinkedOpenHashMap.get 76, Long2ObjectFunctions$SynchronizedFunction.get 45, ServerChunkCache.getChunk 44, UnixFileDispatcherImpl.write0 40, Long2ObjectOpenHashMap.get 35, PalettedContainer.copy 32, Comparator.lambda$comparingLong$6043328a$1 28, DataLayer.<init> 17, Collections$UnmodifiableCollection$1.hasNext 17, HashMap.putVal 15, PalettedContainer.<init> 13, Long2ByteOpenHashMap.find 13, LongOpenHashSet.contains 12, DirectMethodHandle.allocateInstance 11, ConcurrentLinkedQueue.offer 11, Deflater.init 11, LevelChunkTicks.pack 10, UnixNativeDispatcher.unlink0 10, Long2ByteOpenHashMap.get 9, ChunkMap.saveChunkIfNeeded 9, LongLinkedOpenHashSet.rehash 9, ChunkMap.saveAllChunks 8, ShortArrayList.copyArrayFromSafe 8, Long2ObjectOpenHashMap.getOrDefault 8, ConcurrentLinkedQueue.size 7, Arrays.copyOf 6, LongLinkedOpenHashSet.add 6, CompletableFuture.reportJoin 5

Threads (all samples in the window): Worker-Main 5014, Netty Epoll IO  4742, Server thread 1547, IO-Worker 853, Keep-Alive-Timer 1, JFR Periodic Tasks 1

</details>

<details><summary>quicksilver round 1: server thread by phase (samples, about 1 ms each; window 9191 ms, 25971 samples outside, 0 untimed)</summary>

| phase | in tick (Java / native) | between ticks (Java / native) | ms per tick, all | allocated MB |
|---|---|---|---|---|
| autosave | 702 / 164 | 3 / 0 | 1.448 | 918.8 |
| chunk save | 0 / 0 | 0 / 0 | 0.000 | 0.0 |
| entity save | 8 / 0 | 0 / 0 | 0.013 | 14.0 |
| POI save | 2 / 0 | 0 / 0 | 0.003 | 0.0 |
| chunk load | 3 / 0 | 0 / 0 | 0.005 | 5.0 |
| chunk to full (promote) | 14 / 0 | 1 / 0 | 0.025 | 0.0 |
| entity load | 1 / 0 | 0 / 0 | 0.002 | 0.0 |
| POI load | 0 / 0 | 0 / 0 | 0.000 | 0.0 |
| chunk unload | 23 / 0 | 0 / 0 | 0.038 | 0.0 |
| light | 0 / 0 | 0 / 0 | 0.000 | 29.0 |
| chunk system (tickets, holders, tasks) | 335 / 71 | 7 / 0 | 0.688 | 301.9 |
| tick, other | 258 / 3 | 0 / 0 | 0.435 | 104.6 |
| idle or other | 0 / 0 | 20 / 0 | 0.033 | 0.0 |

Top chunk methods (inclusive): MinecraftServer.runServer 1329, MinecraftServer.lambda$spin$0 1328, Thread.run 1327, DedicatedServer.tickServer 1323, MinecraftServer.tickServer 1323, MinecraftServer.processPacketsAndTick 1322, CiChunks.startTick 1079, ServerTickEvents.lambda$static$1 1078, Harness.startTick 1078, ContextChain.executeAll 869, ContextChain.mixinextras$bridge$runExecutable$mixinextras$wrapped$10$11 869, ContextChain.runExecutable$mixinextras$wrapped$10 869, SaveAllCommand.saveAll 869, MinecraftServer.saveEverything 869, SaveAllCommand.lambda$register$0 869, ContextChain.runExecutable 869, CommandDispatcher.execute 868, Harness.command 868, DedicatedServer.saveAllChunks 860, MinecraftServer.saveAllChunks 858, ServerLevel.save 674, ServerChunkCache.save 606, ChunkMap.saveAllChunks 605, ChunkMap.saveChunkIfNeeded 594, ChunkMap.save 577, SerializableChunkData.copyOf 568, MinecraftServer.tickChildren 247, ServerLevel.tick 247, LevelChunkSection.copy 238, LevelChunkSection.<init> 236, ServerChunkCache.tick 235, Level.getChunk 208, ServerChunkCache.getChunk 207, LevelReader.getChunk 204, Level.getBlockState 204, ServerChunkCache.runDistanceManagerUpdates 191, DistanceManager.runAllUpdates 181, LevelStorageSource$LevelStorageAccess.saveDataTag 172, LevelStorageSource$LevelStorageAccess.saveLevelData 166, LevelWriter.setBlock 159, Level.setBlock 159, CollectingNeighborUpdater.addAndRun 151, CollectingNeighborUpdater.runUpdates 151, BlockBehaviour$BlockStateBase.updateNeighbourShapes 151, Level.neighborShapeChanged 151, NeighborUpdater.executeShapeUpdate 151, CollectingNeighborUpdater.shapeUpdate 151, CollectingNeighborUpdater$ShapeUpdate.runNext 151, DynamicGraphMinFixedPoint.runUpdates 135, LoadingChunkTracker.runDistanceUpdates 135, LightEngine.getDataLayerData 112, LayerLightSectionStorage.getDataLayerData 112, PalettedContainer.handler$zom000$quicksilver$share 109, PalettedContainerInvoker.quicksilver$create 109, PalettedContainer.copy 109, PalettedContainer.create$quicksilver_$md$9938fd$0 109, ChunkTracker.checkNeighborsAfterUpdate 103, DynamicGraphMinFixedPoint.checkNeighbor 99, DynamicGraphMinFixedPoint.checkEdge 88, BlockableEventLoop.managedBlock 85

Top chunk methods (self): LevelChunkSection.<init> 127, PalettedContainer.create$quicksilver_$md$9938fd$0 109, Thread.yield0 70, UnixNativeDispatcher.unlink0 69, UnixFileDispatcherImpl.write0 52, LongOpenHashSet.contains 49, Long2ObjectFunctions$SynchronizedFunction.get 48, Long2ObjectOpenHashMap.get 48, ServerChunkCache.getChunk 44, Comparator.lambda$comparingLong$6043328a$1 42, SerializableChunkData.copyOf 39, Long2ObjectLinkedOpenHashMap.get 28, LongLinkedOpenHashSet.add 19, LayerLightSectionStorage.getDataLayerData 16, ConcurrentLinkedQueue.size 14, LongLinkedOpenHashSet.rehash 14, Deflater.init 14, ChunkMap.saveChunkIfNeeded 12, UnixNativeDispatcher.open0 12, ChunkMap.saveAllChunks 10, ArrayList.<init> 9, ConcurrentLinkedQueue.offer 9, Long2ByteOpenHashMap.get 8, HashMap.putVal 8, Long2ObjectOpenHashMap.getOrDefault 8, CompletableFuture.join 7, DistanceManager.runAllUpdates 7, AbstractConsecutiveExecutor.schedule 7, LevelChunkTicks.pack 7, ChunkMap.getPlayers 6

Threads (all samples in the window): Worker-Main 4973, Netty Epoll IO  4473, Server thread 1615, IO-Worker 972

</details>

<details><summary>vanilla, all rounds: inside loads and saves (samples under each method, its callees)</summary>

- **MinecraftServer.saveEverything** 2507: DedicatedServer.saveAllChunks 2472, MinecraftServer.warnOnLowDiskSpace 35<br>two down: DedicatedServer.saveAllChunks > MinecraftServer.saveAllChunks 2470, MinecraftServer.warnOnLowDiskSpace > LevelStorageSource$LevelStorageAccess.checkForLowDiskSpace 35, DedicatedServer.saveAllChunks > NotificationManager.serverSaveCompleted 2
- **ServerLevel.save** 2161: ServerChunkCache.save 1979, PersistentEntitySectionManager.autoSave 135, ServerLevel.saveLevelData 47<br>two down: ServerChunkCache.save > ChunkMap.saveAllChunks 1979, PersistentEntitySectionManager.autoSave > AbstractLongCollection.forEach 118, ServerLevel.saveLevelData > SavedDataStorage.scheduleSave 46, PersistentEntitySectionManager.autoSave > PersistentEntitySectionManager.getAllChunksToSave 15, PersistentEntitySectionManager.autoSave > DirectMethodHandle.allocateInstance 1
- **ChunkMap.saveAllChunks** 1979: ChunkMap.saveChunkIfNeeded 1948, Long2ObjectLinkedOpenHashMap$ValueIterator.next 5, Long2LongOpenHashMap.clear 2<br>two down: ChunkMap.saveChunkIfNeeded > ChunkMap.save 1893, ChunkMap.saveChunkIfNeeded > GenerationChunkHolder.getLatestChunk 21, Long2ObjectLinkedOpenHashMap$ValueIterator.next > Long2ObjectLinkedOpenHashMap$MapIterator.nextEntry 5, ChunkMap.saveChunkIfNeeded > Long2LongOpenHashMap.getOrDefault 4, ChunkMap.saveChunkIfNeeded > Long2LongOpenHashMap.put 1
- **ChunkMap.save** 1893: SerializableChunkData.copyOf 1858, CompletableFuture.supplyAsync 15, SimpleRegionStorage.write 13, CompletableFuture.handle 1, DirectMethodHandle.allocateInstance 1, ChunkAccess.tryMarkSaved 1, ChunkMap.markPosition 1<br>two down: SerializableChunkData.copyOf > LevelChunkSection.copy 933, SerializableChunkData.copyOf > LightEngine.getDataLayerData 302, SerializableChunkData.copyOf > LevelChunk.getTicksForSerialization 127, SerializableChunkData.copyOf > LevelChunk.getBlockEntityNbtForSaving 121, SerializableChunkData.copyOf > SerializableChunkData.packStructureData 116, SerializableChunkData.copyOf > ReferencePipeline.toArray 51, SerializableChunkData.copyOf > DataLayer.copy 42, SerializableChunkData.copyOf > ChunkAccess.getBlockEntitiesPos 33, SerializableChunkData.copyOf > Collections$UnmodifiableCollection$1.hasNext 19, SerializableChunkData.copyOf > Heightmap.getRawData 16, CompletableFuture.supplyAsync > CompletableFuture.asyncSupplyStage 14, SimpleRegionStorage.write > IOWorker.store 13
- **SerializableChunkData.copyOf** 1858: LevelChunkSection.copy 933, LightEngine.getDataLayerData 302, LevelChunk.getTicksForSerialization 127, LevelChunk.getBlockEntityNbtForSaving 121, SerializableChunkData.packStructureData 116, ReferencePipeline.toArray 51, DataLayer.copy 42, ChunkAccess.getBlockEntitiesPos 33, Collections$UnmodifiableCollection$1.hasNext 18, Heightmap.getRawData 16, LevelLightEngine.getMaxLightSection 7, ChunkAccess.getAllStarts 6<br>two down: LevelChunkSection.copy > LevelChunkSection.<init> 929, LightEngine.getDataLayerData > LayerLightSectionStorage.getDataLayerData 302, LevelChunk.getTicksForSerialization > LevelChunkTicks.pack 127, LevelChunk.getBlockEntityNbtForSaving > BlockEntity.saveWithFullMetadata 117, SerializableChunkData.packStructureData > StructureStart.createTag 79, ReferencePipeline.toArray > AbstractPipeline.evaluateToArrayNode 51, DataLayer.copy > DataLayer.<init> 39, ChunkAccess.getBlockEntitiesPos > AbstractCollection.addAll 21, ChunkAccess.getBlockEntitiesPos > Sets.newHashSet 12, SerializableChunkData.packStructureData > CompoundTag.put 7, LevelLightEngine.getMaxLightSection > LevelLightEngine.getLightSectionCount 6, ChunkAccess.getAllStarts > Collections.unmodifiableMap 6
- **DistanceManager.runAllUpdates** 554: LoadingChunkTracker.runDistanceUpdates 423, ChunkHolder.updateFutures 97, GenerationChunkHolder.updateHighestAllowedStatus 7, ReferenceOpenHashSet$SetIterator.next 6, ReferenceOpenHashSet.clear 6, ReferenceOpenHashSet.iterator 2, DistanceManager$FixedPlayerDistanceChunkTracker.runAllUpdates 1<br>two down: LoadingChunkTracker.runDistanceUpdates > DynamicGraphMinFixedPoint.runUpdates 423, ChunkHolder.updateFutures > ChunkMap.onLevelChange 54, ChunkHolder.updateFutures > ChunkMap.prepareAccessibleChunk 26, ChunkHolder.updateFutures > ChunkHolder.demoteFullChunk 8, ReferenceOpenHashSet.clear > Arrays.fill 6, GenerationChunkHolder.updateHighestAllowedStatus > GenerationChunkHolder.failAndClearPendingFuturesBetween 5, ChunkHolder.updateFutures > ChunkHolder.scheduleFullChunkPromotion 3, ReferenceOpenHashSet.iterator > ReferenceOpenHashSet.iterator 2, ChunkHolder.updateFutures > DirectMethodHandle.allocateInstance 1, DistanceManager$FixedPlayerDistanceChunkTracker.runAllUpdates > DynamicGraphMinFixedPoint.runUpdates 1, GenerationChunkHolder.updateHighestAllowedStatus > ChunkLevel.generationStatus 1
- **PersistentEntitySectionManager.autoSave** 135: AbstractLongCollection.forEach 118, PersistentEntitySectionManager.getAllChunksToSave 15, DirectMethodHandle.allocateInstance 1<br>two down: AbstractLongCollection.forEach > LongIterable.forEach 118, PersistentEntitySectionManager.getAllChunksToSave > LongOpenHashSet.add 5, PersistentEntitySectionManager.getAllChunksToSave > EntitySectionStorage.getAllChunksWithExistingSections 3, PersistentEntitySectionManager.getAllChunksToSave > Long2ObjectOpenHashMap$FastEntryIterator.next 1, PersistentEntitySectionManager.getAllChunksToSave > Long2ObjectMaps$1.iterator 1, PersistentEntitySectionManager.getAllChunksToSave > Long2ObjectMaps.fastIterable 1
- **ChunkMap.processUnloads** 68: ConcurrentLinkedQueue.size 39, ChunkMap.scheduleUnload 10, CompletableFuture$Completion.run 8, LongOpenHashSet$SetIterator.remove 4, LongOpenHashSet$SetIterator.nextLong 3, LongOpenHashSet.iterator 1, Long2ObjectLinkedOpenHashMap.get 1, Long2ObjectLinkedOpenHashMap.put 1<br>two down: CompletableFuture$Completion.run > CompletableFuture$UniRun.tryFire 8, ChunkMap.scheduleUnload > CompletableFuture.thenRunAsync 4, LongOpenHashSet$SetIterator.remove > LongOpenHashSet$SetIterator.shiftKeys 4, ChunkMap.scheduleUnload > MethodHandleNatives.linkCallSite 2, LongOpenHashSet.iterator > LongOpenHashSet$SetIterator.<init> 1, ChunkMap.scheduleUnload > DirectMethodHandle.allocateInstance 1, ChunkMap.scheduleUnload > CompletableFuture.whenComplete 1, LongOpenHashSet$SetIterator.nextLong > LongArrayList.getLong 1, Long2ObjectLinkedOpenHashMap.put > Long2ObjectLinkedOpenHashMap.find 1
- **SerializableChunkData.read** 26: PoiManager.checkConsistencyWithBlocks 13, SerializableChunkData.unpackStructureReferences 3, SerializableChunkData.unpackStructureStart 3, LevelHeightAccessor.getSectionIndexFromSectionY 1, LevelChunk.<init> 1, ChunkAccess.setAllReferences 1, Objects.equals 1<br>two down: PoiManager.checkConsistencyWithBlocks > SectionStorage.getOrLoad 10, SerializableChunkData.unpackStructureReferences > CompoundTag.forEach 3, PoiManager.checkConsistencyWithBlocks > Util.ifElse 3, SerializableChunkData.unpackStructureStart > StructureStart.loadStaticStart 1, LevelHeightAccessor.getSectionIndexFromSectionY > LevelHeightAccessor.getMinSectionY 1, LevelChunk.<init> > ChunkAccess.<init> 1, ChunkAccess.setAllReferences > HashMap.putAll 1, Objects.equals > ChunkPos.equals 1
- **LevelChunk.runPostLoad** 17: SerializableChunkData.lambda$postLoadChunk$0 17<br>two down: SerializableChunkData.lambda$postLoadChunk$0 > BlockEntity.loadStatic 16
- **LevelChunk.<init>** 1: ChunkAccess.<init> 1<br>two down: ChunkAccess.<init> > ChunkAccess.replaceMissingSections 1

</details>

<details><summary>quicksilver, all rounds: inside loads and saves (samples under each method, its callees)</summary>

- **MinecraftServer.saveEverything** 2260: DedicatedServer.saveAllChunks 2235, MinecraftServer.warnOnLowDiskSpace 25<br>two down: DedicatedServer.saveAllChunks > MinecraftServer.saveAllChunks 2233, MinecraftServer.warnOnLowDiskSpace > LevelStorageSource$LevelStorageAccess.checkForLowDiskSpace 24, DedicatedServer.saveAllChunks > NotificationManager.serverSaveCompleted 1, DedicatedServer.saveAllChunks > NotificationManager.serverSaveStarted 1
- **ServerLevel.save** 1800: ServerChunkCache.save 1622, PersistentEntitySectionManager.autoSave 130, ServerLevel.saveLevelData 46<br>two down: ServerChunkCache.save > ChunkMap.saveAllChunks 1620, PersistentEntitySectionManager.autoSave > AbstractLongCollection.forEach 115, ServerLevel.saveLevelData > SavedDataStorage.scheduleSave 45, PersistentEntitySectionManager.autoSave > PersistentEntitySectionManager.getAllChunksToSave 15, ServerChunkCache.save > ServerChunkCache.runDistanceManagerUpdates 1
- **ChunkMap.saveAllChunks** 1620: ChunkMap.saveChunkIfNeeded 1595, Long2ObjectLinkedOpenHashMap$ValueIterator.next 4, Util.getMillis 1, Long2ObjectLinkedOpenHashMap$1.iterator 1<br>two down: ChunkMap.saveChunkIfNeeded > ChunkMap.save 1555, ChunkMap.saveChunkIfNeeded > GenerationChunkHolder.getLatestChunk 16, Long2ObjectLinkedOpenHashMap$ValueIterator.next > Long2ObjectLinkedOpenHashMap$MapIterator.nextEntry 4, Util.getMillis > Util.getNanos 1, Long2ObjectLinkedOpenHashMap$1.iterator > Long2ObjectLinkedOpenHashMap$ValueIterator.<init> 1, ChunkMap.saveChunkIfNeeded > Long2LongOpenHashMap.getOrDefault 1
- **ChunkMap.save** 1555: SerializableChunkData.copyOf 1519, CompletableFuture.supplyAsync 13, SimpleRegionStorage.write 11, ChunkMap.markPosition 4, CompletableFuture.handle 3<br>two down: SerializableChunkData.copyOf > LevelChunkSection.copy 622, SerializableChunkData.copyOf > LightEngine.getDataLayerData 307, SerializableChunkData.copyOf > LevelChunk.getTicksForSerialization 148, SerializableChunkData.copyOf > LevelChunk.getBlockEntityNbtForSaving 104, SerializableChunkData.copyOf > SerializableChunkData.packStructureData 98, SerializableChunkData.copyOf > ReferencePipeline.toArray 40, SerializableChunkData.copyOf > ChunkAccess.getBlockEntitiesPos 28, SerializableChunkData.copyOf > DataLayer.copy 28, SerializableChunkData.copyOf > Collections$UnmodifiableCollection$1.hasNext 20, CompletableFuture.supplyAsync > CompletableFuture.asyncSupplyStage 13, SimpleRegionStorage.write > IOWorker.store 11, SerializableChunkData.copyOf > Collections$UnmodifiableCollection$1.next 7
- **SerializableChunkData.copyOf** 1519: LevelChunkSection.copy 622, LightEngine.getDataLayerData 307, LevelChunk.getTicksForSerialization 148, LevelChunk.getBlockEntityNbtForSaving 104, SerializableChunkData.packStructureData 98, ReferencePipeline.toArray 40, ChunkAccess.getBlockEntitiesPos 28, DataLayer.copy 28, Collections$UnmodifiableCollection$1.hasNext 20, Collections$UnmodifiableCollection$1.next 7, Heightmap.getRawData 7, ArrayList.add 6<br>two down: LevelChunkSection.copy > LevelChunkSection.<init> 615, LightEngine.getDataLayerData > LayerLightSectionStorage.getDataLayerData 307, LevelChunk.getTicksForSerialization > LevelChunkTicks.pack 145, LevelChunk.getBlockEntityNbtForSaving > BlockEntity.saveWithFullMetadata 94, SerializableChunkData.packStructureData > StructureStart.createTag 56, ReferencePipeline.toArray > AbstractPipeline.evaluateToArrayNode 40, DataLayer.copy > DataLayer.<init> 26, ChunkAccess.getBlockEntitiesPos > AbstractCollection.addAll 16, ChunkAccess.getBlockEntitiesPos > Sets.newHashSet 12, LevelChunk.getBlockEntityNbtForSaving > LevelChunk.getBlockEntity 8, SerializableChunkData.packStructureData > MappedRegistry.getKey 8, ArrayList.add > ArrayList.add 7
- **DistanceManager.runAllUpdates** 548: LoadingChunkTracker.runDistanceUpdates 402, ChunkHolder.updateFutures 113, GenerationChunkHolder.updateHighestAllowedStatus 7, ReferenceOpenHashSet.clear 5, ReferenceOpenHashSet$SetIterator.next 4<br>two down: LoadingChunkTracker.runDistanceUpdates > DynamicGraphMinFixedPoint.runUpdates 401, ChunkHolder.updateFutures > ChunkMap.onLevelChange 58, ChunkHolder.updateFutures > ChunkMap.prepareAccessibleChunk 34, ChunkHolder.updateFutures > ChunkHolder.demoteFullChunk 8, ChunkHolder.updateFutures > ChunkHolder.scheduleFullChunkPromotion 8, ReferenceOpenHashSet.clear > Arrays.fill 5, GenerationChunkHolder.updateHighestAllowedStatus > GenerationChunkHolder.failAndClearPendingFuturesBetween 5, GenerationChunkHolder.updateHighestAllowedStatus > ChunkLevel.generationStatus 2, ChunkHolder.updateFutures > ChunkHolder.addSaveDependency 1
- **PersistentEntitySectionManager.autoSave** 130: AbstractLongCollection.forEach 115, PersistentEntitySectionManager.getAllChunksToSave 15<br>two down: AbstractLongCollection.forEach > LongIterable.forEach 115, PersistentEntitySectionManager.getAllChunksToSave > LongOpenHashSet.add 6, PersistentEntitySectionManager.getAllChunksToSave > EntitySectionStorage.getAllChunksWithExistingSections 4, PersistentEntitySectionManager.getAllChunksToSave > Long2ObjectMaps$1.iterator 1, PersistentEntitySectionManager.getAllChunksToSave > Long2ObjectMaps.fastIterable 1
- **ChunkMap.processUnloads** 79: ConcurrentLinkedQueue.size 42, CompletableFuture$Completion.run 12, ChunkMap.scheduleUnload 8, LongOpenHashSet$SetIterator.remove 5, MinecraftServer.lambda$processPacketsAndTick$0 1, Long2ObjectLinkedOpenHashMap.get 1, Long2ObjectLinkedOpenHashMap.remove 1, Long2ObjectLinkedOpenHashMap.put 1, ChunkMap.saveChunksEagerly 1, ConcurrentLinkedQueue.poll 1<br>two down: CompletableFuture$Completion.run > CompletableFuture$UniRun.tryFire 12, ChunkMap.scheduleUnload > CompletableFuture.thenRunAsync 5, LongOpenHashSet$SetIterator.remove > LongOpenHashSet$SetIterator.shiftKeys 4, ChunkMap.scheduleUnload > MethodHandleNatives.linkCallSite 1, ChunkMap.scheduleUnload > CompletableFuture.whenComplete 1, ConcurrentLinkedQueue.size > ConcurrentLinkedQueue.first 1, ChunkMap.scheduleUnload > MethodHandleNatives.linkMethodHandleConstant 1, Long2ObjectLinkedOpenHashMap.put > Long2ObjectLinkedOpenHashMap.find 1
- **SerializableChunkData.read** 28: PoiManager.checkConsistencyWithBlocks 11, ImposterProtoChunk.<init> 5, LevelChunkTicks.<init> 3, SerializableChunkData.unpackStructureReferences 3, SerializableChunkData.unpackStructureStart 2, Objects.equals 1, ChunkAccess.addPackedPostProcess 1, LevelChunk.<init> 1, RegularEnumSet.remove 1<br>two down: PoiManager.checkConsistencyWithBlocks > SectionStorage.getOrLoad 9, ImposterProtoChunk.<init> > ProtoChunk.<init> 5, SerializableChunkData.unpackStructureReferences > CompoundTag.forEach 3, PoiManager.checkConsistencyWithBlocks > Util.ifElse 2, Objects.equals > ChunkPos.equals 1, ChunkAccess.addPackedPostProcess > ShortList.addAll 1, LevelChunkTicks.<init> > ScheduledTick.probe 1, SerializableChunkData.unpackStructureStart > StructureStart.loadStaticStart 1, LevelChunkTicks.<init> > ObjectOpenCustomHashSet.<init> 1, LevelChunkTicks.<init> > ImmutableCollections$AbstractImmutableList.iterator 1
- **LevelChunk.runPostLoad** 13: SerializableChunkData.lambda$postLoadChunk$0 13<br>two down: SerializableChunkData.lambda$postLoadChunk$0 > BlockEntity.loadStatic 13
- **LevelChunk.<init>** 1: <br>two down: 
- **ChunkMap.saveChunksEagerly** 1: <br>two down: 

</details>

Every save's content (each chunk tag serialised for saving, against the other vanilla rounds' saves of that chunk at the same game tick):

| round | side | chunks saved | saves | compared | at a tick vanilla's rounds differ | no vanilla save at that tick | chunks with a save none of vanilla's |
|---|---|---|---|---|---|---|---|
| 1 | vanilla | 357 | 13752 | 13750 | 0 | 2 | 0 |
| 1 | quicksilver | 357 | 14829 | 14096 | 0 | 733 | 0 |
| 2 | vanilla | 357 | 13996 | 13988 | 0 | 8 | 0 |
| 2 | quicksilver | 357 | 14202 | 14059 | 0 | 143 | 0 |
| 3 | vanilla | 357 | 14096 | 14043 | 0 | 53 | 0 |
| 3 | quicksilver | 357 | 13926 | 13916 | 0 | 10 | 0 |

Saved files against vanilla round 1 (every stored chunk; vanilla's rounds 2-3 are its noise):

| round | side | store | chunks | only one side | data differs (outside vanilla's noise) | same data, other bytes | keys that differ | header: place / time differs | not in the saved terrain |
|---|---|---|---|---|---|---|---|---|---|
| 1 | quicksilver | dimensions/minecraft/overworld/entities | 203 | 0 (0) | 0 (0) | 0 (0) | - | 4 / 7 | 1 |
| 1 | quicksilver | dimensions/minecraft/overworld/poi | 71 | 0 (0) | 0 (0) | 0 (0) | - | 0 / 1 | 0 |
| 1 | quicksilver | dimensions/minecraft/overworld/region | 9801 | 0 (0) | 0 (0) | 0 (0) | - | 274 / 357 | 0 |
| 2 | vanilla | dimensions/minecraft/overworld/entities | 203 | 0 (0) | 0 (0) | 0 (0) | - | 1 / 7 | 1 |
| 2 | vanilla | dimensions/minecraft/overworld/poi | 71 | 0 (0) | 0 (0) | 0 (0) | - | 0 / 1 | 0 |
| 2 | vanilla | dimensions/minecraft/overworld/region | 9801 | 0 (0) | 0 (0) | 0 (0) | - | 250 / 357 | 0 |
| 2 | quicksilver | dimensions/minecraft/overworld/entities | 203 | 0 (0) | 0 (0) | 0 (0) | - | 5 / 7 | 1 |
| 2 | quicksilver | dimensions/minecraft/overworld/poi | 71 | 0 (0) | 0 (0) | 0 (0) | - | 0 / 1 | 0 |
| 2 | quicksilver | dimensions/minecraft/overworld/region | 9801 | 0 (0) | 0 (0) | 0 (0) | - | 236 / 357 | 0 |
| 3 | vanilla | dimensions/minecraft/overworld/entities | 203 | 0 (0) | 0 (0) | 0 (0) | - | 4 / 7 | 1 |
| 3 | vanilla | dimensions/minecraft/overworld/poi | 71 | 0 (0) | 0 (0) | 0 (0) | - | 0 / 1 | 0 |
| 3 | vanilla | dimensions/minecraft/overworld/region | 9801 | 0 (0) | 0 (0) | 0 (0) | - | 253 / 357 | 0 |
| 3 | quicksilver | dimensions/minecraft/overworld/entities | 203 | 0 (0) | 0 (0) | 0 (0) | - | 3 / 7 | 1 |
| 3 | quicksilver | dimensions/minecraft/overworld/poi | 71 | 0 (0) | 0 (0) | 0 (0) | - | 0 / 1 | 0 |
| 3 | quicksilver | dimensions/minecraft/overworld/region | 9801 | 0 (0) | 0 (0) | 0 (0) | - | 272 / 357 | 0 |

Vanilla's noise (rounds 2-3 against 1): dimensions/minecraft/overworld/entities: 0 data, 0 bytes only, 0 one side, keys -; dimensions/minecraft/overworld/poi: 0 data, 0 bytes only, 0 one side, keys -; dimensions/minecraft/overworld/region: 0 data, 0 bytes only, 0 one side, keys -

Verify run (full runs: chunks verify mode, every shared section checked against a real copy): finished; cow-sections=on, verify=on; saved files against vanilla round 1: entities: 0 data, 0 bytes only, 0 one side (outside vanilla's rounds), poi: 0 data, 0 bytes only, 0 one side (outside vanilla's rounds), region: 0 data, 0 bytes only, 0 one side (outside vanilla's rounds)

## core / flyover

| round | side | finished | mspt avg | p99 | max | over 50 ms | load ms/tick (in tick) | save ms/tick (in tick) | autosave ms/tick | autosave ticks (ms) | slowest ticks |
|---|---|---|---|---|---|---|---|---|---|---|---|
| 1 | vanilla | yes | 1.696 | 7.138 | 17.134 | 0 | 0.190 (0.090) | 0.358 (0.358) | 0.000 | - | 360: 17.1, 576: 15.2, 352: 10.6, 120: 9.9, 224: 8.6 |
| 1 | quicksilver | yes | 1.761 | 8.098 | 17.964 | 0 | 0.203 (0.089) | 0.338 (0.338) | 0.000 | - | 232: 18.0, 1080: 17.6, 321: 10.0, 128: 9.7, 865: 9.3 |
| 2 | vanilla | yes | 1.824 | 8.186 | 20.038 | 0 | 0.206 (0.093) | 0.387 (0.387) | 0.000 | - | 1120: 20.0, 88: 17.9, 114: 15.1, 435: 13.0, 120: 10.6 |
| 2 | quicksilver | yes | 1.820 | 7.771 | 19.286 | 0 | 0.209 (0.085) | 0.362 (0.362) | 0.000 | - | 632: 19.3, 1075: 14.0, 212: 10.8, 352: 10.0, 144: 9.4 |
| 3 | vanilla | yes | 1.589 | 7.562 | 15.313 | 0 | 0.192 (0.074) | 0.353 (0.353) | 0.000 | - | 106: 15.3, 314: 11.6, 880: 10.0, 640: 8.9, 616: 8.9 |
| 3 | quicksilver | yes | 1.547 | 7.153 | 16.641 | 0 | 0.180 (0.073) | 0.290 (0.290) | 0.000 | - | 1016: 16.6, 1248: 13.3, 1075: 12.7, 740: 11.2, 96: 11.0 |
| 4 | vanilla | yes | 1.720 | 7.750 | 17.117 | 0 | 0.167 (0.075) | 0.349 (0.349) | 0.000 | - | 216: 17.1, 696: 16.8, 184: 15.6, 896: 14.9, 296: 13.2 |
| 4 | quicksilver | yes | 1.588 | 7.793 | 17.902 | 0 | 0.169 (0.072) | 0.308 (0.308) | 0.000 | - | 1176: 17.9, 240: 15.4, 1096: 14.8, 544: 13.0, 1123: 11.5 |
| 5 | vanilla | yes | 1.762 | 8.028 | 16.762 | 0 | 0.199 (0.081) | 0.363 (0.363) | 0.000 | - | 184: 16.8, 128: 15.0, 152: 14.6, 1040: 10.7, 1096: 10.2 |
| 5 | quicksilver | yes | 1.716 | 7.638 | 21.227 | 0 | 0.199 (0.081) | 0.337 (0.337) | 0.000 | - | 224: 21.2, 1256: 18.9, 952: 14.4, 624: 14.1, 256: 11.7 |
| 6 | vanilla | yes | 1.745 | 7.699 | 15.366 | 0 | 0.195 (0.082) | 0.357 (0.357) | 0.000 | - | 200: 15.4, 1256: 13.8, 1027: 10.6, 112: 9.2, 224: 9.2 |
| 6 | quicksilver | yes | 1.673 | 7.880 | 15.369 | 0 | 0.197 (0.095) | 0.331 (0.331) | 0.000 | - | 344: 15.4, 968: 15.0, 768: 14.2, 123: 14.1, 696: 13.0 |
| 7 | vanilla | yes | 1.777 | 9.099 | 23.941 | 0 | 0.201 (0.097) | 0.354 (0.354) | 0.000 | - | 616: 23.9, 1120: 23.8, 952: 22.2, 896: 16.9, 228: 16.7 |
| 7 | quicksilver | yes | 1.667 | 7.866 | 19.446 | 0 | 0.203 (0.086) | 0.308 (0.308) | 0.000 | - | 880: 19.4, 322: 16.7, 144: 15.4, 328: 13.9, 120: 10.2 |
| 8 | vanilla | yes | 1.658 | 8.188 | 24.045 | 0 | 0.209 (0.102) | 0.346 (0.346) | 0.000 | - | 96: 24.0, 864: 16.6, 704: 16.2, 509: 15.1, 512: 10.3 |
| 8 | quicksilver | yes | 1.639 | 8.509 | 19.765 | 0 | 0.180 (0.085) | 0.320 (0.320) | 0.000 | - | 1120: 19.8, 144: 14.4, 512: 14.2, 1249: 14.0, 328: 12.3 |
| 9 | vanilla | yes | 1.608 | 7.859 | 24.293 | 0 | 0.192 (0.101) | 0.352 (0.352) | 0.000 | - | 384: 24.3, 128: 10.8, 1144: 10.4, 256: 10.0, 120: 9.9 |
| 9 | quicksilver | yes | 1.639 | 7.931 | 12.082 | 0 | 0.183 (0.078) | 0.305 (0.305) | 0.000 | - | 120: 12.1, 721: 10.4, 1024: 9.8, 1152: 9.2, 96: 8.9 |
| 10 | vanilla | yes | 1.734 | 8.354 | 21.754 | 0 | 0.203 (0.088) | 0.369 (0.369) | 0.000 | - | 1016: 21.8, 320: 18.9, 512: 18.3, 72: 15.6, 328: 10.4 |
| 10 | quicksilver | yes | 1.666 | 8.551 | 21.681 | 0 | 0.199 (0.095) | 0.325 (0.325) | 0.000 | - | 96: 21.7, 368: 17.8, 1131: 14.8, 1125: 12.2, 232: 10.6 |
| 11 | vanilla | yes | 1.807 | 9.022 | 18.253 | 0 | 0.193 (0.095) | 0.376 (0.376) | 0.000 | - | 323: 18.3, 570: 16.3, 420: 15.2, 363: 15.1, 146: 14.5 |
| 11 | quicksilver | yes | 1.853 | 8.561 | 24.366 | 0 | 0.207 (0.095) | 0.376 (0.376) | 0.000 | - | 608: 24.4, 1008: 20.2, 640: 12.1, 368: 10.6, 248: 9.7 |
| 12 | vanilla | yes | 1.824 | 8.168 | 33.672 | 0 | 0.190 (0.093) | 0.385 (0.385) | 0.000 | - | 224: 33.7, 440: 20.8, 378: 19.5, 672: 15.2, 120: 11.3 |
| 12 | quicksilver | yes | 1.858 | 8.655 | 22.382 | 0 | 0.203 (0.098) | 0.354 (0.354) | 0.000 | - | 624: 22.4, 440: 15.3, 273: 11.9, 240: 10.7, 992: 10.7 |
| 13 | vanilla | yes | 1.807 | 8.895 | 16.526 | 0 | 0.222 (0.111) | 0.354 (0.354) | 0.000 | - | 120: 16.5, 579: 13.8, 872: 13.0, 369: 11.8, 96: 11.1 |
| 13 | quicksilver | yes | 1.859 | 8.876 | 15.831 | 0 | 0.212 (0.101) | 0.331 (0.331) | 0.000 | - | 120: 15.8, 128: 13.8, 64: 11.7, 80: 11.3, 968: 10.4 |
| 14 | vanilla | yes | 1.971 | 9.143 | 17.907 | 0 | 0.240 (0.116) | 0.368 (0.368) | 0.000 | - | 848: 17.9, 108: 17.8, 553: 17.1, 230: 16.7, 616: 11.9 |
| 14 | quicksilver | yes | 1.962 | 9.440 | 23.444 | 0 | 0.222 (0.098) | 0.380 (0.380) | 0.000 | - | 1048: 23.4, 992: 18.6, 101: 17.9, 829: 12.3, 640: 11.7 |
| 15 | vanilla | yes | 2.014 | 9.670 | 17.482 | 0 | 0.234 (0.106) | 0.388 (0.388) | 0.000 | - | 1160: 17.5, 96: 15.6, 600: 15.3, 1112: 14.4, 608: 12.8 |
| 15 | quicksilver | yes | 2.021 | 10.295 | 23.104 | 0 | 0.230 (0.098) | 0.349 (0.349) | 0.000 | - | 752: 23.1, 568: 21.7, 1016: 19.6, 488: 18.8, 1144: 18.5 |
| 16 | vanilla | yes | 1.977 | 10.385 | 24.456 | 0 | 0.204 (0.092) | 0.383 (0.383) | 0.000 | - | 760: 24.5, 640: 19.0, 896: 17.3, 154: 16.9, 1232: 16.1 |
| 16 | quicksilver | yes | 1.973 | 9.176 | 30.579 | 0 | 0.237 (0.116) | 0.377 (0.377) | 0.000 | - | 120: 30.6, 808: 20.8, 744: 19.3, 368: 15.7, 952: 11.1 |
| 17 | vanilla | yes | 2.055 | 10.411 | 22.775 | 0 | 0.221 (0.103) | 0.367 (0.367) | 0.000 | - | 624: 22.8, 728: 18.0, 128: 15.0, 209: 15.0, 451: 14.5 |
| 17 | quicksilver | yes | 1.921 | 9.016 | 12.307 | 0 | 0.240 (0.112) | 0.356 (0.356) | 0.000 | - | 248: 12.3, 728: 12.0, 184: 11.5, 552: 11.3, 120: 11.2 |
| 18 | vanilla | yes | 1.979 | 9.634 | 22.813 | 0 | 0.225 (0.099) | 0.390 (0.390) | 0.000 | - | 1256: 22.8, 1116: 19.2, 299: 17.2, 352: 16.0, 411: 12.9 |
| 18 | quicksilver | yes | 2.010 | 9.372 | 24.674 | 0 | 0.254 (0.121) | 0.372 (0.372) | 0.000 | - | 144: 24.7, 811: 18.7, 364: 16.1, 248: 13.7, 304: 12.0 |
| 19 | vanilla | yes | 1.275 | 6.581 | 15.127 | 0 | 0.153 (0.062) | 0.310 (0.310) | 0.000 | - | 1152: 15.1, 1080: 12.2, 832: 11.7, 986: 10.5, 672: 9.7 |
| 19 | quicksilver | yes | 1.516 | 6.621 | 15.400 | 0 | 0.165 (0.070) | 0.312 (0.312) | 0.000 | - | 114: 15.4, 568: 15.2, 1152: 11.9, 504: 11.8, 424: 10.6 |
| 20 | vanilla | yes | 1.019 | 5.867 | 12.918 | 0 | 0.143 (0.063) | 0.229 (0.229) | 0.000 | - | 128: 12.9, 387: 10.4, 224: 7.9, 520: 7.0, 896: 7.0 |
| 20 | quicksilver | yes | 1.000 | 5.392 | 18.857 | 0 | 0.138 (0.069) | 0.206 (0.206) | 0.000 | - | 410: 18.9, 92: 10.8, 696: 7.7, 209: 7.1, 360: 6.7 |
| 21 | vanilla | yes | 1.258 | 5.976 | 13.946 | 0 | 0.143 (0.076) | 0.294 (0.294) | 0.000 | - | 1024: 13.9, 611: 12.9, 232: 12.8, 640: 8.9, 256: 7.3 |
| 21 | quicksilver | yes | 1.192 | 6.654 | 26.070 | 0 | 0.131 (0.057) | 0.271 (0.271) | 0.000 | - | 688: 26.1, 632: 21.2, 872: 12.4, 1155: 12.1, 419: 11.3 |
| 22 | vanilla | yes | 0.966 | 5.793 | 13.573 | 0 | 0.131 (0.061) | 0.192 (0.192) | 0.000 | - | 888: 13.6, 227: 13.1, 504: 12.8, 72: 11.5, 864: 10.5 |
| 22 | quicksilver | yes | 1.198 | 5.998 | 15.152 | 0 | 0.161 (0.068) | 0.252 (0.252) | 0.000 | - | 120: 15.2, 97: 12.1, 508: 10.1, 210: 9.6, 608: 8.2 |
| 23 | vanilla | yes | 1.596 | 6.459 | 18.942 | 0 | 0.147 (0.070) | 0.357 (0.357) | 0.000 | - | 1080: 18.9, 952: 14.2, 1224: 13.9, 1136: 12.8, 154: 10.8 |
| 23 | quicksilver | yes | 0.985 | 5.278 | 19.445 | 0 | 0.146 (0.067) | 0.220 (0.220) | 0.000 | - | 220: 19.4, 250: 14.8, 120: 9.9, 824: 9.6, 1016: 9.5 |
| 24 | vanilla | yes | 1.115 | 6.296 | 20.740 | 0 | 0.150 (0.067) | 0.245 (0.245) | 0.000 | - | 720: 20.7, 266: 11.9, 1068: 11.5, 507: 10.9, 376: 10.8 |
| 24 | quicksilver | yes | 1.256 | 6.160 | 15.506 | 0 | 0.135 (0.064) | 0.294 (0.294) | 0.000 | - | 872: 15.5, 544: 14.1, 96: 13.4, 760: 12.4, 484: 9.4 |

Tick numbers (MSPT, p99, slowest, over 50 ms) leave out the first 64 ticks (warm-up); JFR ms per tick is the whole run.

| measure | vanilla median | Quicksilver median | Quicksilver / vanilla, median of rounds (range) | gated: trimmed geometric mean of rounds |
|---|---|---|---|---|
| MSPT average | 1.740 | 1.670 | 0.997 (0.62 to 1.24) | 1.000 |
| MSPT p99 | 8.098 | 7.905 | 1.002 (0.82 to 1.13) | 0.984 |
| slowest tick (ms) | 18.080 | 19.366 | 1.036 (0.50 to 1.87) | 1.013 |
| ticks over 50 ms | 0.000 | 0.000 | - (- to -) | - |
| chunk load, ms per tick (server thread) | 0.194 | 0.199 | 1.004 (0.86 to 1.24) | 1.008 |
|   of it in the tick | 0.091 | 0.085 | 0.985 (0.75 to 1.26) | 0.988 |
| chunk save, ms per tick (server thread) | 0.357 | 0.328 | 0.927 (0.62 to 1.31) | 0.938 |
|   of it in the tick | 0.357 | 0.328 | 0.927 (0.62 to 1.31) | 0.938 |
| autosave, ms per tick | 0.000 | 0.000 | - (- to -) | - |
| save-all tick (ms, mean of the script's) | - | - | - (- to -) | - |
| save-all flush tick (ms) | - | - | - (- to -) | - |
| autosave tick (ms, the game's own) | - | - | - (- to -) | - |

<details><summary>vanilla round 1: server thread by phase (samples, about 1 ms each; window 62995 ms, 19905 samples outside, 0 untimed)</summary>

| phase | in tick (Java / native) | between ticks (Java / native) | ms per tick, all | allocated MB |
|---|---|---|---|---|
| autosave | 0 / 0 | 0 / 0 | 0.000 | 0.0 |
| chunk save | 421 / 0 | 0 / 0 | 0.333 | 423.6 |
| entity save | 20 / 1 | 0 / 0 | 0.017 | 6.3 |
| POI save | 11 / 0 | 0 / 0 | 0.009 | 0.5 |
| chunk load | 0 / 0 | 64 / 1 | 0.051 | 76.3 |
| chunk to full (promote) | 96 / 0 | 56 / 0 | 0.120 | 26.7 |
| entity load | 18 / 0 | 5 / 0 | 0.018 | 1.9 |
| POI load | 0 / 0 | 0 / 0 | 0.000 | 0.0 |
| chunk unload | 14 / 0 | 0 / 0 | 0.011 | 7.6 |
| light | 0 / 0 | 0 / 0 | 0.000 | 1.2 |
| chunk system (tickets, holders, tasks) | 428 / 2 | 210 / 0 | 0.506 | 222.1 |
| tick, other | 641 / 0 | 0 / 0 | 0.507 | 2.0 |
| idle or other | 0 / 0 | 89 / 3 | 0.073 | 0.0 |

Top chunk methods (inclusive): MinecraftServer.runServer 1346, MinecraftServer.lambda$spin$0 1345, Thread.run 1343, MinecraftServer.tickServer 1011, MinecraftServer.processPacketsAndTick 1011, DedicatedServer.tickServer 1011, ServerLevel.tick 1004, MinecraftServer.tickChildren 1004, ServerChunkCache.tick 951, ChunkMap.tick 458, ChunkMap.processUnloads 435, ServerChunkCache.runDistanceManagerUpdates 412, DistanceManager.runAllUpdates 410, ChunkMap.saveChunksEagerly 407, MinecraftServer.pollTaskInternal 336, MinecraftServer.pollTask 336, ServerChunkCache.pollTask 335, MinecraftServer.waitUntilNextTick 335, ServerChunkCache$MainThreadExecutor.pollTask 335, BlockableEventLoop.pollTask 330, BlockableEventLoop.doRunTask 325, ServerChunkCache$MainThreadExecutor.doRunTask 324, BlockableEventLoop.managedBlock 314, CompletableFuture$Completion.run 285, CompletableFuture$UniApply.tryFire 257, ChunkMap.saveChunkIfNeeded 247, DynamicGraphMinFixedPoint.runUpdates 246, LoadingChunkTracker.runDistanceUpdates 244, ChunkMap.save 213, SerializableChunkData.copyOf 208, ChunkTracker.checkNeighborsAfterUpdate 200, DynamicGraphMinFixedPoint.checkNeighbor 196, ChunkMap.lambda$prepareTickingChunk$1 179, ChunkMap.lambda$prepareTickingChunk$2 178, ChunkResult$Success.map 178, LevelChunk.postProcessGeneration 155, DynamicGraphMinFixedPoint.checkEdge 152, ChunkHolder.updateFutures 138, GenerationChunkHolder.getChunkIfPresentUnchecked 132, Long2ObjectLinkedOpenHashMap.get 128, GenerationChunkHolder.getLatestChunk 124, LoadingChunkTracker.getLevel 118, ChunkTracker.getComputedLevel 102, Block.updateFromNeighbourShapes 87, Level.getBlockState 75, PalettedContainer.get 74, ChunkMap.getUpdatingChunkIfPresent 72, ChunkMap$DistanceManager.getChunk 72, LevelChunk.getBlockState 66, LevelChunkSection.getBlockState 66, ChunkMap.lambda$scheduleChunkLoad$3 65, SerializableChunkData.read 65, ServerChunkCache.tickChunks 63, ChunkMap.getChunkRangeFuture 58, Encoder.encodeStart 54, LevelChunkSection.<init> 52, LongOpenHashSet.contains 51, LevelChunk.getBlockEntityNbtForSaving 51, ChunkMap$DistanceManager.isChunkToRemove 50, BlockEntity.saveWithFullMetadata 50

Top chunk methods (self): Long2ObjectLinkedOpenHashMap.get 128, GenerationChunkHolder.getChunkIfPresentUnchecked 121, PalettedContainer.get 69, LongOpenHashSet.contains 51, Long2ObjectOpenHashMap.get 40, PalettedContainer$Data.copy 40, ChunkMap.saveChunksEagerly 31, DynamicGraphMinFixedPoint.checkEdge 28, Long2ByteOpenHashMap.get 25, Long2LongOpenHashMap.getOrDefault 22, ChunkMap.onLevelChange 20, ServerChunkCache.getChunk 18, CompletableFuture.postComplete 17, AbstractConsecutiveExecutor.schedule 12, VarHandleReferences$Array.getVolatile 11, LongLinkedOpenHashSet$SetIterator.nextLong 11, LongLinkedOpenHashSet.add 11, ChunkTracker.getComputedLevel 10, Vec3i.equals 10, ConcurrentLinkedQueue.offer 8, ReferenceOpenHashSet.add 8, DirectMethodHandle.allocateInstance 8, Long2ObjectOpenHashMap.getOrDefault 7, SavedTick.unpack 7, Long2ObjectFunctions$SynchronizedFunction.get 7, StateHolder.getNullableValue 7, PriorityQueue.siftUpUsingComparator 7, GenerationChunkHolder.updateHighestAllowedStatus 7, SerializableChunkData.copyOf 7, Long2ByteOpenHashMap.put 7

Threads (all samples in the window): Netty Epoll IO  52577, IO-Worker 7018, Worker-Main 4043, Server thread 2080, JFR Periodic Tasks 11

</details>

<details><summary>quicksilver round 1: server thread by phase (samples, about 1 ms each; window 63031 ms, 20024 samples outside, 0 untimed)</summary>

| phase | in tick (Java / native) | between ticks (Java / native) | ms per tick, all | allocated MB |
|---|---|---|---|---|
| autosave | 0 / 0 | 0 / 0 | 0.000 | 0.0 |
| chunk save | 391 / 0 | 0 / 0 | 0.309 | 233.8 |
| entity save | 25 / 0 | 0 / 0 | 0.020 | 6.3 |
| POI save | 11 / 0 | 0 / 0 | 0.009 | 1.3 |
| chunk load | 0 / 0 | 74 / 3 | 0.061 | 65.5 |
| chunk to full (promote) | 100 / 0 | 64 / 0 | 0.130 | 53.1 |
| entity load | 13 / 0 | 2 / 0 | 0.012 | 1.5 |
| POI load | 0 / 0 | 0 / 0 | 0.000 | 0.0 |
| chunk unload | 18 / 0 | 0 / 0 | 0.014 | 8.7 |
| light | 0 / 0 | 5 / 0 | 0.004 | 0.0 |
| chunk system (tickets, holders, tasks) | 449 / 0 | 217 / 0 | 0.527 | 248.0 |
| tick, other | 672 / 1 | 0 / 0 | 0.532 | 7.0 |
| idle or other | 0 / 0 | 106 / 3 | 0.086 | 0.0 |

Top chunk methods (inclusive): MinecraftServer.lambda$spin$0 1371, MinecraftServer.runServer 1371, Thread.run 1367, MinecraftServer.processPacketsAndTick 1007, MinecraftServer.tickServer 1007, DedicatedServer.tickServer 1007, MinecraftServer.tickChildren 996, ServerLevel.tick 996, ServerChunkCache.tick 946, ChunkMap.tick 438, ServerChunkCache.runDistanceManagerUpdates 417, DistanceManager.runAllUpdates 416, ChunkMap.processUnloads 409, ChunkMap.saveChunksEagerly 369, ServerChunkCache$MainThreadExecutor.pollTask 365, MinecraftServer.pollTask 364, MinecraftServer.waitUntilNextTick 364, MinecraftServer.pollTaskInternal 364, ServerChunkCache.pollTask 364, BlockableEventLoop.pollTask 351, BlockableEventLoop.managedBlock 348, BlockableEventLoop.doRunTask 341, ServerChunkCache$MainThreadExecutor.doRunTask 341, CompletableFuture$Completion.run 297, CompletableFuture$UniApply.tryFire 261, DynamicGraphMinFixedPoint.runUpdates 241, LoadingChunkTracker.runDistanceUpdates 239, ChunkMap.saveChunkIfNeeded 212, ChunkTracker.checkNeighborsAfterUpdate 206, DynamicGraphMinFixedPoint.checkNeighbor 203, ChunkMap.save 201, SerializableChunkData.copyOf 198, ChunkResult$Success.map 172, ChunkMap.lambda$prepareTickingChunk$1 171, ChunkMap.lambda$prepareTickingChunk$2 169, DynamicGraphMinFixedPoint.checkEdge 161, GenerationChunkHolder.getChunkIfPresentUnchecked 152, ChunkHolder.updateFutures 150, LevelChunk.postProcessGeneration 150, Long2ObjectLinkedOpenHashMap.get 147, GenerationChunkHolder.getLatestChunk 138, LoadingChunkTracker.getLevel 118, ChunkTracker.getComputedLevel 107, Block.updateFromNeighbourShapes 88, ServerChunkCache.tickChunks 84, ChunkMap.getUpdatingChunkIfPresent 83, ChunkMap.getChunkRangeFuture 81, ChunkMap$DistanceManager.getChunk 81, SerializableChunkData.read 75, ChunkMap.lambda$scheduleChunkLoad$3 75, PalettedContainer.get 71, NaturalSpawner.createState 64, Level.getBlockState 63, GenerationChunkHolder.scheduleChunkGenerationTask 62, CompletableFuture$AsyncSupply.run 61, ChunkMap.acquireGeneration 60, ChunkGenerationTask.create 60, StaticCache2D.create 60, ChunkGenerationTask.lambda$create$0 60, ChunkMap.scheduleGenerationTask 60

Top chunk methods (self): Long2ObjectLinkedOpenHashMap.get 147, GenerationChunkHolder.getChunkIfPresentUnchecked 138, PalettedContainer.get 69, LongOpenHashSet.contains 37, Long2ObjectOpenHashMap.get 31, DynamicGraphMinFixedPoint.checkEdge 27, Long2ByteOpenHashMap.get 24, PalettedContainer.create$quicksilver_$md$7977dd$0 22, ChunkMap.saveChunksEagerly 19, ChunkHolder.updateFutures 18, LevelChunkSection.<init> 17, DistanceManager.runAllUpdates 17, ServerChunkCache.getChunk 16, ObjectOpenCustomHashSet.add 16, Long2LongOpenHashMap.getOrDefault 15, NaturalSpawner.createState 14, VarHandleReferences$Array.getVolatile 14, ConcurrentLinkedQueue.offer 12, Long2ByteOpenHashMap.find 12, CompletableFuture.postComplete 11, Long2ObjectFunctions$SynchronizedFunction.get 11, DynamicGraphMinFixedPoint.checkNeighbor 10, AbstractConsecutiveExecutor.schedule 10, Comparator.lambda$comparingLong$6043328a$1 10, ChunkTracker.getComputedLevel 10, GenerationChunkHolder.increaseGenerationRefCount 9, LockSupport.unpark 8, HashMap.getNode 8, ReferenceOpenHashSet.add 8, PriorityQueue.siftUpUsingComparator 8

Threads (all samples in the window): Netty Epoll IO  52501, IO-Worker 7126, Worker-Main 4117, Server thread 2154, JFR Periodic Tasks 6

</details>

<details><summary>vanilla, all rounds: inside loads and saves (samples under each method, its callees)</summary>

- **DistanceManager.runAllUpdates** 10198: LoadingChunkTracker.runDistanceUpdates 6390, ChunkHolder.updateFutures 3292, GenerationChunkHolder.updateHighestAllowedStatus 203, ReferenceOpenHashSet$SetIterator.next 40, ReferenceOpenHashSet.clear 23, DistanceManager$FixedPlayerDistanceChunkTracker.runAllUpdates 20, DistanceManager$PlayerTicketTracker.runAllUpdates 15, SimulationChunkTracker.runAllUpdates 10, ReferenceOpenHashSet.iterator 3<br>two down: LoadingChunkTracker.runDistanceUpdates > DynamicGraphMinFixedPoint.runUpdates 6389, ChunkHolder.updateFutures > ChunkMap.prepareAccessibleChunk 912, ChunkHolder.updateFutures > ChunkMap.onLevelChange 639, ChunkHolder.updateFutures > ChunkMap.prepareEntityTickingChunk 620, ChunkHolder.updateFutures > ChunkHolder.demoteFullChunk 474, ChunkHolder.updateFutures > ChunkMap.prepareTickingChunk 443, GenerationChunkHolder.updateHighestAllowedStatus > GenerationChunkHolder.failAndClearPendingFuturesBetween 132, ChunkHolder.updateFutures > ChunkHolder.scheduleFullChunkPromotion 60, ChunkHolder.updateFutures > CompletableFuture.complete 25, ReferenceOpenHashSet.clear > Arrays.fill 22, ChunkHolder.updateFutures > GenerationChunkHolder.getChunkIfPresentUnchecked 19, DistanceManager$FixedPlayerDistanceChunkTracker.runAllUpdates > DynamicGraphMinFixedPoint.runUpdates 15
- **ChunkMap.processUnloads** 10029: ChunkMap.saveChunksEagerly 9239, CompletableFuture$Completion.run 615, ChunkMap.scheduleUnload 51, LongOpenHashSet.iterator 18, Long2ObjectLinkedOpenHashMap.remove 16, ConcurrentLinkedQueue.size 14, Long2ObjectLinkedOpenHashMap.put 11, ConcurrentLinkedQueue.poll 9, LongOpenHashSet$SetIterator.remove 7, MinecraftServer.haveTime 4, LongOpenHashSet$SetIterator.nextLong 3, Long2ObjectLinkedOpenHashMap.get 3<br>two down: ChunkMap.saveChunksEagerly > ChunkMap.saveChunkIfNeeded 6591, ChunkMap.saveChunksEagerly > GenerationChunkHolder.getLatestChunk 1651, CompletableFuture$Completion.run > CompletableFuture$UniRun.tryFire 615, ChunkMap.saveChunksEagerly > Long2ObjectLinkedOpenHashMap.get 308, ChunkMap.saveChunksEagerly > LongLinkedOpenHashSet$SetIterator.nextLong 143, ChunkMap.scheduleUnload > CompletableFuture.thenRunAsync 27, ChunkMap.saveChunksEagerly > Util.getMillis 18, Long2ObjectLinkedOpenHashMap.remove > Long2ObjectLinkedOpenHashMap.removeEntry 16, ChunkMap.saveChunksEagerly > LongLinkedOpenHashSet$SetIterator.remove 14, ChunkMap.scheduleUnload > DirectMethodHandle.allocateInstance 11, LongOpenHashSet.iterator > LongOpenHashSet$SetIterator.<init> 11, ChunkMap.saveChunksEagerly > MinecraftServer.haveTime 8
- **ChunkMap.saveChunksEagerly** 9239: ChunkMap.saveChunkIfNeeded 6591, GenerationChunkHolder.getLatestChunk 1651, Long2ObjectLinkedOpenHashMap.get 308, LongLinkedOpenHashSet$SetIterator.nextLong 143, Util.getMillis 18, LongLinkedOpenHashSet$SetIterator.remove 14, MinecraftServer.haveTime 8, LongLinkedOpenHashSet.iterator 6<br>two down: ChunkMap.saveChunkIfNeeded > ChunkMap.save 5275, GenerationChunkHolder.getLatestChunk > GenerationChunkHolder.getChunkIfPresentUnchecked 1568, ChunkMap.saveChunkIfNeeded > Long2LongOpenHashMap.getOrDefault 962, ChunkMap.saveChunkIfNeeded > GenerationChunkHolder.getLatestChunk 259, Util.getMillis > Util.getNanos 18, MinecraftServer.haveTime > Util.getNanos 8, ChunkMap.saveChunkIfNeeded > Long2LongOpenHashMap.put 8, ChunkMap.saveChunkIfNeeded > ChunkPos.pack 6, LongLinkedOpenHashSet.iterator > LongLinkedOpenHashSet.iterator 6, ChunkMap.saveChunkIfNeeded > ChunkHolder.refreshAccessibility 4, LongLinkedOpenHashSet$SetIterator.remove > LongLinkedOpenHashSet$SetIterator.ensureIndexKnown 2
- **ChunkMap.save** 5721: SerializableChunkData.copyOf 5585, CompletableFuture.supplyAsync 49, SimpleRegionStorage.write 36, ChunkMap.markPosition 13, CompletableFuture.handle 10, DirectMethodHandle.allocateInstance 6, SectionStorage.flush 5, Profiler.get 2<br>two down: SerializableChunkData.copyOf > LevelChunkSection.copy 1441, SerializableChunkData.copyOf > LevelChunk.getBlockEntityNbtForSaving 1189, SerializableChunkData.copyOf > LightEngine.getDataLayerData 1126, SerializableChunkData.copyOf > SerializableChunkData.packStructureData 647, SerializableChunkData.copyOf > LevelChunk.getTicksForSerialization 222, SerializableChunkData.copyOf > ReferencePipeline.toArray 207, SerializableChunkData.copyOf > DataLayer.copy 141, SerializableChunkData.copyOf > ChunkAccess.getBlockEntitiesPos 127, CompletableFuture.supplyAsync > CompletableFuture.asyncSupplyStage 44, SimpleRegionStorage.write > IOWorker.store 35, SerializableChunkData.copyOf > LevelLightEngine.getMaxLightSection 26, SerializableChunkData.copyOf > Collections$UnmodifiableCollection$1.hasNext 26
- **SerializableChunkData.copyOf** 5585: LevelChunkSection.copy 1441, LevelChunk.getBlockEntityNbtForSaving 1189, LightEngine.getDataLayerData 1126, SerializableChunkData.packStructureData 647, LevelChunk.getTicksForSerialization 222, ReferencePipeline.toArray 207, DataLayer.copy 141, ChunkAccess.getBlockEntitiesPos 127, LevelLightEngine.getMaxLightSection 26, ChunkAccess.getHeightmaps 25, Collections$UnmodifiableCollection$1.hasNext 22, ArrayList.add 16<br>two down: LevelChunkSection.copy > LevelChunkSection.<init> 1412, LevelChunk.getBlockEntityNbtForSaving > BlockEntity.saveWithFullMetadata 1145, LightEngine.getDataLayerData > LayerLightSectionStorage.getDataLayerData 1112, SerializableChunkData.packStructureData > StructureStart.createTag 435, LevelChunk.getTicksForSerialization > LevelChunkTicks.pack 209, ReferencePipeline.toArray > AbstractPipeline.evaluateToArrayNode 201, DataLayer.copy > DataLayer.<init> 111, ChunkAccess.getBlockEntitiesPos > AbstractCollection.addAll 74, ChunkAccess.getBlockEntitiesPos > Sets.newHashSet 42, SerializableChunkData.packStructureData > AbstractLongCollection.toLongArray 32, LevelChunk.getBlockEntityNbtForSaving > LevelChunk.getBlockEntity 29, SerializableChunkData.packStructureData > CompoundTag.put 27
- **LevelChunk.postProcessGeneration** 4312: Block.updateFromNeighbourShapes 2539, FluidState.tick 733, BlockBehaviour$BlockStateBase.tick 504, LevelChunk.getBlockState 225, FluidState.isEmpty 95, LevelWriter.setBlock 40, UpgradeData.upgrade 27, ImmutableList.copyOf 20, LevelHeightAccessor.getSectionYFromSectionIndex 20, ShortListIterator.next 10, ProtoChunk.unpackOffsetCoordinates 6, ShortArrayList$1.hasNext 5<br>two down: Block.updateFromNeighbourShapes > Level.getBlockState 1389, Block.updateFromNeighbourShapes > BlockBehaviour$BlockStateBase.updateShape 1016, FluidState.tick > FlowingFluid.tick 729, BlockBehaviour$BlockStateBase.tick > LiquidBlock.tick 504, LevelChunk.getBlockState > LevelChunkSection.getBlockState 222, LevelWriter.setBlock > Level.setBlock 39, LevelHeightAccessor.getSectionYFromSectionIndex > LevelHeightAccessor.getMinSectionY 20, ShortListIterator.next > ShortListIterator.next 10, UpgradeData.upgrade > Iterable.forEach 7, UpgradeData.upgrade > UpgradeData.upgradeSides 6, UpgradeData.upgrade > ArrayList.forEach 4, ImmutableList.copyOf > HashMap$KeySet.toArray 4
- **SerializableChunkData.read** 1504: SerializableChunkData.unpackStructureStart 795, LevelChunkTicks.<init> 186, PoiManager.checkConsistencyWithBlocks 182, SerializableChunkData.unpackStructureReferences 114, ImposterProtoChunk.<init> 96, LevelChunk.<init> 18, ChunkAccess.setAllReferences 15, ChunkAccess.addPackedPostProcess 14, ChunkAccess.setHeightmap 9, ThreadedLevelLightEngine.queueSectionData 9, ThreadedLevelLightEngine.retainData 7, ChunkAccess.setLightCorrect 4<br>two down: SerializableChunkData.unpackStructureStart > StructureStart.loadStaticStart 776, LevelChunkTicks.<init> > ObjectOpenCustomHashSet.add 181, SerializableChunkData.unpackStructureReferences > CompoundTag.forEach 102, PoiManager.checkConsistencyWithBlocks > Util.ifElse 98, ImposterProtoChunk.<init> > ProtoChunk.<init> 94, PoiManager.checkConsistencyWithBlocks > SectionStorage.getOrLoad 84, ChunkAccess.setAllReferences > HashMap.putAll 14, ChunkAccess.addPackedPostProcess > ShortList.addAll 14, LevelChunk.<init> > ChunkAccess.<init> 11, SerializableChunkData.unpackStructureStart > RegistryAccess.lookupOrThrow 9, ChunkAccess.setHeightmap > ChunkAccess.getOrCreateHeightmapUnprimed 8, ThreadedLevelLightEngine.queueSectionData > ThreadedLevelLightEngine.addTask 7
- **LevelChunk.runPostLoad** 891: SerializableChunkData.lambda$postLoadChunk$0 886<br>two down: SerializableChunkData.lambda$postLoadChunk$0 > BlockEntity.loadStatic 763, SerializableChunkData.lambda$postLoadChunk$0 > BlockEntity.getPosFromTag 38, SerializableChunkData.lambda$postLoadChunk$0 > LevelChunk.setBlockEntity 34, SerializableChunkData.lambda$postLoadChunk$0 > LevelChunk.getBlockState 26, SerializableChunkData.lambda$postLoadChunk$0 > CompoundTag.getBooleanOr 16, SerializableChunkData.lambda$postLoadChunk$0 > ImmutableCollections$ListItr.next 2
- **LevelChunk.<init>** 18: ChunkAccess.<init> 11, Heightmap.<init> 4, Heightmap$Types.values 1<br>two down: ChunkAccess.<init> > ChunkAccess.replaceMissingSections 4, ChunkAccess.<init> > ChunkSkyLightSources.<init> 3, Heightmap.<init> > ChunkAccess.getHeight 2, Heightmap.<init> > Mth.ceillog2 2, ChunkAccess.<init> > Maps.newEnumMap 2, ChunkAccess.<init> > Object2ObjectOpenHashMap.<init> 1
- **SectionStorage.flush** 5: LongLinkedOpenHashSet.remove 5<br>two down: 

</details>

<details><summary>quicksilver, all rounds: inside loads and saves (samples under each method, its callees)</summary>

- **DistanceManager.runAllUpdates** 10220: LoadingChunkTracker.runDistanceUpdates 6382, ChunkHolder.updateFutures 3302, GenerationChunkHolder.updateHighestAllowedStatus 173, ReferenceOpenHashSet$SetIterator.next 39, DistanceManager$FixedPlayerDistanceChunkTracker.runAllUpdates 26, ReferenceOpenHashSet.clear 25, DistanceManager$PlayerTicketTracker.runAllUpdates 18, SimulationChunkTracker.runAllUpdates 16, ReferenceOpenHashSet.iterator 5<br>two down: LoadingChunkTracker.runDistanceUpdates > DynamicGraphMinFixedPoint.runUpdates 6381, ChunkHolder.updateFutures > ChunkMap.prepareAccessibleChunk 931, ChunkHolder.updateFutures > ChunkMap.onLevelChange 615, ChunkHolder.updateFutures > ChunkMap.prepareEntityTickingChunk 613, ChunkHolder.updateFutures > ChunkHolder.demoteFullChunk 502, ChunkHolder.updateFutures > ChunkMap.prepareTickingChunk 409, GenerationChunkHolder.updateHighestAllowedStatus > GenerationChunkHolder.failAndClearPendingFuturesBetween 123, ChunkHolder.updateFutures > ChunkHolder.scheduleFullChunkPromotion 56, ReferenceOpenHashSet.clear > Arrays.fill 24, ChunkHolder.updateFutures > GenerationChunkHolder.getChunkIfPresentUnchecked 21, ChunkHolder.updateFutures > CompletableFuture.complete 20, ChunkHolder.updateFutures > ChunkHolder.addSaveDependency 18
- **ChunkMap.processUnloads** 9267: ChunkMap.saveChunksEagerly 8526, CompletableFuture$Completion.run 553, ChunkMap.scheduleUnload 58, ConcurrentLinkedQueue.size 22, Long2ObjectLinkedOpenHashMap.put 13, ConcurrentLinkedQueue.poll 11, LongOpenHashSet.iterator 9, Long2ObjectLinkedOpenHashMap.remove 7, LongOpenHashSet$SetIterator.remove 7, MinecraftServer.haveTime 5, LongOpenHashSet$SetIterator.nextLong 2, Long2ObjectLinkedOpenHashMap.get 2<br>two down: ChunkMap.saveChunksEagerly > ChunkMap.saveChunkIfNeeded 6088, ChunkMap.saveChunksEagerly > GenerationChunkHolder.getLatestChunk 1519, CompletableFuture$Completion.run > CompletableFuture$UniRun.tryFire 553, ChunkMap.saveChunksEagerly > Long2ObjectLinkedOpenHashMap.get 339, ChunkMap.saveChunksEagerly > LongLinkedOpenHashSet$SetIterator.nextLong 148, ChunkMap.scheduleUnload > CompletableFuture.thenRunAsync 30, ChunkMap.saveChunksEagerly > LongLinkedOpenHashSet$SetIterator.remove 16, ChunkMap.saveChunksEagerly > Util.getMillis 10, ChunkMap.scheduleUnload > CompletableFuture.whenComplete 9, ConcurrentLinkedQueue.size > ConcurrentLinkedQueue.first 9, Long2ObjectLinkedOpenHashMap.remove > Long2ObjectLinkedOpenHashMap.removeEntry 7, Long2ObjectLinkedOpenHashMap.put > Long2ObjectLinkedOpenHashMap.insert 7
- **ChunkMap.saveChunksEagerly** 8526: ChunkMap.saveChunkIfNeeded 6088, GenerationChunkHolder.getLatestChunk 1519, Long2ObjectLinkedOpenHashMap.get 339, LongLinkedOpenHashSet$SetIterator.nextLong 148, LongLinkedOpenHashSet$SetIterator.remove 16, Util.getMillis 10, MinecraftServer.haveTime 6, LongLinkedOpenHashSet.iterator 4<br>two down: ChunkMap.saveChunkIfNeeded > ChunkMap.save 4753, GenerationChunkHolder.getLatestChunk > GenerationChunkHolder.getChunkIfPresentUnchecked 1378, ChunkMap.saveChunkIfNeeded > Long2LongOpenHashMap.getOrDefault 1023, ChunkMap.saveChunkIfNeeded > GenerationChunkHolder.getLatestChunk 205, ChunkMap.saveChunkIfNeeded > Long2LongOpenHashMap.put 9, Util.getMillis > Util.getNanos 9, MinecraftServer.haveTime > Util.getNanos 6, LongLinkedOpenHashSet.iterator > LongLinkedOpenHashSet.iterator 4, ChunkMap.saveChunkIfNeeded > ChunkPos.pack 3, LongLinkedOpenHashSet$SetIterator.remove > LongLinkedOpenHashSet.fixPointers 3, ChunkMap.saveChunkIfNeeded > ChunkHolder.isReadyForSaving 1, ChunkMap.saveChunkIfNeeded > ChunkHolder.refreshAccessibility 1
- **ChunkMap.save** 5125: SerializableChunkData.copyOf 5003, SimpleRegionStorage.write 34, CompletableFuture.supplyAsync 31, ChunkMap.markPosition 25, DirectMethodHandle.allocateInstance 7, SectionStorage.flush 6, CompletableFuture.handle 3, ImposterProtoChunk.getPos 2, ChunkAccess.tryMarkSaved 2, Profiler.get 1<br>two down: SerializableChunkData.copyOf > LevelChunk.getBlockEntityNbtForSaving 1204, SerializableChunkData.copyOf > LightEngine.getDataLayerData 1103, SerializableChunkData.copyOf > LevelChunkSection.copy 877, SerializableChunkData.copyOf > SerializableChunkData.packStructureData 611, SerializableChunkData.copyOf > LevelChunk.getTicksForSerialization 269, SerializableChunkData.copyOf > ReferencePipeline.toArray 162, SerializableChunkData.copyOf > DataLayer.copy 150, SerializableChunkData.copyOf > ChunkAccess.getBlockEntitiesPos 136, SerializableChunkData.copyOf > Collections$UnmodifiableCollection$1.hasNext 48, SimpleRegionStorage.write > IOWorker.store 34, SerializableChunkData.copyOf > ArrayList.add 30, CompletableFuture.supplyAsync > CompletableFuture.asyncSupplyStage 25
- **SerializableChunkData.copyOf** 5003: LevelChunk.getBlockEntityNbtForSaving 1204, LightEngine.getDataLayerData 1103, LevelChunkSection.copy 877, SerializableChunkData.packStructureData 611, LevelChunk.getTicksForSerialization 269, ReferencePipeline.toArray 162, DataLayer.copy 150, ChunkAccess.getBlockEntitiesPos 136, Collections$UnmodifiableCollection$1.hasNext 48, ArrayList.add 26, LevelLightEngine.getMaxLightSection 22, Heightmap.getRawData 18<br>two down: LevelChunk.getBlockEntityNbtForSaving > BlockEntity.saveWithFullMetadata 1166, LightEngine.getDataLayerData > LayerLightSectionStorage.getDataLayerData 1093, LevelChunkSection.copy > LevelChunkSection.<init> 853, SerializableChunkData.packStructureData > StructureStart.createTag 432, LevelChunk.getTicksForSerialization > LevelChunkTicks.pack 255, ReferencePipeline.toArray > AbstractPipeline.evaluateToArrayNode 156, DataLayer.copy > DataLayer.<init> 114, ChunkAccess.getBlockEntitiesPos > AbstractCollection.addAll 80, ChunkAccess.getBlockEntitiesPos > Sets.newHashSet 46, ArrayList.add > ArrayList.add 29, SerializableChunkData.packStructureData > CompoundTag.put 24, LevelChunk.getBlockEntityNbtForSaving > LevelChunk.getBlockEntity 22
- **LevelChunk.postProcessGeneration** 4463: Block.updateFromNeighbourShapes 2627, FluidState.tick 697, BlockBehaviour$BlockStateBase.tick 607, LevelChunk.getBlockState 227, FluidState.isEmpty 86, LevelWriter.setBlock 49, ImmutableList.copyOf 25, UpgradeData.upgrade 22, LevelHeightAccessor.getSectionYFromSectionIndex 17, ShortListIterator.next 8, ProtoChunk.unpackOffsetCoordinates 6, AbstractShortList.iterator 5<br>two down: Block.updateFromNeighbourShapes > Level.getBlockState 1430, Block.updateFromNeighbourShapes > BlockBehaviour$BlockStateBase.updateShape 1064, FluidState.tick > FlowingFluid.tick 693, BlockBehaviour$BlockStateBase.tick > LiquidBlock.tick 605, LevelChunk.getBlockState > LevelChunkSection.getBlockState 224, LevelWriter.setBlock > Level.setBlock 47, LevelHeightAccessor.getSectionYFromSectionIndex > LevelHeightAccessor.getMinSectionY 17, ShortListIterator.next > ShortListIterator.next 8, UpgradeData.upgrade > UpgradeData.upgradeInside 7, AbstractShortList.iterator > AbstractShortList.listIterator 5, UpgradeData.upgrade > Iterable.forEach 5, UpgradeData.upgrade > UpgradeData.upgradeSides 4
- **SerializableChunkData.read** 1533: SerializableChunkData.unpackStructureStart 799, LevelChunkTicks.<init> 203, PoiManager.checkConsistencyWithBlocks 174, SerializableChunkData.unpackStructureReferences 118, ImposterProtoChunk.<init> 98, ChunkAccess.addPackedPostProcess 19, LevelChunk.<init> 18, ChunkAccess.setAllReferences 11, ChunkAccess.setHeightmap 9, ThreadedLevelLightEngine.retainData 8, ChunkAccess.setLightCorrect 7, ChunkAccess.setAllStarts 5<br>two down: SerializableChunkData.unpackStructureStart > StructureStart.loadStaticStart 783, LevelChunkTicks.<init> > ObjectOpenCustomHashSet.add 197, SerializableChunkData.unpackStructureReferences > CompoundTag.forEach 112, PoiManager.checkConsistencyWithBlocks > Util.ifElse 104, ImposterProtoChunk.<init> > ProtoChunk.<init> 95, PoiManager.checkConsistencyWithBlocks > SectionStorage.getOrLoad 70, ChunkAccess.addPackedPostProcess > ShortList.addAll 15, LevelChunk.<init> > ChunkAccess.<init> 11, SerializableChunkData.unpackStructureStart > RegistryAccess.lookupOrThrow 9, ChunkAccess.setAllReferences > HashMap.putAll 9, ChunkAccess.setHeightmap > ChunkAccess.getOrCreateHeightmapUnprimed 7, Objects.equals > ChunkPos.equals 5
- **LevelChunk.runPostLoad** 948: SerializableChunkData.lambda$postLoadChunk$0 945<br>two down: SerializableChunkData.lambda$postLoadChunk$0 > BlockEntity.loadStatic 800, SerializableChunkData.lambda$postLoadChunk$0 > LevelChunk.setBlockEntity 51, SerializableChunkData.lambda$postLoadChunk$0 > BlockEntity.getPosFromTag 44, SerializableChunkData.lambda$postLoadChunk$0 > CompoundTag.getBooleanOr 21, SerializableChunkData.lambda$postLoadChunk$0 > LevelChunk.getBlockState 17, SerializableChunkData.lambda$postLoadChunk$0 > ImmutableCollections$ListItr.next 1, SerializableChunkData.lambda$postLoadChunk$0 > ImmutableCollections$ListN.isEmpty 1
- **LevelChunk.<init>** 18: ChunkAccess.<init> 11, Heightmap.<init> 4, Int2ObjectOpenHashMap.<init> 2, RegularEnumSet.contains 1<br>two down: Heightmap.<init> > Mth.ceillog2 3, Int2ObjectOpenHashMap.<init> > Int2ObjectOpenHashMap.<init> 2, ChunkAccess.<init> > ChunkSkyLightSources.<init> 2, ChunkAccess.<init> > ChunkAccess.replaceMissingSections 2, Heightmap.<init> > SimpleBitStorage.<init> 1
- **SectionStorage.flush** 6: ChunkPos.pack 4, LongLinkedOpenHashSet.remove 2<br>two down: 

</details>

Every save's content (each chunk tag serialised for saving, against the other vanilla rounds' saves of that chunk at the same game tick):

| round | side | chunks saved | saves | compared | at a tick vanilla's rounds differ | no vanilla save at that tick | chunks with a save none of vanilla's |
|---|---|---|---|---|---|---|---|
| 1 | vanilla | 1614 | 6378 | 3529 | 2752 | 97 | 65 (first [-1, -19]) |
| 1 | quicksilver | 1614 | 6378 | 3551 | 2761 | 66 | 42 (first [-17, -3]) |
| 2 | vanilla | 1614 | 6378 | 3559 | 2736 | 83 | 54 (first [-1, -18]) |
| 2 | quicksilver | 1614 | 6378 | 3547 | 2761 | 70 | 51 (first [-1, 10]) |
| 3 | vanilla | 1614 | 6378 | 3476 | 2776 | 126 | 54 (first [-1, -19]) |
| 3 | quicksilver | 1614 | 6378 | 3504 | 2815 | 59 | 27 (first [-1, -19]) |
| 4 | vanilla | 1614 | 6378 | 3505 | 2780 | 93 | 56 (first [-14, -16]) |
| 4 | quicksilver | 1614 | 6378 | 3587 | 2732 | 59 | 59 (first [-1, -19]) |
| 5 | vanilla | 1614 | 6378 | 3503 | 2796 | 79 | 39 (first [-15, 10]) |
| 5 | quicksilver | 1614 | 6378 | 3544 | 2772 | 62 | 49 (first [-10, -19]) |
| 6 | vanilla | 1614 | 6378 | 3545 | 2766 | 67 | 59 (first [-11, -16]) |
| 6 | quicksilver | 1614 | 6378 | 3569 | 2709 | 100 | 70 (first [-1, 17]) |
| 7 | vanilla | 1614 | 6378 | 3514 | 2732 | 132 | 72 (first [-10, -16]) |
| 7 | quicksilver | 1614 | 6378 | 3557 | 2710 | 111 | 71 (first [-10, -19]) |
| 8 | vanilla | 1614 | 6378 | 3523 | 2730 | 125 | 71 (first [-10, -18]) |
| 8 | quicksilver | 1614 | 6378 | 3543 | 2734 | 101 | 42 (first [-1, 10]) |
| 9 | vanilla | 1614 | 6379 | 3583 | 2687 | 109 | 75 (first [-1, 10]) |
| 9 | quicksilver | 1614 | 6379 | 3512 | 2792 | 75 | 38 (first [-1, 18]) |
| 10 | vanilla | 1614 | 6378 | 3497 | 2782 | 99 | 52 (first [-11, -16]) |
| 10 | quicksilver | 1614 | 6378 | 3528 | 2737 | 113 | 49 (first [-1, 17]) |
| 11 | vanilla | 1614 | 6378 | 3594 | 2686 | 98 | 71 (first [-1, 11]) |
| 11 | quicksilver | 1614 | 6378 | 3556 | 2720 | 102 | 60 (first [-1, -19]) |
| 12 | vanilla | 1614 | 6378 | 3548 | 2717 | 113 | 52 (first [-1, -17]) |
| 12 | quicksilver | 1614 | 6380 | 3507 | 2684 | 189 | 58 (first [-15, 5]) |
| 13 | vanilla | 1614 | 6378 | 3524 | 2692 | 162 | 70 (first [-1, -16]) |
| 13 | quicksilver | 1614 | 6378 | 3453 | 2642 | 283 | 101 (first [-1, -18]) |
| 14 | vanilla | 1614 | 6378 | 3566 | 2675 | 137 | 75 (first [-1, -18]) |
| 14 | quicksilver | 1614 | 6378 | 3482 | 2650 | 246 | 86 (first [-10, -17]) |
| 15 | vanilla | 1614 | 6378 | 3511 | 2674 | 193 | 80 (first [-1, -19]) |
| 15 | quicksilver | 1614 | 6378 | 3488 | 2719 | 171 | 74 (first [-10, -16]) |
| 16 | vanilla | 1614 | 6378 | 3517 | 2686 | 175 | 73 (first [-1, -17]) |
| 16 | quicksilver | 1614 | 6378 | 3454 | 2754 | 170 | 56 (first [-1, -18]) |
| 17 | vanilla | 1614 | 6378 | 3489 | 2742 | 147 | 50 (first [-10, -18]) |
| 17 | quicksilver | 1614 | 6378 | 3502 | 2736 | 140 | 53 (first [-1, 11]) |
| 18 | vanilla | 1614 | 6380 | 3525 | 2680 | 175 | 92 (first [-1, 11]) |
| 18 | quicksilver | 1614 | 6378 | 3501 | 2726 | 151 | 48 (first [-10, 16]) |
| 19 | vanilla | 1614 | 6378 | 3501 | 2740 | 137 | 44 (first [-15, 12]) |
| 19 | quicksilver | 1614 | 6378 | 3547 | 2775 | 56 | 59 (first [-1, -18]) |
| 20 | vanilla | 1614 | 6378 | 3457 | 2762 | 159 | 46 (first [-10, 11]) |
| 20 | quicksilver | 1614 | 6378 | 3553 | 2677 | 148 | 69 (first [-1, -16]) |
| 21 | vanilla | 1614 | 6378 | 3462 | 2742 | 174 | 37 (first [-13, 16]) |
| 21 | quicksilver | 1614 | 6379 | 3479 | 2725 | 175 | 51 (first [-1, 17]) |
| 22 | vanilla | 1614 | 6378 | 3507 | 2719 | 152 | 58 (first [-1, -18]) |
| 22 | quicksilver | 1614 | 6378 | 3574 | 2721 | 83 | 65 (first [-15, 14]) |
| 23 | vanilla | 1614 | 6378 | 3518 | 2736 | 124 | 33 (first [-11, -18]) |
| 23 | quicksilver | 1614 | 6378 | 3526 | 2745 | 107 | 72 (first [-1, 10]) |
| 24 | vanilla | 1614 | 6378 | 3556 | 2749 | 73 | 61 (first [-1, -18]) |
| 24 | quicksilver | 1614 | 6379 | 3481 | 2672 | 226 | 48 (first [-1, -16]) |

Saved files against vanilla round 1 (every stored chunk; vanilla's rounds 2-24 are its noise):

| round | side | store | chunks | only one side | data differs (outside vanilla's noise) | same data, other bytes | keys that differ | header: place / time differs | not in the saved terrain |
|---|---|---|---|---|---|---|---|---|---|
| 1 | quicksilver | dimensions/minecraft/overworld/entities | 205 | 0 (0) | 2 (0) | 0 (0) | Entities 2 | 0 / 51 | 3 |
| 1 | quicksilver | dimensions/minecraft/overworld/poi | 71 | 0 (0) | 0 (0) | 0 (0) | - | 15 / 24 | 0 |
| 1 | quicksilver | dimensions/minecraft/overworld/region | 9801 | 0 (0) | 815 (49) | 0 (0) | LastUpdate 194, block_ticks 526, fluid_ticks 465, sections 2, sections:light 2 | 1551 / 1681 | 0 |
| 2 | vanilla | dimensions/minecraft/overworld/entities | 205 | 0 (0) | 2 (0) | 0 (0) | Entities 2 | 0 / 51 | 3 |
| 2 | vanilla | dimensions/minecraft/overworld/poi | 71 | 0 (0) | 0 (0) | 0 (0) | - | 16 / 24 | 0 |
| 2 | vanilla | dimensions/minecraft/overworld/region | 9801 | 0 (0) | 748 (0) | 0 (0) | LastUpdate 225, block_ticks 430, fluid_ticks 443, sections 3, sections:blocks 1, sections:light 2 | 1530 / 1681 | 0 |
| 2 | quicksilver | dimensions/minecraft/overworld/entities | 205 | 0 (0) | 5 (0) | 0 (0) | DataVersion 5, Entities 5, Position 5 | 0 / 51 | 3 |
| 2 | quicksilver | dimensions/minecraft/overworld/poi | 71 | 0 (0) | 0 (0) | 0 (0) | - | 14 / 24 | 0 |
| 2 | quicksilver | dimensions/minecraft/overworld/region | 9801 | 0 (0) | 811 (46) | 0 (0) | LastUpdate 175, block_ticks 491, fluid_ticks 498, sections 2, sections:light 2 | 1536 / 1681 | 0 |
| 3 | vanilla | dimensions/minecraft/overworld/entities | 205 | 0 (0) | 6 (0) | 0 (0) | DataVersion 5, Entities 6, Position 5 | 0 / 51 | 3 |
| 3 | vanilla | dimensions/minecraft/overworld/poi | 71 | 0 (0) | 0 (0) | 0 (0) | - | 12 / 24 | 0 |
| 3 | vanilla | dimensions/minecraft/overworld/region | 9801 | 0 (0) | 746 (0) | 0 (0) | LastUpdate 229, block_ticks 452, fluid_ticks 404, sections 1, sections:blocks 1 | 1528 / 1681 | 0 |
| 3 | quicksilver | dimensions/minecraft/overworld/entities | 205 | 0 (0) | 0 (0) | 0 (0) | - | 0 / 51 | 3 |
| 3 | quicksilver | dimensions/minecraft/overworld/poi | 71 | 0 (0) | 0 (0) | 0 (0) | - | 10 / 24 | 0 |
| 3 | quicksilver | dimensions/minecraft/overworld/region | 9801 | 0 (0) | 838 (42) | 0 (0) | LastUpdate 189, block_ticks 539, fluid_ticks 487, sections 1, sections:light 1 | 1553 / 1681 | 0 |
| 4 | vanilla | dimensions/minecraft/overworld/entities | 205 | 0 (0) | 1 (0) | 0 (0) | Entities 1 | 0 / 51 | 3 |
| 4 | vanilla | dimensions/minecraft/overworld/poi | 71 | 0 (0) | 0 (0) | 0 (0) | - | 11 / 24 | 0 |
| 4 | vanilla | dimensions/minecraft/overworld/region | 9801 | 0 (0) | 759 (0) | 0 (0) | LastUpdate 166, block_ticks 475, fluid_ticks 467 | 1538 / 1681 | 0 |
| 4 | quicksilver | dimensions/minecraft/overworld/entities | 205 | 0 (0) | 6 (0) | 0 (0) | DataVersion 5, Entities 6, Position 5 | 0 / 51 | 3 |
| 4 | quicksilver | dimensions/minecraft/overworld/poi | 71 | 0 (0) | 0 (0) | 0 (0) | - | 15 / 24 | 0 |
| 4 | quicksilver | dimensions/minecraft/overworld/region | 9801 | 0 (0) | 752 (65) | 0 (0) | LastUpdate 251, block_ticks 464, fluid_ticks 418, sections 1, sections:blocks 1 | 1538 / 1681 | 0 |
| 5 | vanilla | dimensions/minecraft/overworld/entities | 205 | 0 (0) | 6 (0) | 0 (0) | DataVersion 5, Entities 6, Position 5 | 0 / 51 | 3 |
| 5 | vanilla | dimensions/minecraft/overworld/poi | 71 | 0 (0) | 0 (0) | 0 (0) | - | 14 / 24 | 0 |
| 5 | vanilla | dimensions/minecraft/overworld/region | 9801 | 0 (0) | 769 (0) | 0 (0) | LastUpdate 196, block_ticks 475, fluid_ticks 466, sections 2, sections:blocks 1, sections:light 1 | 1553 / 1681 | 0 |
| 5 | quicksilver | dimensions/minecraft/overworld/entities | 205 | 0 (0) | 1 (0) | 0 (0) | Entities 1 | 0 / 51 | 3 |
| 5 | quicksilver | dimensions/minecraft/overworld/poi | 71 | 0 (0) | 0 (0) | 0 (0) | - | 12 / 24 | 0 |
| 5 | quicksilver | dimensions/minecraft/overworld/region | 9801 | 0 (0) | 769 (64) | 0 (0) | LastUpdate 186, block_ticks 479, fluid_ticks 454, sections 2, sections:light 2 | 1548 / 1681 | 0 |
| 6 | vanilla | dimensions/minecraft/overworld/entities | 205 | 0 (0) | 7 (0) | 0 (0) | DataVersion 5, Entities 7, Position 5 | 0 / 51 | 3 |
| 6 | vanilla | dimensions/minecraft/overworld/poi | 71 | 0 (0) | 0 (0) | 0 (0) | - | 10 / 24 | 0 |
| 6 | vanilla | dimensions/minecraft/overworld/region | 9801 | 0 (0) | 823 (0) | 0 (0) | LastUpdate 196, block_ticks 526, fluid_ticks 488, sections 1, sections:light 1 | 1544 / 1681 | 0 |
| 6 | quicksilver | dimensions/minecraft/overworld/entities | 205 | 0 (0) | 0 (0) | 0 (0) | - | 0 / 51 | 3 |
| 6 | quicksilver | dimensions/minecraft/overworld/poi | 71 | 0 (0) | 0 (0) | 0 (0) | - | 15 / 24 | 0 |
| 6 | quicksilver | dimensions/minecraft/overworld/region | 9801 | 0 (0) | 759 (89) | 0 (0) | LastUpdate 216, block_ticks 455, fluid_ticks 455, sections 1, sections:light 1 | 1538 / 1681 | 0 |
| 7 | vanilla | dimensions/minecraft/overworld/entities | 205 | 0 (0) | 203 (0) | 0 (0) | DataVersion 5, Entities 7, Position 5 | 0 / 205 | 3 |
| 7 | vanilla | dimensions/minecraft/overworld/poi | 71 | 0 (0) | 0 (0) | 0 (0) | - | 16 / 71 | 0 |
| 7 | vanilla | dimensions/minecraft/overworld/region | 9801 | 0 (0) | 753 (0) | 0 (0) | LastUpdate 192, block_ticks 461, fluid_ticks 459, sections 3, sections:blocks 1, sections:light 2 | 3566 / 9801 | 0 |
| 7 | quicksilver | dimensions/minecraft/overworld/entities | 205 | 0 (0) | 202 (0) | 0 (0) | Entities 1 | 0 / 205 | 3 |
| 7 | quicksilver | dimensions/minecraft/overworld/poi | 71 | 0 (0) | 0 (0) | 0 (0) | - | 16 / 71 | 0 |
| 7 | quicksilver | dimensions/minecraft/overworld/region | 9801 | 0 (0) | 830 (94) | 0 (0) | LastUpdate 205, block_ticks 537, fluid_ticks 486, sections 2, sections:blocks 1, sections:light 1 | 3569 / 9801 | 0 |
| 8 | vanilla | dimensions/minecraft/overworld/entities | 205 | 0 (0) | 202 (0) | 0 (0) | Entities 1 | 0 / 205 | 3 |
| 8 | vanilla | dimensions/minecraft/overworld/poi | 71 | 0 (0) | 0 (0) | 0 (0) | - | 15 / 71 | 0 |
| 8 | vanilla | dimensions/minecraft/overworld/region | 9801 | 0 (0) | 828 (0) | 0 (0) | LastUpdate 205, block_ticks 528, fluid_ticks 446, sections 1, sections:light 1 | 3569 / 9801 | 0 |
| 8 | quicksilver | dimensions/minecraft/overworld/entities | 205 | 0 (0) | 203 (0) | 0 (0) | Entities 2 | 0 / 205 | 3 |
| 8 | quicksilver | dimensions/minecraft/overworld/poi | 71 | 0 (0) | 0 (0) | 0 (0) | - | 12 / 71 | 0 |
| 8 | quicksilver | dimensions/minecraft/overworld/region | 9801 | 0 (0) | 796 (68) | 0 (0) | LastUpdate 213, block_ticks 495, fluid_ticks 438, sections 3, sections:light 3 | 3541 / 9801 | 0 |
| 9 | vanilla | dimensions/minecraft/overworld/entities | 205 | 0 (0) | 203 (0) | 0 (0) | Entities 2 | 0 / 205 | 3 |
| 9 | vanilla | dimensions/minecraft/overworld/poi | 71 | 0 (0) | 0 (0) | 0 (0) | - | 10 / 71 | 0 |
| 9 | vanilla | dimensions/minecraft/overworld/region | 9801 | 0 (0) | 884 (0) | 0 (0) | LastUpdate 171, block_ticks 582, fluid_ticks 539, sections 1, sections:light 1 | 3550 / 9801 | 0 |
| 9 | quicksilver | dimensions/minecraft/overworld/entities | 205 | 0 (0) | 202 (0) | 0 (0) | Entities 1 | 0 / 205 | 3 |
| 9 | quicksilver | dimensions/minecraft/overworld/poi | 71 | 0 (0) | 0 (0) | 0 (0) | - | 18 / 71 | 0 |
| 9 | quicksilver | dimensions/minecraft/overworld/region | 9801 | 0 (0) | 737 (70) | 0 (0) | LastUpdate 167, block_ticks 482, fluid_ticks 420, sections 2, sections:light 2 | 3560 / 9801 | 0 |
| 10 | vanilla | dimensions/minecraft/overworld/entities | 205 | 0 (0) | 202 (0) | 0 (0) | DataVersion 5, Entities 6, Position 5 | 0 / 205 | 3 |
| 10 | vanilla | dimensions/minecraft/overworld/poi | 71 | 0 (0) | 0 (0) | 0 (0) | - | 13 / 71 | 0 |
| 10 | vanilla | dimensions/minecraft/overworld/region | 9801 | 0 (0) | 793 (0) | 0 (0) | LastUpdate 185, block_ticks 512, fluid_ticks 461, sections 2, sections:light 2 | 3549 / 9801 | 0 |
| 10 | quicksilver | dimensions/minecraft/overworld/entities | 205 | 0 (0) | 202 (0) | 0 (0) | DataVersion 5, Entities 6, Position 5 | 0 / 205 | 3 |
| 10 | quicksilver | dimensions/minecraft/overworld/poi | 71 | 0 (0) | 0 (0) | 0 (0) | - | 9 / 71 | 0 |
| 10 | quicksilver | dimensions/minecraft/overworld/region | 9801 | 0 (0) | 838 (117) | 0 (0) | LastUpdate 226, block_ticks 527, fluid_ticks 455, sections 1, sections:light 1 | 3554 / 9801 | 0 |
| 11 | vanilla | dimensions/minecraft/overworld/entities | 205 | 0 (0) | 201 (0) | 0 (0) | - | 0 / 205 | 3 |
| 11 | vanilla | dimensions/minecraft/overworld/poi | 71 | 0 (0) | 0 (0) | 0 (0) | - | 14 / 71 | 0 |
| 11 | vanilla | dimensions/minecraft/overworld/region | 9801 | 0 (0) | 828 (0) | 0 (0) | LastUpdate 215, block_ticks 519, fluid_ticks 487, sections 1, sections:light 1 | 3571 / 9801 | 0 |
| 11 | quicksilver | dimensions/minecraft/overworld/entities | 205 | 0 (0) | 202 (0) | 0 (0) | DataVersion 5, Entities 6, Position 5 | 0 / 205 | 3 |
| 11 | quicksilver | dimensions/minecraft/overworld/poi | 71 | 0 (0) | 0 (0) | 0 (0) | - | 12 / 71 | 0 |
| 11 | quicksilver | dimensions/minecraft/overworld/region | 9801 | 0 (0) | 859 (76) | 0 (0) | LastUpdate 196, block_ticks 555, fluid_ticks 494, sections 1, sections:blocks 1 | 3583 / 9801 | 0 |
| 12 | vanilla | dimensions/minecraft/overworld/entities | 205 | 0 (0) | 201 (0) | 0 (0) | - | 0 / 205 | 3 |
| 12 | vanilla | dimensions/minecraft/overworld/poi | 71 | 0 (0) | 0 (0) | 0 (0) | - | 15 / 71 | 0 |
| 12 | vanilla | dimensions/minecraft/overworld/region | 9801 | 0 (0) | 864 (0) | 0 (0) | LastUpdate 217, block_ticks 537, fluid_ticks 529, sections 1, sections:blocks 1 | 3550 / 9801 | 0 |
| 12 | quicksilver | dimensions/minecraft/overworld/entities | 205 | 0 (0) | 203 (1) | 0 (0) | DataVersion 5, Entities 7, Position 5 | 0 / 205 | 3 |
| 12 | quicksilver | dimensions/minecraft/overworld/poi | 71 | 0 (0) | 0 (0) | 0 (0) | - | 16 / 71 | 0 |
| 12 | quicksilver | dimensions/minecraft/overworld/region | 9801 | 0 (0) | 872 (115) | 0 (0) | LastUpdate 199, block_ticks 570, fluid_ticks 522, sections 2, sections:light 2 | 3567 / 9801 | 0 |
| 13 | vanilla | dimensions/minecraft/overworld/entities | 205 | 0 (0) | 202 (0) | 0 (0) | Entities 1 | 0 / 205 | 3 |
| 13 | vanilla | dimensions/minecraft/overworld/poi | 71 | 0 (0) | 0 (0) | 0 (0) | - | 13 / 71 | 0 |
| 13 | vanilla | dimensions/minecraft/overworld/region | 9801 | 0 (0) | 823 (0) | 0 (0) | LastUpdate 196, block_ticks 529, fluid_ticks 485 | 3570 / 9801 | 0 |
| 13 | quicksilver | dimensions/minecraft/overworld/entities | 205 | 0 (0) | 201 (0) | 0 (0) | DataVersion 5, Entities 5, Position 5 | 0 / 205 | 3 |
| 13 | quicksilver | dimensions/minecraft/overworld/poi | 71 | 0 (0) | 0 (0) | 0 (0) | - | 15 / 71 | 0 |
| 13 | quicksilver | dimensions/minecraft/overworld/region | 9801 | 0 (0) | 836 (104) | 0 (0) | LastUpdate 207, block_ticks 556, fluid_ticks 447 | 3577 / 9801 | 0 |
| 14 | vanilla | dimensions/minecraft/overworld/entities | 205 | 0 (0) | 201 (0) | 0 (0) | - | 0 / 205 | 3 |
| 14 | vanilla | dimensions/minecraft/overworld/poi | 71 | 0 (0) | 0 (0) | 0 (0) | - | 15 / 71 | 0 |
| 14 | vanilla | dimensions/minecraft/overworld/region | 9801 | 0 (0) | 847 (0) | 0 (0) | LastUpdate 201, block_ticks 535, fluid_ticks 458, sections 1, sections:light 1 | 3563 / 9801 | 0 |
| 14 | quicksilver | dimensions/minecraft/overworld/entities | 205 | 0 (0) | 202 (0) | 0 (0) | DataVersion 5, Entities 6, Position 5 | 0 / 205 | 3 |
| 14 | quicksilver | dimensions/minecraft/overworld/poi | 71 | 0 (0) | 0 (0) | 0 (0) | - | 9 / 71 | 0 |
| 14 | quicksilver | dimensions/minecraft/overworld/region | 9801 | 0 (0) | 909 (85) | 0 (0) | LastUpdate 159, block_ticks 604, fluid_ticks 545, sections 2, sections:blocks 1, sections:light 1 | 3575 / 9801 | 0 |
| 15 | vanilla | dimensions/minecraft/overworld/entities | 205 | 0 (0) | 202 (0) | 0 (0) | Entities 1 | 0 / 205 | 3 |
| 15 | vanilla | dimensions/minecraft/overworld/poi | 71 | 0 (0) | 0 (0) | 0 (0) | - | 10 / 71 | 0 |
| 15 | vanilla | dimensions/minecraft/overworld/region | 9801 | 0 (0) | 889 (0) | 0 (0) | LastUpdate 209, block_ticks 574, fluid_ticks 505, sections 1, sections:light 1 | 3566 / 9801 | 0 |
| 15 | quicksilver | dimensions/minecraft/overworld/entities | 205 | 0 (0) | 201 (0) | 0 (0) | DataVersion 5, Entities 5, Position 5 | 0 / 205 | 3 |
| 15 | quicksilver | dimensions/minecraft/overworld/poi | 71 | 0 (0) | 0 (0) | 0 (0) | - | 19 / 71 | 0 |
| 15 | quicksilver | dimensions/minecraft/overworld/region | 9801 | 0 (0) | 878 (87) | 0 (0) | LastUpdate 214, block_ticks 565, fluid_ticks 519 | 3557 / 9801 | 0 |
| 16 | vanilla | dimensions/minecraft/overworld/entities | 205 | 0 (0) | 201 (0) | 0 (0) | - | 0 / 205 | 3 |
| 16 | vanilla | dimensions/minecraft/overworld/poi | 71 | 0 (0) | 0 (0) | 0 (0) | - | 11 / 71 | 0 |
| 16 | vanilla | dimensions/minecraft/overworld/region | 9801 | 0 (0) | 846 (0) | 0 (0) | LastUpdate 183, block_ticks 538, fluid_ticks 500, sections 1, sections:light 1 | 3556 / 9801 | 0 |
| 16 | quicksilver | dimensions/minecraft/overworld/entities | 205 | 0 (0) | 202 (0) | 0 (0) | Entities 1 | 0 / 205 | 3 |
| 16 | quicksilver | dimensions/minecraft/overworld/poi | 71 | 0 (0) | 0 (0) | 0 (0) | - | 10 / 71 | 0 |
| 16 | quicksilver | dimensions/minecraft/overworld/region | 9801 | 0 (0) | 778 (71) | 0 (0) | LastUpdate 193, block_ticks 500, fluid_ticks 437, sections 4, sections:blocks 1, sections:light 3 | 3546 / 9801 | 0 |
| 17 | vanilla | dimensions/minecraft/overworld/entities | 205 | 0 (0) | 203 (0) | 0 (0) | Entities 2 | 0 / 205 | 3 |
| 17 | vanilla | dimensions/minecraft/overworld/poi | 71 | 0 (0) | 0 (0) | 0 (0) | - | 10 / 71 | 0 |
| 17 | vanilla | dimensions/minecraft/overworld/region | 9801 | 0 (0) | 828 (0) | 0 (0) | LastUpdate 210, block_ticks 509, fluid_ticks 492, sections 1, sections:light 1 | 3575 / 9801 | 0 |
| 17 | quicksilver | dimensions/minecraft/overworld/entities | 205 | 0 (0) | 202 (0) | 0 (0) | Entities 1 | 0 / 205 | 3 |
| 17 | quicksilver | dimensions/minecraft/overworld/poi | 71 | 0 (0) | 0 (0) | 0 (0) | - | 17 / 71 | 0 |
| 17 | quicksilver | dimensions/minecraft/overworld/region | 9801 | 0 (0) | 853 (88) | 0 (0) | LastUpdate 180, block_ticks 554, fluid_ticks 485, sections 2, sections:light 2 | 3576 / 9801 | 0 |
| 18 | vanilla | dimensions/minecraft/overworld/entities | 205 | 0 (0) | 203 (0) | 0 (0) | DataVersion 5, Entities 7, Position 5 | 0 / 205 | 3 |
| 18 | vanilla | dimensions/minecraft/overworld/poi | 71 | 0 (0) | 0 (0) | 0 (0) | - | 8 / 71 | 0 |
| 18 | vanilla | dimensions/minecraft/overworld/region | 9801 | 0 (0) | 808 (0) | 0 (0) | LastUpdate 204, block_ticks 499, fluid_ticks 452, sections 2, sections:blocks 1, sections:light 1 | 3562 / 9801 | 0 |
| 18 | quicksilver | dimensions/minecraft/overworld/entities | 205 | 0 (0) | 201 (0) | 0 (0) | DataVersion 5, Entities 5, Position 5 | 0 / 205 | 3 |
| 18 | quicksilver | dimensions/minecraft/overworld/poi | 71 | 0 (0) | 0 (0) | 0 (0) | - | 13 / 71 | 0 |
| 18 | quicksilver | dimensions/minecraft/overworld/region | 9801 | 0 (0) | 874 (107) | 0 (0) | LastUpdate 205, block_ticks 581, fluid_ticks 484, sections 1, sections:light 1 | 3576 / 9801 | 0 |
| 19 | vanilla | dimensions/minecraft/overworld/entities | 205 | 0 (0) | 8 (0) | 0 (0) | DataVersion 5, Entities 6, Position 5 | 0 / 205 | 3 |
| 19 | vanilla | dimensions/minecraft/overworld/poi | 71 | 0 (0) | 0 (0) | 0 (0) | - | 15 / 71 | 0 |
| 19 | vanilla | dimensions/minecraft/overworld/region | 9801 | 0 (0) | 797 (0) | 0 (0) | LastUpdate 198, block_ticks 489, fluid_ticks 480, sections 2, sections:light 2 | 3419 / 9801 | 0 |
| 19 | quicksilver | dimensions/minecraft/overworld/entities | 205 | 0 (0) | 9 (0) | 0 (0) | DataVersion 5, Entities 7, Position 5 | 0 / 205 | 3 |
| 19 | quicksilver | dimensions/minecraft/overworld/poi | 71 | 0 (0) | 0 (0) | 0 (0) | - | 11 / 71 | 0 |
| 19 | quicksilver | dimensions/minecraft/overworld/region | 9801 | 0 (0) | 754 (63) | 0 (0) | LastUpdate 183, block_ticks 483, fluid_ticks 419, sections 3, sections:light 3 | 3455 / 9801 | 0 |
| 20 | vanilla | dimensions/minecraft/overworld/entities | 205 | 0 (0) | 8 (0) | 0 (0) | DataVersion 5, Entities 6, Position 5 | 0 / 205 | 3 |
| 20 | vanilla | dimensions/minecraft/overworld/poi | 71 | 0 (0) | 0 (0) | 0 (0) | - | 9 / 71 | 0 |
| 20 | vanilla | dimensions/minecraft/overworld/region | 9801 | 0 (0) | 778 (0) | 0 (0) | LastUpdate 201, block_ticks 510, fluid_ticks 452, sections 2, sections:light 2 | 3424 / 9801 | 0 |
| 20 | quicksilver | dimensions/minecraft/overworld/entities | 205 | 0 (0) | 8 (0) | 0 (0) | DataVersion 5, Entities 6, Position 5 | 0 / 205 | 3 |
| 20 | quicksilver | dimensions/minecraft/overworld/poi | 71 | 0 (0) | 0 (0) | 0 (0) | - | 14 / 71 | 0 |
| 20 | quicksilver | dimensions/minecraft/overworld/region | 9801 | 0 (0) | 867 (107) | 0 (0) | LastUpdate 222, block_ticks 530, fluid_ticks 500, sections 2, sections:blocks 1, sections:light 1 | 3424 / 9801 | 0 |
| 21 | vanilla | dimensions/minecraft/overworld/entities | 205 | 0 (0) | 2 (0) | 0 (0) | - | 0 / 205 | 3 |
| 21 | vanilla | dimensions/minecraft/overworld/poi | 71 | 0 (0) | 0 (0) | 0 (0) | - | 19 / 71 | 0 |
| 21 | vanilla | dimensions/minecraft/overworld/region | 9801 | 0 (0) | 875 (0) | 0 (0) | LastUpdate 185, block_ticks 578, fluid_ticks 523, sections 3, sections:blocks 1, sections:light 2 | 3456 / 9801 | 0 |
| 21 | quicksilver | dimensions/minecraft/overworld/entities | 205 | 0 (0) | 3 (0) | 0 (0) | Entities 1 | 0 / 205 | 3 |
| 21 | quicksilver | dimensions/minecraft/overworld/poi | 71 | 0 (0) | 0 (0) | 0 (0) | - | 10 / 71 | 0 |
| 21 | quicksilver | dimensions/minecraft/overworld/region | 9801 | 0 (0) | 820 (84) | 0 (0) | LastUpdate 202, block_ticks 505, fluid_ticks 491, sections 2, sections:light 2 | 3445 / 9801 | 0 |
| 22 | vanilla | dimensions/minecraft/overworld/entities | 205 | 0 (0) | 7 (0) | 0 (0) | DataVersion 5, Entities 5, Position 5 | 0 / 205 | 3 |
| 22 | vanilla | dimensions/minecraft/overworld/poi | 71 | 0 (0) | 0 (0) | 0 (0) | - | 18 / 71 | 0 |
| 22 | vanilla | dimensions/minecraft/overworld/region | 9801 | 0 (0) | 729 (0) | 0 (0) | LastUpdate 201, block_ticks 439, fluid_ticks 419, sections 3, sections:blocks 1, sections:light 2 | 3427 / 9801 | 0 |
| 22 | quicksilver | dimensions/minecraft/overworld/entities | 205 | 0 (0) | 3 (0) | 0 (0) | Entities 1 | 0 / 205 | 3 |
| 22 | quicksilver | dimensions/minecraft/overworld/poi | 71 | 0 (0) | 0 (0) | 0 (0) | - | 18 / 71 | 0 |
| 22 | quicksilver | dimensions/minecraft/overworld/region | 9801 | 0 (0) | 791 (80) | 0 (0) | LastUpdate 197, block_ticks 492, fluid_ticks 441 | 3438 / 9801 | 0 |
| 23 | vanilla | dimensions/minecraft/overworld/entities | 205 | 0 (0) | 2 (0) | 0 (0) | - | 0 / 205 | 3 |
| 23 | vanilla | dimensions/minecraft/overworld/poi | 71 | 0 (0) | 0 (0) | 0 (0) | - | 16 / 71 | 0 |
| 23 | vanilla | dimensions/minecraft/overworld/region | 9801 | 0 (0) | 800 (0) | 0 (0) | LastUpdate 196, block_ticks 519, fluid_ticks 460, sections 1, sections:light 1 | 3436 / 9801 | 0 |
| 23 | quicksilver | dimensions/minecraft/overworld/entities | 205 | 0 (0) | 7 (0) | 0 (0) | DataVersion 5, Entities 5, Position 5 | 0 / 205 | 3 |
| 23 | quicksilver | dimensions/minecraft/overworld/poi | 71 | 0 (0) | 0 (0) | 0 (0) | - | 13 / 71 | 0 |
| 23 | quicksilver | dimensions/minecraft/overworld/region | 9801 | 0 (0) | 731 (60) | 0 (0) | LastUpdate 199, block_ticks 453, fluid_ticks 454, sections 3, sections:blocks 1, sections:light 2 | 3434 / 9801 | 0 |
| 24 | vanilla | dimensions/minecraft/overworld/entities | 205 | 0 (0) | 8 (0) | 0 (0) | DataVersion 5, Entities 6, Position 5 | 0 / 205 | 3 |
| 24 | vanilla | dimensions/minecraft/overworld/poi | 71 | 0 (0) | 0 (0) | 0 (0) | - | 6 / 71 | 0 |
| 24 | vanilla | dimensions/minecraft/overworld/region | 9801 | 0 (0) | 788 (0) | 0 (0) | LastUpdate 195, block_ticks 500, fluid_ticks 461, sections 2, sections:blocks 1, sections:light 1 | 3427 / 9801 | 0 |
| 24 | quicksilver | dimensions/minecraft/overworld/entities | 205 | 0 (0) | 3 (0) | 0 (0) | Entities 1 | 0 / 205 | 3 |
| 24 | quicksilver | dimensions/minecraft/overworld/poi | 71 | 0 (0) | 0 (0) | 0 (0) | - | 16 / 71 | 0 |
| 24 | quicksilver | dimensions/minecraft/overworld/region | 9801 | 0 (0) | 764 (81) | 0 (0) | LastUpdate 181, block_ticks 485, fluid_ticks 414, sections 3, sections:light 3 | 3439 / 9801 | 0 |

Vanilla's noise (rounds 2-24 against 1): dimensions/minecraft/overworld/entities: 203 data, 0 bytes only, 0 one side, keys DataVersion 50, Entities 72, Position 50; dimensions/minecraft/overworld/poi: 0 data, 0 bytes only, 0 one side, keys -; dimensions/minecraft/overworld/region: 1095 data, 0 bytes only, 0 one side, keys LastUpdate 4576, block_ticks 11716, fluid_ticks 10876, sections 35, sections:blocks 9, sections:light 26

Verify run (full runs: chunks verify mode, every shared section checked against a real copy): finished; cow-sections=on, verify=on; saved files against vanilla round 1: entities: 0 data, 0 bytes only, 0 one side (outside vanilla's rounds), poi: 0 data, 0 bytes only, 0 one side (outside vanilla's rounds), region: 97 data, 0 bytes only, 0 one side (outside vanilla's rounds)

## core / save

| round | side | finished | mspt avg | p99 | max | over 50 ms | load ms/tick (in tick) | save ms/tick (in tick) | autosave ms/tick | autosave ticks (ms) | slowest ticks |
|---|---|---|---|---|---|---|---|---|---|---|---|
| 1 | vanilla | yes | 0.577 | 1.414 | 2528.199 | 12 | 0.000 (0.000) | 0.026 (0.026) | 0.025 | 5748 (67.1) | 700: 2528.2, 1600: 113.2, 2500: 103.5, 100: 98.4, 3100: 83.2 |
| 1 | quicksilver | yes | 0.575 | 0.954 | 2911.005 | 5 | 0.000 (0.000) | 0.020 (0.020) | 0.020 | 5747 (38.5) | 700: 2911.0, 2200: 112.8, 100: 75.2, 3797: 57.6, 2800: 53.0 |
| 2 | vanilla | yes | 0.580 | 0.867 | 2904.985 | 7 | 0.001 (0.001) | 0.027 (0.026) | 0.027 | 5745 (61.1) | 700: 2905.0, 2500: 118.2, 1300: 96.9, 3100: 91.1, 100: 66.2 |
| 2 | quicksilver | yes | 0.564 | 0.829 | 2753.052 | 6 | 0.001 (0.001) | 0.021 (0.021) | 0.021 | 5748 (53.3) | 700: 2753.1, 1300: 114.0, 1900: 78.7, 2500: 73.2, 100: 59.9 |
| 3 | vanilla | yes | 0.585 | 0.892 | 2936.128 | 7 | 0.000 (0.000) | 0.032 (0.031) | 0.031 | 5745 (89.2) | 700: 2936.1, 2800: 109.2, 1900: 102.7, 5745: 89.2, 1000: 60.4 |
| 3 | quicksilver | yes | 0.510 | 0.618 | 2531.029 | 5 | 0.000 (0.000) | 0.023 (0.022) | 0.022 | 5748 (47.2) | 700: 2531.0, 1000: 80.6, 1900: 72.3, 100: 55.1, 400: 53.5 |
| 4 | vanilla | yes | 0.540 | 1.092 | 2534.298 | 9 | 0.000 (0.000) | 0.023 (0.023) | 0.023 | 5749 (58.3) | 700: 2534.3, 2800: 105.2, 1300: 87.0, 2200: 82.5, 400: 80.1 |
| 4 | quicksilver | yes | 0.579 | 1.120 | 2911.634 | 5 | 0.001 (0.001) | 0.015 (0.015) | 0.015 | 5744 (113.5) | 700: 2911.6, 5744: 113.5, 2200: 99.9, 3309: 66.6, 100: 63.3 |
| 5 | vanilla | yes | 0.554 | 1.267 | 2460.522 | 7 | 0.001 (0.001) | 0.034 (0.034) | 0.034 | 5749 (92.6) | 700: 2460.5, 1000: 140.7, 3100: 110.5, 2200: 107.2, 5749: 92.6 |
| 5 | quicksilver | yes | 0.569 | 1.959 | 2632.701 | 6 | 0.001 (0.001) | 0.021 (0.021) | 0.020 | 5747 (113.8) | 700: 2632.7, 5747: 113.8, 400: 113.4, 1900: 92.3, 3458: 58.1 |
| 6 | vanilla | yes | 0.505 | 0.853 | 2343.250 | 7 | 0.000 (0.000) | 0.027 (0.027) | 0.027 | 5747 (48.4) | 700: 2343.2, 1900: 107.2, 2500: 83.2, 2800: 79.8, 3100: 76.0 |
| 6 | quicksilver | yes | 0.517 | 1.098 | 2372.823 | 7 | 0.001 (0.001) | 0.032 (0.031) | 0.031 | 5748 (42.1) | 700: 2372.8, 2500: 87.0, 100: 79.2, 2800: 77.1, 3100: 75.6 |
| 7 | vanilla | yes | 0.635 | 1.237 | 3123.705 | 7 | 0.000 (0.000) | 0.031 (0.031) | 0.030 | 5750 (53.8) | 700: 3123.7, 3100: 116.1, 100: 114.2, 2500: 83.4, 1769: 65.4 |
| 7 | quicksilver | yes | 0.603 | 0.785 | 2981.276 | 6 | 0.001 (0.001) | 0.033 (0.033) | 0.032 | 5745 (26.6) | 700: 2981.3, 1600: 129.1, 2800: 93.6, 1000: 93.3, 100: 70.9 |

| measure | vanilla median | Quicksilver median | Quicksilver / vanilla, median of rounds (range) | gated: trimmed geometric mean of rounds |
|---|---|---|---|---|
| MSPT average | 0.577 | 0.569 | 0.997 (0.87 to 1.07) | 0.993 |
| MSPT p99 | 1.092 | 0.954 | 0.956 (0.63 to 1.55) | 0.900 |
| slowest tick (ms) | 2534.298 | 2753.052 | 1.013 (0.86 to 1.15) | 1.024 |
| ticks over 50 ms | 7 | 6 | 0.857 (0.42 to 1.00) | 0.758 |
| chunk load, ms per tick (server thread) | 0.000 | 0.001 | 1.333 (1.00 to 2.00) | 1.320 |
|   of it in the tick | 0.000 | 0.001 | 1.333 (1.00 to 2.00) | 1.320 |
| chunk save, ms per tick (server thread) | 0.027 | 0.021 | 0.782 (0.61 to 1.18) | 0.794 |
|   of it in the tick | 0.027 | 0.021 | 0.785 (0.61 to 1.18) | 0.800 |
| autosave, ms per tick | 0.027 | 0.021 | 0.787 (0.59 to 1.16) | 0.793 |
| save-all tick (ms, mean of the script's) | 61.550 | 50.984 | 0.794 (0.61 to 1.06) | 0.799 |
| save-all flush tick (ms) | 2534.298 | 2753.052 | 1.013 (0.86 to 1.15) | 1.024 |
| autosave tick (ms, the game's own) | 61.059 | 47.206 | 0.870 (0.49 to 1.95) | 0.777 |

<details><summary>vanilla round 1: server thread by phase (samples, about 1 ms each; window 4081 ms, 22076 samples outside, 0 untimed)</summary>

| phase | in tick (Java / native) | between ticks (Java / native) | ms per tick, all | allocated MB |
|---|---|---|---|---|
| autosave | 155 / 20 | 1 / 0 | 0.025 | 274.2 |
| chunk save | 1 / 0 | 0 / 0 | 0.000 | 106.6 |
| entity save | 0 / 0 | 0 / 0 | 0.000 | 0.0 |
| POI save | 6 / 0 | 0 / 0 | 0.001 | 53.3 |
| chunk load | 0 / 0 | 0 / 0 | 0.000 | 0.0 |
| chunk to full (promote) | 2 / 0 | 0 / 0 | 0.000 | 0.0 |
| entity load | 0 / 0 | 0 / 0 | 0.000 | 0.0 |
| POI load | 0 / 0 | 0 / 0 | 0.000 | 0.0 |
| chunk unload | 2 / 0 | 0 / 0 | 0.000 | 0.0 |
| light | 0 / 0 | 0 / 0 | 0.000 | 0.0 |
| chunk system (tickets, holders, tasks) | 122 / 1 | 0 / 0 | 0.018 | 8.5 |
| tick, other | 138 / 7 | 0 / 0 | 0.021 | 72.7 |
| idle or other | 0 / 0 | 11 / 0 | 0.002 | 0.0 |

Top chunk methods (inclusive): MinecraftServer.tickServer 309, DedicatedServer.tickServer 309, MinecraftServer.runServer 308, MinecraftServer.processPacketsAndTick 308, MinecraftServer.lambda$spin$0 308, Thread.run 306, MinecraftServer.saveEverything 176, DedicatedServer.saveAllChunks 174, MinecraftServer.saveAllChunks 173, Harness.startTick 159, ServerTickEvents.lambda$static$1 158, ContextChain.mixinextras$bridge$runExecutable$mixinextras$wrapped$10$11 154, CommandDispatcher.execute 154, ContextChain.executeAll 154, SaveAllCommand.saveAll 154, ContextChain.runExecutable 154, ContextChain.runExecutable$mixinextras$wrapped$10 154, Harness.command 154, ServerLevel.save 150, SaveAllCommand.lambda$register$0 134, ServerChunkCache.save 131, ChunkMap.saveAllChunks 131, ServerLevel.tick 129, MinecraftServer.tickChildren 129, ChunkMap.save 125, SerializableChunkData.copyOf 121, ServerChunkCache.tick 119, ChunkMap.saveChunkIfNeeded 114, ServerChunkCache.tickChunks 101, NaturalSpawner.createState 73, ServerChunkCache.getFullChunk 67, LevelChunkSection.copy 51, PalettedContainer.copy 50, LevelChunkSection.<init> 50, PalettedContainer.<init> 46, PalettedContainer$Data.copy 45, NaturalSpawner.lambda$createState$0 26, ChunkResult$Success.ifSuccess 26, EnvironmentAttributeSystem$ValueSampler.computeValuePositional 23, EnvironmentAttributeSystem.getValue 23, EnvironmentAttributeReader.getValue 23, EnvironmentAttributeSystem$ValueSampler.getValue 23, EnvironmentAttributeSystem.lambda$addBiomeLayerForAttribute$0 22, LevelReader.getNoiseBiome 22, BiomeManager.getBiome 22, Encoder.encodeStart 22, AbstractPipeline.evaluate 22, MinecraftServer.autoSave 22, AbstractPipeline.wrapAndCopyInto 21, LevelStorageSource$LevelStorageAccess.saveDataTag 21, SaveAllCommand.lambda$register$1 20, LightEngine.getDataLayerData 19, LevelStorageSource$LevelStorageAccess.saveLevelData 19, MapCodec$MapCodecCodec.encode 18, LayerLightSectionStorage.getDataLayerData 18, AbstractPipeline.copyInto 18, LevelChunk.getBlockEntityNbtForSaving 17, BlockEntity.saveWithFullMetadata 16, TagValueOutput.store 16, RecordCodecBuilder$2.encode 15

Top chunk methods (self): PalettedContainer$Data.copy 41, ServerChunkCache.getFullChunk 25, ServerChunkCache.tickChunks 23, Long2ObjectOpenHashMap.get 15, Long2ObjectLinkedOpenHashMap.get 15, Long2ByteOpenHashMap.get 11, PalettedContainer.get 10, ServerChunkCache.getChunk 8, UnixFileDispatcherImpl.write0 8, Long2ObjectOpenHashMap$MapIterator.nextEntry 8, Comparator.lambda$comparingLong$6043328a$1 7, CompletableFuture.reportJoin 7, UnixNativeDispatcher.rename0 6, SerializableChunkData.copyOf 5, PalettedContainer.copy 4, NaturalSpawner.createState 3, HashMap.putVal 3, TicketStorage.purgeStaleTickets 3, ChunkMap.processUnloads 2, Encoder.encodeStart 2, PersistentEntitySectionManager.storeChunkSections 2, LevelChunk.getTicksForSerialization 2, Objects.requireNonNull 2, Object.clone 2, SimpleBitStorage.copy 2, UnixNativeDispatcher.open0 2, Heightmap.getRawData 2, LayerLightSectionStorage.getDataLayerData 2, Long2ByteOpenHashMap$MapEntrySet.fastIterator 2, ClassLoader.compareCerts 1

Threads (all samples in the window): Netty Epoll IO  1733, Worker-Main 1084, IO-Worker 858, Server thread 466

</details>

<details><summary>quicksilver round 1: server thread by phase (samples, about 1 ms each; window 4071 ms, 22107 samples outside, 0 untimed)</summary>

| phase | in tick (Java / native) | between ticks (Java / native) | ms per tick, all | allocated MB |
|---|---|---|---|---|
| autosave | 133 / 7 | 0 / 0 | 0.020 | 226.2 |
| chunk save | 1 / 0 | 0 / 0 | 0.000 | 0.0 |
| entity save | 0 / 0 | 0 / 0 | 0.000 | 0.0 |
| POI save | 2 / 0 | 0 / 0 | 0.000 | 0.0 |
| chunk load | 0 / 0 | 0 / 0 | 0.000 | 0.0 |
| chunk to full (promote) | 3 / 0 | 0 / 0 | 0.000 | 0.0 |
| entity load | 0 / 0 | 0 / 0 | 0.000 | 0.0 |
| POI load | 0 / 0 | 0 / 0 | 0.000 | 0.0 |
| chunk unload | 2 / 1 | 0 / 0 | 0.000 | 0.0 |
| light | 0 / 0 | 0 / 0 | 0.000 | 0.0 |
| chunk system (tickets, holders, tasks) | 70 / 1 | 0 / 0 | 0.010 | 124.7 |
| tick, other | 121 / 6 | 0 / 0 | 0.018 | 3.5 |
| idle or other | 0 / 0 | 2 / 0 | 0.000 | 0.0 |

Top chunk methods (inclusive): DedicatedServer.tickServer 220, MinecraftServer.tickServer 220, MinecraftServer.processPacketsAndTick 220, MinecraftServer.lambda$spin$0 220, MinecraftServer.runServer 220, Thread.run 217, MinecraftServer.saveAllChunks 139, DedicatedServer.saveAllChunks 139, MinecraftServer.saveEverything 139, Harness.startTick 134, ServerTickEvents.lambda$static$1 134, Harness.command 130, ContextChain.executeAll 130, ContextChain.runExecutable 130, CommandDispatcher.execute 130, SaveAllCommand.saveAll 130, ContextChain.runExecutable$mixinextras$wrapped$10 130, ContextChain.mixinextras$bridge$runExecutable$mixinextras$wrapped$10$11 130, ServerLevel.save 128, ServerChunkCache.save 112, ChunkMap.saveAllChunks 112, ChunkMap.save 108, SaveAllCommand.lambda$register$0 106, SerializableChunkData.copyOf 105, ChunkMap.saveChunkIfNeeded 93, ServerLevel.tick 76, MinecraftServer.tickChildren 76, ServerChunkCache.tick 63, ServerChunkCache.tickChunks 54, NaturalSpawner.createState 44, ServerChunkCache.getFullChunk 38, ChunkResult$Success.ifSuccess 35, NaturalSpawner.lambda$createState$0 35, EnvironmentAttributeSystem.getValue 27, EnvironmentAttributeReader.getValue 27, EnvironmentAttributeSystem$ValueSampler.computeValuePositional 24, EnvironmentAttributeSystem$ValueSampler.getValue 24, LevelChunkSection.<init> 24, LevelChunkSection.copy 24, SaveAllCommand.lambda$register$1 24, AbstractPipeline.evaluate 23, EnvironmentAttributeSystem.lambda$addBiomeLayerForAttribute$0 22, AbstractPipeline.wrapAndCopyInto 22, AbstractPipeline.copyInto 21, Encoder.encodeStart 18, LightEngine.getDataLayerData 18, LayerLightSectionStorage.getDataLayerData 18, ReferencePipeline$3$1.accept 18, ForEachOps$ForEachOp.evaluateSequential 17, AbstractList$RandomAccessSpliterator.forEachRemaining 17, ReferencePipeline.forEach 17, ForEachOps$ForEachOp$OfRef.evaluateSequential 17, BiomeManager.getBiome 16, ReferencePipeline$2$1.accept 16, DistanceManager.inBlockTickingRange 13, ServerLevel.shouldTickBlocksAt 13, SimulationChunkTracker.getLevel 13, Long2ByteOpenHashMap.get 13, LevelChunk.getBlockEntityNbtForSaving 12, TagValueOutput.store 12

Top chunk methods (self): Long2ByteOpenHashMap.get 13, SerializableChunkData.copyOf 13, PalettedContainer.create$quicksilver_$md$6eaec4$0 12, LevelChunkSection.<init> 12, Long2ObjectFunctions$SynchronizedFunction.get 9, Long2ObjectOpenHashMap.get 7, UnixFileDispatcherImpl.write0 6, ServerChunkCache.tickChunks 5, CompletableFuture.reportJoin 5, BiomeManager.getBiome 4, NaturalSpawner.createState 4, TimSort.sort 4, PalettedContainer.get 4, MobSpawnSettingsModifier$Overlay.apply 3, TimSort.countRunAndMakeAscending 3, Collections$UnmodifiableCollection$1.hasNext 3, ServerChunkCache.getChunk 2, EnvironmentAttributeSystem.lambda$addBiomeLayerForAttribute$0 2, Long2ObjectOpenHashMap.computeIfAbsent 2, Encoder.encodeStart 2, MappedRegistry.registrationInfo 2, ZipFile$Source.getEntryPos 2, Math.floorMod 2, LayerLightSectionStorage.getDataLayerData 2, PersistentEntitySectionManager.storeChunkSections 2, ServerChunkCache.storeInCache 2, CompoundTag.put 2, ChunkMap.processUnloads 2, ChunkPos.pack 2, RandomAccessFile.seek0 2

Threads (all samples in the window): Netty Epoll IO  1818, Worker-Main 1019, IO-Worker 924, Server thread 349

</details>

<details><summary>vanilla, all rounds: inside loads and saves (samples under each method, its callees)</summary>

- **MinecraftServer.saveEverything** 1372: DedicatedServer.saveAllChunks 1361, MinecraftServer.warnOnLowDiskSpace 11<br>two down: DedicatedServer.saveAllChunks > MinecraftServer.saveAllChunks 1360, MinecraftServer.warnOnLowDiskSpace > LevelStorageSource$LevelStorageAccess.checkForLowDiskSpace 9, DedicatedServer.saveAllChunks > NotificationManager.serverSaveCompleted 1
- **ServerLevel.save** 1249: ServerChunkCache.save 1096, PersistentEntitySectionManager.autoSave 108, ServerLevel.saveLevelData 23, PersistentEntitySectionManager.saveAll 22<br>two down: ServerChunkCache.save > ChunkMap.saveAllChunks 1095, PersistentEntitySectionManager.autoSave > AbstractLongCollection.forEach 94, ServerLevel.saveLevelData > SavedDataStorage.scheduleSave 20, PersistentEntitySectionManager.saveAll > LongCollection.removeIf 18, PersistentEntitySectionManager.autoSave > PersistentEntitySectionManager.getAllChunksToSave 13, ServerLevel.saveLevelData > SavedDataStorage.saveAndJoin 3, PersistentEntitySectionManager.saveAll > EntityStorage.flush 2, PersistentEntitySectionManager.saveAll > PersistentEntitySectionManager.getAllChunksToSave 2, PersistentEntitySectionManager.autoSave > MethodHandleNatives.linkMethodHandleConstant 1
- **ChunkMap.saveAllChunks** 1095: ChunkMap.saveChunkIfNeeded 972, ReferencePipeline.forEach 101, ReferencePipeline.toList 7, Long2ObjectLinkedOpenHashMap$ValueIterator.next 3<br>two down: ChunkMap.saveChunkIfNeeded > ChunkMap.save 954, ReferencePipeline.forEach > AbstractPipeline.evaluate 101, ChunkMap.saveChunkIfNeeded > GenerationChunkHolder.getLatestChunk 10, ReferencePipeline.toList > ReferencePipeline.toArray 7, ChunkMap.saveChunkIfNeeded > Long2LongOpenHashMap.getOrDefault 4, Long2ObjectLinkedOpenHashMap$ValueIterator.next > Long2ObjectLinkedOpenHashMap$MapIterator.nextEntry 2, ChunkMap.saveChunkIfNeeded > Long2LongOpenHashMap.put 2
- **ChunkMap.save** 1046: SerializableChunkData.copyOf 1022, CompletableFuture.supplyAsync 12, SimpleRegionStorage.write 6, ChunkMap.markPosition 3, CompletableFuture.handle 1, DirectMethodHandle.allocateInstance 1<br>two down: SerializableChunkData.copyOf > LevelChunkSection.copy 465, SerializableChunkData.copyOf > LightEngine.getDataLayerData 130, SerializableChunkData.copyOf > LevelChunk.getBlockEntityNbtForSaving 104, SerializableChunkData.copyOf > SerializableChunkData.packStructureData 90, SerializableChunkData.copyOf > LevelChunk.getTicksForSerialization 67, SerializableChunkData.copyOf > ReferencePipeline.toArray 35, SerializableChunkData.copyOf > DataLayer.copy 22, SerializableChunkData.copyOf > ChunkAccess.getBlockEntitiesPos 19, CompletableFuture.supplyAsync > CompletableFuture.asyncSupplyStage 12, SerializableChunkData.copyOf > Collections$UnmodifiableCollection$1.hasNext 10, SerializableChunkData.copyOf > Heightmap.getRawData 9, SimpleRegionStorage.write > IOWorker.store 6
- **SerializableChunkData.copyOf** 1022: LevelChunkSection.copy 465, LightEngine.getDataLayerData 130, LevelChunk.getBlockEntityNbtForSaving 104, SerializableChunkData.packStructureData 90, LevelChunk.getTicksForSerialization 67, ReferencePipeline.toArray 35, DataLayer.copy 22, ChunkAccess.getBlockEntitiesPos 19, Collections$UnmodifiableCollection$1.hasNext 10, Heightmap.getRawData 9, ChunkAccess.getHeightmaps 4, ChunkAccess.getAllStarts 3<br>two down: LevelChunkSection.copy > LevelChunkSection.<init> 452, LightEngine.getDataLayerData > LayerLightSectionStorage.getDataLayerData 126, LevelChunk.getBlockEntityNbtForSaving > BlockEntity.saveWithFullMetadata 98, SerializableChunkData.packStructureData > StructureStart.createTag 63, LevelChunk.getTicksForSerialization > LevelChunkTicks.pack 61, ReferencePipeline.toArray > AbstractPipeline.evaluateToArrayNode 35, ChunkAccess.getBlockEntitiesPos > AbstractCollection.addAll 13, DataLayer.copy > DataLayer.<init> 12, SerializableChunkData.packStructureData > CompoundTag.put 6, ChunkAccess.getBlockEntitiesPos > Sets.newHashSet 6, SerializableChunkData.packStructureData > Identifier.toString 6, LevelChunk.getBlockEntityNbtForSaving > LevelChunk.getBlockEntity 5
- **PersistentEntitySectionManager.autoSave** 108: AbstractLongCollection.forEach 94, PersistentEntitySectionManager.getAllChunksToSave 13, MethodHandleNatives.linkMethodHandleConstant 1<br>two down: AbstractLongCollection.forEach > LongIterable.forEach 94, PersistentEntitySectionManager.getAllChunksToSave > LongOpenHashSet.add 4, PersistentEntitySectionManager.getAllChunksToSave > Long2ObjectOpenHashMap$FastEntryIterator.next 3, PersistentEntitySectionManager.getAllChunksToSave > EntitySectionStorage.getAllChunksWithExistingSections 3, MethodHandleNatives.linkMethodHandleConstant > MethodHandles$Lookup.linkMethodHandleConstant 1
- **ChunkMap.processUnloads** 9: ChunkMap.saveChunksEagerly 3, LongOpenHashSet.iterator 1, ConcurrentLinkedQueue.size 1<br>two down: LongOpenHashSet.iterator > LongOpenHashSet$SetIterator.<init> 1
- **ChunkMap.saveChunksEagerly** 3: <br>two down: 

</details>

<details><summary>quicksilver, all rounds: inside loads and saves (samples under each method, its callees)</summary>

- **MinecraftServer.saveEverything** 1129: DedicatedServer.saveAllChunks 1124, MinecraftServer.warnOnLowDiskSpace 5<br>two down: DedicatedServer.saveAllChunks > MinecraftServer.saveAllChunks 1124, MinecraftServer.warnOnLowDiskSpace > LevelStorageSource$LevelStorageAccess.checkForLowDiskSpace 5
- **ServerLevel.save** 1038: ServerChunkCache.save 896, PersistentEntitySectionManager.autoSave 104, PersistentEntitySectionManager.saveAll 21, ServerLevel.saveLevelData 17<br>two down: ServerChunkCache.save > ChunkMap.saveAllChunks 896, PersistentEntitySectionManager.autoSave > AbstractLongCollection.forEach 98, PersistentEntitySectionManager.saveAll > LongCollection.removeIf 19, ServerLevel.saveLevelData > SavedDataStorage.scheduleSave 14, PersistentEntitySectionManager.autoSave > PersistentEntitySectionManager.getAllChunksToSave 6, ServerLevel.saveLevelData > SavedDataStorage.saveAndJoin 3, PersistentEntitySectionManager.saveAll > EntityStorage.flush 1, PersistentEntitySectionManager.saveAll > PersistentEntitySectionManager.getAllChunksToSave 1
- **ChunkMap.saveAllChunks** 896: ChunkMap.saveChunkIfNeeded 800, ReferencePipeline.forEach 74, Long2ObjectLinkedOpenHashMap$ValueIterator.next 6, ReferencePipeline.toList 3, CompletableFuture.join 1, Collection.stream 1<br>two down: ChunkMap.saveChunkIfNeeded > ChunkMap.save 786, ReferencePipeline.forEach > AbstractPipeline.evaluate 74, ChunkMap.saveChunkIfNeeded > Long2LongOpenHashMap.getOrDefault 6, ChunkMap.saveChunkIfNeeded > GenerationChunkHolder.getLatestChunk 6, Long2ObjectLinkedOpenHashMap$ValueIterator.next > Long2ObjectLinkedOpenHashMap$MapIterator.nextEntry 5, ReferencePipeline.toList > ReferencePipeline.toArray 3, ChunkMap.saveChunkIfNeeded > Long2LongOpenHashMap.put 2, Collection.stream > Long2ObjectLinkedOpenHashMap$1.spliterator 1
- **ChunkMap.save** 854: SerializableChunkData.copyOf 839, CompletableFuture.supplyAsync 8, SimpleRegionStorage.write 3, CompletableFuture.handle 1, ChunkAccess.tryMarkSaved 1, ChunkMap.markPosition 1, SectionStorage.flush 1<br>two down: SerializableChunkData.copyOf > LevelChunkSection.copy 301, SerializableChunkData.copyOf > LightEngine.getDataLayerData 122, SerializableChunkData.copyOf > LevelChunk.getBlockEntityNbtForSaving 116, SerializableChunkData.copyOf > SerializableChunkData.packStructureData 71, SerializableChunkData.copyOf > LevelChunk.getTicksForSerialization 60, SerializableChunkData.copyOf > ChunkAccess.getBlockEntitiesPos 14, SerializableChunkData.copyOf > Heightmap.getRawData 13, SerializableChunkData.copyOf > DataLayer.copy 12, SerializableChunkData.copyOf > ReferencePipeline.toArray 11, SerializableChunkData.copyOf > Collections$UnmodifiableCollection$1.hasNext 10, SerializableChunkData.copyOf > ArrayList.add 9, CompletableFuture.supplyAsync > CompletableFuture.asyncSupplyStage 7
- **SerializableChunkData.copyOf** 839: LevelChunkSection.copy 301, LightEngine.getDataLayerData 122, LevelChunk.getBlockEntityNbtForSaving 116, SerializableChunkData.packStructureData 71, LevelChunk.getTicksForSerialization 60, ChunkAccess.getBlockEntitiesPos 14, Heightmap.getRawData 13, DataLayer.copy 12, ReferencePipeline.toArray 10, Collections$UnmodifiableCollection$1.hasNext 9, ArrayList.add 9, ChunkAccess.getHeightmaps 5<br>two down: LevelChunkSection.copy > LevelChunkSection.<init> 294, LightEngine.getDataLayerData > LayerLightSectionStorage.getDataLayerData 117, LevelChunk.getBlockEntityNbtForSaving > BlockEntity.saveWithFullMetadata 108, LevelChunk.getTicksForSerialization > LevelChunkTicks.pack 56, SerializableChunkData.packStructureData > StructureStart.createTag 54, ReferencePipeline.toArray > AbstractPipeline.evaluateToArrayNode 11, ChunkAccess.getBlockEntitiesPos > AbstractCollection.addAll 9, ArrayList.add > ArrayList.add 9, DataLayer.copy > DataLayer.<init> 6, ChunkAccess.getBlockEntitiesPos > Sets.newHashSet 4, LevelChunk.getBlockEntityNbtForSaving > LevelChunk.getBlockEntity 4, ChunkAccess.getAllStarts > Collections.unmodifiableMap 4
- **PersistentEntitySectionManager.autoSave** 104: AbstractLongCollection.forEach 98, PersistentEntitySectionManager.getAllChunksToSave 6<br>two down: AbstractLongCollection.forEach > LongIterable.forEach 98, PersistentEntitySectionManager.getAllChunksToSave > LongOpenHashSet.add 4, PersistentEntitySectionManager.getAllChunksToSave > Long2ObjectOpenHashMap$FastEntryIterator.next 1, PersistentEntitySectionManager.getAllChunksToSave > EntitySectionStorage.getAllChunksWithExistingSections 1
- **ChunkMap.processUnloads** 9: ChunkMap.saveChunksEagerly 5, LongOpenHashSet.iterator 1<br>two down: ChunkMap.saveChunksEagerly > Util.getMillis 2, LongOpenHashSet.iterator > LongOpenHashSet$SetIterator.<init> 1
- **ChunkMap.saveChunksEagerly** 5: Util.getMillis 2<br>two down: Util.getMillis > Util.getNanos 2
- **SectionStorage.flush** 1: LongLinkedOpenHashSet.remove 1<br>two down: 

</details>

Every save's content (each chunk tag serialised for saving, against the other vanilla rounds' saves of that chunk at the same game tick):

| round | side | chunks saved | saves | compared | at a tick vanilla's rounds differ | no vanilla save at that tick | chunks with a save none of vanilla's |
|---|---|---|---|---|---|---|---|
| 1 | vanilla | 625 | 2972 | 2972 | 0 | 0 | 0 |
| 1 | quicksilver | 625 | 2796 | 2796 | 0 | 0 | 0 |
| 2 | vanilla | 625 | 2890 | 2890 | 0 | 0 | 0 |
| 2 | quicksilver | 625 | 2659 | 2659 | 0 | 0 | 0 |
| 3 | vanilla | 625 | 2804 | 2804 | 0 | 0 | 0 |
| 3 | quicksilver | 625 | 2478 | 2478 | 0 | 0 | 0 |
| 4 | vanilla | 625 | 2746 | 2746 | 0 | 0 | 0 |
| 4 | quicksilver | 625 | 2889 | 2889 | 0 | 0 | 0 |
| 5 | vanilla | 625 | 3162 | 2972 | 0 | 190 | 0 |
| 5 | quicksilver | 625 | 3302 | 3162 | 0 | 140 | 0 |
| 6 | vanilla | 625 | 2932 | 2932 | 0 | 0 | 0 |
| 6 | quicksilver | 625 | 2702 | 2702 | 0 | 0 | 0 |
| 7 | vanilla | 625 | 2658 | 2658 | 0 | 0 | 0 |
| 7 | quicksilver | 625 | 2916 | 2916 | 0 | 0 | 0 |

Saved files against vanilla round 1 (every stored chunk; vanilla's rounds 2-7 are its noise):

| round | side | store | chunks | only one side | data differs (outside vanilla's noise) | same data, other bytes | keys that differ | header: place / time differs | not in the saved terrain |
|---|---|---|---|---|---|---|---|---|---|
| 1 | quicksilver | dimensions/minecraft/overworld/entities | 204 | 0 (0) | 1 (0) | 0 (0) | Entities 1 | 0 / 16 | 2 |
| 1 | quicksilver | dimensions/minecraft/overworld/poi | 71 | 0 (0) | 0 (0) | 0 (0) | - | 5 / 9 | 0 |
| 1 | quicksilver | dimensions/minecraft/overworld/region | 9801 | 0 (0) | 0 (0) | 0 (0) | - | 457 / 625 | 0 |
| 2 | vanilla | dimensions/minecraft/overworld/entities | 204 | 0 (0) | 1 (0) | 0 (0) | Entities 1 | 0 / 16 | 2 |
| 2 | vanilla | dimensions/minecraft/overworld/poi | 71 | 0 (0) | 0 (0) | 0 (0) | - | 4 / 9 | 0 |
| 2 | vanilla | dimensions/minecraft/overworld/region | 9801 | 0 (0) | 0 (0) | 0 (0) | - | 499 / 625 | 0 |
| 2 | quicksilver | dimensions/minecraft/overworld/entities | 204 | 0 (0) | 3 (0) | 0 (0) | DataVersion 2, Entities 3, Position 2 | 0 / 16 | 2 |
| 2 | quicksilver | dimensions/minecraft/overworld/poi | 71 | 0 (0) | 0 (0) | 0 (0) | - | 8 / 9 | 0 |
| 2 | quicksilver | dimensions/minecraft/overworld/region | 9801 | 0 (0) | 0 (0) | 0 (0) | - | 498 / 625 | 0 |
| 3 | vanilla | dimensions/minecraft/overworld/entities | 204 | 0 (0) | 4 (0) | 0 (0) | DataVersion 2, Entities 4, Position 2 | 0 / 16 | 2 |
| 3 | vanilla | dimensions/minecraft/overworld/poi | 71 | 0 (0) | 0 (0) | 0 (0) | - | 7 / 9 | 0 |
| 3 | vanilla | dimensions/minecraft/overworld/region | 9801 | 0 (0) | 0 (0) | 0 (0) | - | 516 / 625 | 0 |
| 3 | quicksilver | dimensions/minecraft/overworld/entities | 204 | 0 (0) | 3 (0) | 0 (0) | DataVersion 2, Entities 3, Position 2 | 0 / 16 | 2 |
| 3 | quicksilver | dimensions/minecraft/overworld/poi | 71 | 0 (0) | 0 (0) | 0 (0) | - | 8 / 9 | 0 |
| 3 | quicksilver | dimensions/minecraft/overworld/region | 9801 | 0 (0) | 0 (0) | 0 (0) | - | 461 / 625 | 0 |
| 4 | vanilla | dimensions/minecraft/overworld/entities | 204 | 0 (0) | 1 (0) | 0 (0) | Entities 1 | 0 / 16 | 2 |
| 4 | vanilla | dimensions/minecraft/overworld/poi | 71 | 0 (0) | 0 (0) | 0 (0) | - | 5 / 9 | 0 |
| 4 | vanilla | dimensions/minecraft/overworld/region | 9801 | 0 (0) | 0 (0) | 0 (0) | - | 511 / 625 | 0 |
| 4 | quicksilver | dimensions/minecraft/overworld/entities | 204 | 0 (0) | 1 (0) | 0 (0) | Entities 1 | 0 / 16 | 2 |
| 4 | quicksilver | dimensions/minecraft/overworld/poi | 71 | 0 (0) | 0 (0) | 0 (0) | - | 5 / 9 | 0 |
| 4 | quicksilver | dimensions/minecraft/overworld/region | 9801 | 0 (0) | 0 (0) | 0 (0) | - | 462 / 625 | 0 |
| 5 | vanilla | dimensions/minecraft/overworld/entities | 204 | 0 (0) | 1 (0) | 0 (0) | Entities 1 | 0 / 16 | 2 |
| 5 | vanilla | dimensions/minecraft/overworld/poi | 71 | 0 (0) | 0 (0) | 0 (0) | - | 8 / 9 | 0 |
| 5 | vanilla | dimensions/minecraft/overworld/region | 9801 | 0 (0) | 0 (0) | 0 (0) | - | 475 / 625 | 0 |
| 5 | quicksilver | dimensions/minecraft/overworld/entities | 204 | 0 (0) | 1 (0) | 0 (0) | Entities 1 | 0 / 16 | 2 |
| 5 | quicksilver | dimensions/minecraft/overworld/poi | 71 | 0 (0) | 0 (0) | 0 (0) | - | 7 / 9 | 0 |
| 5 | quicksilver | dimensions/minecraft/overworld/region | 9801 | 0 (0) | 0 (0) | 0 (0) | - | 496 / 625 | 0 |
| 6 | vanilla | dimensions/minecraft/overworld/entities | 204 | 0 (0) | 3 (0) | 0 (0) | DataVersion 2, Entities 3, Position 2 | 0 / 16 | 2 |
| 6 | vanilla | dimensions/minecraft/overworld/poi | 71 | 0 (0) | 0 (0) | 0 (0) | - | 8 / 9 | 0 |
| 6 | vanilla | dimensions/minecraft/overworld/region | 9801 | 0 (0) | 0 (0) | 0 (0) | - | 478 / 625 | 0 |
| 6 | quicksilver | dimensions/minecraft/overworld/entities | 204 | 0 (0) | 0 (0) | 0 (0) | - | 0 / 16 | 2 |
| 6 | quicksilver | dimensions/minecraft/overworld/poi | 71 | 0 (0) | 0 (0) | 0 (0) | - | 7 / 9 | 0 |
| 6 | quicksilver | dimensions/minecraft/overworld/region | 9801 | 0 (0) | 0 (0) | 0 (0) | - | 486 / 625 | 0 |
| 7 | vanilla | dimensions/minecraft/overworld/entities | 204 | 0 (0) | 3 (0) | 0 (0) | DataVersion 2, Entities 3, Position 2 | 0 / 16 | 2 |
| 7 | vanilla | dimensions/minecraft/overworld/poi | 71 | 0 (0) | 0 (0) | 0 (0) | - | 6 / 9 | 0 |
| 7 | vanilla | dimensions/minecraft/overworld/region | 9801 | 0 (0) | 0 (0) | 0 (0) | - | 486 / 625 | 0 |
| 7 | quicksilver | dimensions/minecraft/overworld/entities | 204 | 0 (0) | 3 (0) | 0 (0) | DataVersion 2, Entities 3, Position 2 | 0 / 16 | 2 |
| 7 | quicksilver | dimensions/minecraft/overworld/poi | 71 | 0 (0) | 0 (0) | 0 (0) | - | 6 / 9 | 0 |
| 7 | quicksilver | dimensions/minecraft/overworld/region | 9801 | 0 (0) | 0 (0) | 0 (0) | - | 479 / 625 | 0 |

Vanilla's noise (rounds 2-7 against 1): dimensions/minecraft/overworld/entities: 4 data, 0 bytes only, 0 one side, keys DataVersion 6, Entities 13, Position 6; dimensions/minecraft/overworld/poi: 0 data, 0 bytes only, 0 one side, keys -; dimensions/minecraft/overworld/region: 0 data, 0 bytes only, 0 one side, keys -

Verify run (full runs: chunks verify mode, every shared section checked against a real copy): finished; cow-sections=on, verify=on; saved files against vanilla round 1: entities: 0 data, 0 bytes only, 0 one side (outside vanilla's rounds), poi: 0 data, 0 bytes only, 0 one side (outside vanilla's rounds), region: 0 data, 0 bytes only, 0 one side (outside vanilla's rounds)

## core / kill: a kill -9 mid-save (save-all flush of 625 changed chunks)

| run | killed mid-save | chunks: complete save's / its at another tick / written before its light settled / saved terrain's / other / unreadable (region) | entities, poi: other / unreadable | reloaded |
|---|---|---|---|---|
| quicksilver-killed1 | yes | 9588 / 131 / 0 / 82 / 0 / 0 | entities 0 / 0; poi 0 / 0 | yes |
| quicksilver-killed2 | yes | 9598 / 120 / 0 / 83 / 0 / 0 | entities 0 / 0; poi 0 / 0 | yes |
| vanilla-killed1 | yes | 9522 / 194 / 0 / 85 / 0 / 0 | entities 0 / 0; poi 0 / 0 | yes |
| vanilla-killed2 | yes | 9614 / 104 / 0 / 83 / 0 / 0 | entities 0 / 0; poi 0 / 0 | yes |
quicksilver-complete1 against vanilla's complete saves: entities 3 / 0 / 0; poi 0 / 0 / 0; region 0 / 0 / 0

quicksilver-complete2 against vanilla's complete saves: entities 0 / 0 / 0; poi 0 / 0 / 0; region 0 / 0 / 0


Each chunk of a killed save is either the complete save's (possibly written at another tick: it differs only in LastUpdate, block_ticks, fluid_ticks) or the saved terrain's: a kill loses the chunks not yet written, and breaks none. Entity and POI files are reported only (their data follows entity and POI timing, as in vanilla's own rounds).

