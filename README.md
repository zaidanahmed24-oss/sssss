# WardenRod – Fishing Rods (Paper 1.21.11)

Six single-use fishing rods (1 durability), each in its own category in one GUI.

| Rod | What it does when reeled in |
|---|---|
| **SMP Kit Rod** | Wipes inventory, armor and offhand, gives a full diamond SMP PvP kit |
| **Cart Kit Rod** | Wipes inventory, armor and offhand, gives a high-tier cart kit (netherite, 16 TNT minecarts, 128 rails, flame bow, loaded crossbow, 8 totems) |
| **Wind Rod** | Detonates 128 wind charges at your feet and rockets you ~230 blocks up. No fall damage on landing |
| **Warden Rod** | Summons a Buffed Warden (Strength II, Speed II) at the bobber |
| **Army Rod** | Summons 48 Piglin Brutes + 10 maxed netherite Zombies that never hit you |
| **Nazdragon Rod** | Summons a rideable Ender Dragon that never hurts you |

## Nazdragon controls
| Key | Action |
|---|---|
| Mouse | Steer – the dragon flies where you look |
| W | Fly forward (Ctrl / sprint = boost) |
| Space | Climb |
| S | Brake / reverse |
| A / D | Strafe |
| F | Shoot a dragon ball at your crosshair |
| Shift | Dismount (the dragon leaves, no fall damage) |

It smashes through terrain when you fly into it (skips bedrock, liquids and chests/containers).

## Commands (`/rods`, aliases `/wardenrod`, `/wrod`, `/fishingrods`)
| Command | Who | What |
|---|---|---|
| `/rods` | player | Opens the GUI (pick a category, click the rod) |
| `/rods open <player>` | player or console | Opens the GUI for that player |
| `/rods give <player> <kit\|cart\|wind\|warden\|army\|nazdragon>` | player or console | Gives a rod directly |

## Permissions
- `rods.use` – use the command (default: op)
- `rods.others` – target other players (default: op)

## Tweaks
- Kit contents: `KitGiver.java`
- Army size: `BRUTE_COUNT` / `ZOMBIE_COUNT` in `ArmySpawner.java`
- Wind launch height: `PUSHING_CHARGES` in `WindLauncher.java`
- Dragon speeds, smoothing and fireball cooldown: constants at the top of `NazdragonController.java`
