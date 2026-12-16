# Enchantips
Mod that enhances tooltips related to enchanting or enchantments.

## Dependencies
+ Minecraft 26.4 or greater
+ Fabric Loader 0.20.1 or greater
+ Fabric API 0.169.3 or greater

### For Configuration
+ Mod Menu 22.0.0 or greater

## Features

### The following per-enchantment values are optionally visible:
  - **Anvil Cost:** a value multiplied by the enchantment level that dictates how much it costs to apply via anvil.
  - **Weight:** a value that dictates how often the enchantment appears as an offer in the enchanting table.
  - **Maximum Level**
  - **Power:** a range of values that dictates which where an enchantment can appear in the enchantment table. Does not correspond 1:1 with actual visible level offers.
  - **Targets:** the items the enchantment is applicable to. Anvil-only items are indicated uniquely.
  - **Tags:** internal sets that the enchantment is a part of.

### The following per-itemstack values are optionally visible:
  - **Repair Cost:** the penalty applied when working this itemstack in an anvil
  - **Grinding Experience:** the amount of experience you get when passing the itemstack through a grindstone.
  - **Enchantability:** a bonus applied to the level offer in an enchanting table for this itemstack.

### The following enchanting aids are optional:
  - **Enchanting Power:** when enchanting an item, the game modifies the given level offer (e.g. level 30 enchantment) and uses that modified value to determine which enchantments you get. The best-guess range is displayed.
  - **Enchantment Seed:** enchantment offers are generated from a single number which does not change until an item is successfully enchanted. Enchantips attempts to make this number visible, and if successful, can show the real list of enchantments on every table offer.
  - **Anvil Optimizer:** indicates whether an anvil operation could have its price reduced (with the result item remaining unchanged) by swapping the items. There is also a one-click button that swaps the items for you, but _using the button could flag anticheats on servers._

### Miscellaneous features:
  - **Enchantment Sorting:** enchantments in tooltips are sorted according to user configuration.
  - **Item Highlights:** enchanted items optionally have a highlighted background. Highlights are also sorted according to user configuration.
  - **Enchantment Info Screen:** a screen that shows per-enchantment values all in one place. Openable via a configurable keybind.

For per-enchantment configuration, you will need to enter a world to initialize the configuration since enchantments are defined per-world. On later game sessions, before entering a world, any previously saved per-enchantment configurations will have an _Enchantips: Unknown_ title until entering a world that defines it.
