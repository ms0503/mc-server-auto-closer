# MC Server Auto Closer

[![License](https://img.shields.io/badge/License-MIT-00cc00.svg)](LICENSE.md)
[![Modrinth downloads](https://img.shields.io/modrinth/dt/eNYGqJbG?label=Modrinth+downloads&logo=modrinth)](https://modrinth.com/project/eNYGqJbG)
![Supported platforms](https://img.shields.io/badge/Forge-1.7.10,1.12.2-blue)
![Supported platforms](https://img.shields.io/badge/Fabric_%2F_Forge-1.16.5,1.17.1,1.18–1.18.2,1.19–1.19.4-blue)
![Supported platforms](https://img.shields.io/badge/Fabric_%2F_Forge_%2F_NeoForged-1.20–1.20.2,1.20.4-blue)
![Supported platforms](https://img.shields.io/badge/Fabric_%2F_NeoForged-1.20.5–1.20.6-blue)

[ja](https://github.com/ms0503/mc-server-auto-closer/blob/HEAD/README.ja.md)

This is a mod that automatically shuts down the Minecraft server if it remains unattended for a set period of time.

## Dependencies

- Minecraft 1.17.1 - 1.20.2
- Architectury API
  - 2.10.10 or later (1.17.1)
  - 3.9.62 or later (1.18 - 1.18.1)
  - 4.4.61 or later (1.18.2)
  - 5.5.16 or later (1.19)
  - 6.0.34 or later (1.19.1)
  - 6.0.37 or later (1.19.2)
  - 7.0.63 or later (1.19.3)
  - 8.1.73 or later (1.19.4)
  - 9.0.6 or later (1.20)
  - 9.0.8 or later (1.20.1)
  - 10.0.7 or later (1.20.2 with Fabric)
  - 10.0.8 or later (1.20.2 with Forge)
  - 10.0.11 or later (1.20.2 with NeoForge)
- Additional dependencies per mod loader below

### Fabric

- Fabric Loader
  - 0.12.6 or later (1.17.1)
  - 0.13.0 or later (1.18 - 1.18.1)
  - 0.13.2 or later (1.18.2)
  - 0.14.6 or later (1.19)
  - 0.14.8 or later (1.19.1 - 1.19.2)
  - 0.14.10 or later (1.19.3)
  - 0.14.14 or later (1.19.4)
  - 0.14.21 or later (1.20 - 1.20.1)
  - 0.14.22 or later (1.20.2)

### Forge

- Forge
  - 1.17.1-37.0.89 or later (1.17.1)
  - 1.18-38.0.17 or later (1.18)
  - 1.18.1-39.0.0 or later (1.18.1)
  - 1.18.2-40.0.0 or later (1.18.2)
  - 1.19-41.0.1 or later (1.19)
  - 1.19.1-42.0.0 or later (1.19.1)
  - 1.19.2-43.0.0 or later (1.19.2)
  - 1.19.3-44.0.0 or later (1.19.3)
  - 1.19.4-45.0.0 or later (1.19.4)
  - 1.20-46.0.1 or later (1.20)
  - 1.20.1-47.0.0 or later (1.20.1)
  - 1.20.2-48.0.0 or later (1.20.2)

### NeoForge

- NeoForge
  - 20.2.21-beta or later (1.20.2)

## Configuration

Configuration file is `config/mc_server_auto_closer.json`.

### `waitTime`

The time to wait after becoming unmanned until stopping.\
The unit is milliseconds.\
The initial value is `900000` ms (=15 minutes).

### `enableTimeStart`/`enableTimeEnd`

Specify the time to enable automatic stop.\
Specify in `HH:MM:SS` format.\
The default values are `02:00:00` and `08:00:00` respectively.

For example, if `waitTime` is 15 minutes, and the last player leaves 14 minutes before `enableTimeEnd`, automatic stop
will not activate as it will be outside the enabled time by the time `waitTime` expires.\
If you wish to initiate the automatic stop wait check until that time, specify that time plus `waitTime` as
`enableTimeEnd`.
