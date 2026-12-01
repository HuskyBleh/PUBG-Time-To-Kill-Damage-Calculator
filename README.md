<!--suppress LanguageDetectionInspection -->
# PUBG Time-To-Kill Damage Calculator ｜ PUBG武器伤害计算器
[English](README.md) | [中文](自述文件.md)

Original creator: "HuskyBleh" from https://space.bilibili.com/453575851

To use this program, if you are on macOS, download the "PCD.zip" file from releases, then simply double click to open a new terminal window with the app. You would likely need to go to System Settings, then allow the application under Privacy & Security. If you are not on macOS, download the source code and open it in any IDE that supports Java. Then, simply run main.java in the terminal.

All code here was created by myself. If you wish to use this program, please mention me somewhere, thank you :)

It should be noted that this calculator ONLY works for the game PUBG v44.1 found on Steam. All mobile versions are completely different, so DO NOT use this calculator for those games. If you were to download and modify this program, please keep in mind that all weapon multipliers are one to one accurate with PUBG, and if changed, will not represent what actually happens in-game. Therefore, please be cautious when making any claims about weapon damage if you decide to modify this program.

This program takes weapon base stats from the user. Then, it simulates shooting players to calculate the minimum time to kill (TTK) for that weapon. After 8 million simulations, it calculates an average TTK. A lower TTK corresponds to higher damage, which is a bit confusing, so the program also calculates a "Damage Score" (1/TTK). These two values are used to determine the true damage output of a weapon. Keep in mind that because TTK requires all shots to connect, damage calculations are only valid for close range engagements. At further distances, weapon recoil and bullet velocity become much more important than damage.

This program takes into account a total of 8 armor and health variations that I believe the be the most common and relevant. This included different combinations of LV2 and LV3 armor, and both 75 and 100 HP. I chose to not include variations with LV1 gear because by the time you can choose a weapon, you wouldn't be fighting players with LV1 gear.
