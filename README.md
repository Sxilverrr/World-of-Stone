<img width="768" height="456" alt="banner" src="https://github.com/user-attachments/assets/ec7683f1-746a-4ef4-91f7-76cc2884de30" />



A massive geological overhaul for Minecraft. 1800+ blocks across 24 stone strata in three types with full building sets, hundreds of speleothems, and highly customizable worldgen. This is a modern revamp of the Underground Biomes mod by ExterminatorJeff, CurtisA, LouisDB, Aang234, Kreezxil, and LemADEC.

## Strata System

The underground generates in layered geological strata which are inspired by real rock types:

- **Igneous:** Adamellite, Pyroxenite, Rhyolite, Tonalite, Gabbro, Latite, Komatiite, Dacite.
- **Metamorphic:** Gneiss, Eclogite, Marble, Quartzite, Blueschist, Greenschist, Soapstone, Migmatite.
- **Sedimentary:** Limestone, Chalk, Shale, Siltstone, Lignite, Dolomite, Greywacke, Chert.

Each variant has a full building palette (all stairs, slabs, and walls included):

- Strata Variant Cobblestone, Mossy Cobblestone, Bricks, Mossy Bricks, Cracked Bricks, Chiseled Bricks.
- Overgrown & Snowed Surface Variants.
- Strata Variant Sand, Sandstone, Cut Sandstone, Chiseled Sandstone, and Smooth Sandstone.
- Polished Strata Variants, Polished Stairs, Polished Slabs, Polished Walls.
- Strata Variant Tiles, Cracked Tiles, Tile Stairs, Tile Slabs, Tile Walls.
- Strata Variant Pillars, Smooth Strata, Smooth Strata Slabs, Gravel, Clay, Buttons, and Speleothems.
- Infested Strata, Cobblestone, Bricks, Mossy Bricks, Cracked Bricks, and Chiseled Bricks.

## Speleothems (260+)

Stalactite/stalagmite blocks for caves and nearly every block in the game:

- Vanilla strata speleothems (Stone, Granite, Deepslate, Calcite, Dripstone, Netherrack, Basalt, Blackstone, End Stone, Sandstone, Smooth Basalt).
- Terracotta speleothems (all 16 colors).
- Strata speleothems for all 24 variants and their sandstone forms.
- Decorative speleothems (130+): every wood type, wool, concrete, glazed terracotta, ore blocks, raw resource blocks, stained glass, coral, mushroom blocks, mud, soul sand/soil, ice, slime, honey, sculk, hay, bedrock, leaves, and more.
- Mimic speleothems: a block entity that takes the texture of any block you add to the config list (`mimicBlocks`) through NBT data.

## Ore Variants

- 24 strata variants along with the 4 vanilla overworld variants (Granite, Diorite, Andesite, Tuff) for all 8 types of ore is 224 overworld ore variants.
- Nether ore variants for Netherrack, Blackstone, and Basalt.
- End ore variants for End Stone.
- Obsidian ore variants for ores embedded in obsidian.

## Worldgen Systems

- **NOISE** (default, recommended): 3D noise-driven layered strata.
- **BLOB:** vanilla-style ore-vein blobs.
- **CHUNK:** patch regions, each chunk gets a single dominant variant, the original system used by Underground Biomes.

Surface stones automatically pick snowed or overgrown variants based on biome temperature and sky exposure. Snow that accumulates on exposed strata also converts them to snowed variants over time.

## Mason Villager Trades

- **LV 2:** buys chiseled bricks for emeralds.
- **LV 3:** buys raw stone/cobble; sells bricks, sandstone, mossy bricks, and smooth/chiseled sandstone.
- **LV 5:** sells pillar variants.

## Configuration

Basically everything is configurable.

- Toggles for stone replacement, speleothems, infested blocks, and mason trades.
- Every variant can be enabled/disabled along with their worldgen weight.
- All speleothems can be enabled/disabled for all variants.
- Worldgen system selection: scale, octaves, and noise type.
- Strata height ratios (igneous/metamorphic/sedimentary).
- Allow strata in deepslate layers.
- Allow vanilla ores in Nether/End.
- Allow obsidian ore variants.
- Allow overgrown/snowed for strata and vanilla stone variants.
- Strata drops cobblestone toggle.
- Lignite drops cobblestone instead of lignite coal toggle.
- Pillar variant trades toggle.
- Speleothem behavior (waterlogging, breaking, sky view, fall damage, drip damage, drop on fall).
- Fossil drop chance and custom drop block list.
- Mimic speleothem block list.

## Block Replacements

Datapacks can swap any block for another inside chosen stone regions. Files go in `data/<namespace>/worldofstone/replacements/`:

```json
{
  "region": "worldofstone:greywacke",
  "replacements": {
    "quark:cobblestone_bricks": "kubejs:greywacke_cobblestone_bricks",
    "quark:cobblestone_brick_stairs": "kubejs:greywacke_cobblestone_brick_stairs"
  }
}
```

- `region` is a strata variant (`worldofstone:greywacke`), a family (`worldofstone:sedimentary`), `*` for all 24, or a list of these.
- `{region}` in a target id becomes the region's name.
- A source starting with `#` is a block tag.
- A target can be a list. Each entry is a block id or `{"block": ..., "weight": ...}`, and one is picked at random per block.

```json
{
  "region": "*",
  "replacements": {
    "minecraft:cobblestone": "worldofstone:{region}_cobblestone",
    "#minecraft:stone_bricks": [
      {"block": "worldofstone:{region}_bricks", "weight": 6},
      {"block": "worldofstone:cracked_{region}_bricks", "weight": 3},
      "worldofstone:mossy_{region}_bricks"
    ]
  }
}
```

- An exact block entry wins over a tag entry for the same block.
- Block states carry over when the new block has them, so stairs keep their facing and slabs stay top or bottom.
- Entries take priority over World of Stone's own replacements. In regions without an entry, a listed block is handled as usual.
- Blocks only change where the worldgen system places strata, so anything above sea level needs `replaceStoneAboveGround`.

## Speleothem Compatibility

- Quark
- Create
- Biomes O' Plenty
- The Undergarden
- BetterEnd Forge
- Galosphere
- Oh The Biomes We've Gone
- Twilight Forest
- The Aether
- Deep Aether
- Blue Skies
- Spelunkery
- Ice and Fire
- Mystical Agriculture
- Forbidden and Arcanus
- Alex's Caves
- Ars Nouveau
- L_Ender's Cataclysm
- Twigs
- Architect's Palette
- Outer End
- Botania
- Ad Astra
- Caverns and Chasms
- Atmospheric
- Endergetic Expansion
- Wilder Wilds
- Regions Unexplored
- Born In Chaos
- Naturalist
- Yung's Cave Biomes
- Nature's Spirit
- Jaden's Nether Expansion
- Deeper and Darker
- The Deep Void
- Defiled Lands Preborn

These are built-in compatibilities. You can turn any modded block into a speleothem through the mimic speleothem system.

Compatible with any world generation mod.

## Credits

A modern port and revamp of Underground Biomes by ExterminatorJeff, CurtisA, LouisDB, Aang234, Kreezxil, and LemADEC.
