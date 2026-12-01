# Realistic Butchery - Minecraft Forge 1.21.11

A realism-focused Forge mod that makes killing animals and preparing food much more realistic.

**Repository:** https://github.com/lochlannulk-ui/RealisticButchery

## Features

### Realistic Animal Drops
When you kill cows, pigs, chickens, or sheep they now drop a full set of body parts:

**Cow:** Liver, Heart, Brain, Kidneys, Tongue, Ribs, Brisket, Ground Beef, Hide, Blood, Bones, Fat, Intestines  
**Pig:** Liver, Heart, Brain, Pork Belly (for bacon), Ribs, Ground Pork, Hide, Blood, Fat, Intestines  
**Chicken:** Liver, Heart, Gizzard, Wings, Thighs, Feathers Bundle, Blood  
**Sheep:** Liver, Heart, Lamb Ribs, Hide, Blood  

### Tools & Cutlery
- **Butcher Knife**, **Skinning Knife**, **Cleaver**, **Boning Knife**
- **Cutting Board**, **Wooden Spoon**, **Frying Pan**, **Cooking Pot**

### Kitchen Appliances (Blocks)
- Cutting Board, Stove, Oven, Prep Table, Meat Hook

### Foods & Dishes
Dozens of new food items: cooked organs/cuts, sausages, blood sausage, liver pâté, bone broth, steak & kidney pie, meat stew, fried brains, tongue sandwich, bacon & eggs, ribeye, pulled pork, chicken nuggets, hamburger, hot dog, and more.

Most raw meats have smelting recipes.

## How to Build the .jar (required on your machine)

The development environment here cannot finish the full Forge mappings step (memory limits), so you must build the jar yourself:

1. Install **JDK 21**
2. Clone this repo:
   ```
   git clone https://github.com/lochlannulk-ui/RealisticButchery.git
   cd RealisticButchery
   ```
3. Run:
   ```
   ./gradlew build
   ```
4. The finished mod jar will be at:
   ```
   build/libs/realisticbutchery-1.0.0.jar
   ```

First build downloads Minecraft + Forge and can take several minutes.

## Adding Textures
Items use placeholder models. Place 16x16 or 32x32 PNG textures in:
```
src/main/resources/assets/realisticbutchery/textures/item/
src/main/resources/assets/realisticbutchery/textures/block/
```

## Credits
Created for Lochlan Hulk. Version 1.0.0 for Minecraft 1.21.11 / Forge 61.2.5
