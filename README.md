# Realistic Butchery - Minecraft Forge 1.21.11

A realism-focused Forge mod that makes killing animals and preparing food much more realistic.

## Features

### Realistic Animal Drops
When you kill cows, pigs, chickens, or sheep they now drop a full set of body parts:

**Cow:** Liver, Heart, Brain, Kidneys, Tongue, Ribs, Brisket, Ground Beef, Hide, Blood, Bones, Fat, Intestines  
**Pig:** Liver, Heart, Brain, Pork Belly (for bacon), Ribs, Ground Pork, Hide, Blood, Fat, Intestines  
**Chicken:** Liver, Heart, Gizzard, Wings, Thighs, Feathers Bundle, Blood  
**Sheep:** Liver, Heart, Lamb Ribs, Hide, Blood  

### Tools & Cutlery
- **Butcher Knife** – general purpose butchering
- **Skinning Knife** – for hides
- **Cleaver** – heavy cutting
- **Boning Knife** – separating meat from bone
- **Cutting Board**, **Wooden Spoon**, **Frying Pan**, **Cooking Pot**

### Kitchen Appliances (Blocks)
- Cutting Board (block)
- Stove
- Oven
- Prep Table
- Meat Hook

Craft them with simple iron / wood / brick recipes.

### Foods & Dishes
Dozens of new food items including:
- Cooked organs and cuts
- Raw & cooked sausages
- Blood sausage
- Liver pâté
- Bone broth
- Steak and kidney pie
- Meat stew
- Fried brains
- Tongue sandwich
- Bacon & eggs
- Ribeye steak
- Pulled pork
- Chicken nuggets
- Hamburger
- Hot dog

Most raw meats can be smelted into cooked versions.

## How to Build / Run

1. Make sure you have **JDK 21** installed.
2. Open a terminal in this folder.
3. Run:
   ```
   ./gradlew genEclipseRuns   # or genIntellijRuns
   ./gradlew runClient
   ```
4. The first run will download Minecraft + Forge dependencies (can take a while).

To produce a jar for distribution:
```
./gradlew build
```
The jar will appear in `build/libs/`.

## Adding Textures
All items currently use placeholder models pointing to `assets/realisticbutchery/textures/item/<name>.png`.  
You (or an artist) need to create 16x16 or 32x32 PNGs for each item and place them in:
```
src/main/resources/assets/realisticbutchery/textures/item/
src/main/resources/assets/realisticbutchery/textures/block/
```

## Expanding the Mod
- Add more animals (goats, horses, rabbits, etc.)
- Implement interactive skinning (right-click dead body with Skinning Knife)
- Add bleeding mechanics / blood fluid
- Block entities for the stove/oven with actual cooking GUIs
- More complex recipes (cutting board processing, etc.)
- Food effects (raw organs can give food poisoning, cooked organs give buffs, etc.)

## Credits
Created based on your description for a highly realistic hunting + cooking experience.
Version: 1.0.0 for Minecraft 1.21.11 / Forge 61.2.5
