# MC Server Auto Closer

[![License](https://img.shields.io/badge/License-MIT-00cc00.svg)](LICENSE.md)
[![Modrinth downloads](https://img.shields.io/modrinth/dt/eNYGqJbG?label=Modrinth+downloads&logo=modrinth)](https://modrinth.com/project/eNYGqJbG)
![Supported platforms](https://img.shields.io/badge/Forge-1.7.10,1.12.2-blue)
![Supported platforms](https://img.shields.io/badge/Fabric_%2F_Forge-1.16.5,1.17.1,1.18%E2%80%931.18.2,1.19%E2%80%931.19.4-blue)
![Supported platforms](https://img.shields.io/badge/Fabric_%2F_Forge_%2F_NeoForged-1.20%E2%80%931.20.2,1.20.4-blue)
![Supported platforms](https://img.shields.io/badge/Fabric_%2F_NeoForged-1.20.5%E2%80%931.20.6-blue)

[ja](https://github.com/ms0503/mc-server-auto-closer/blob/HEAD/README.ja.md)

This is a mod that automatically shuts down the Minecraft server if it remains
unattended for a set period of time.

## Dependencies

- Minecraft 1.7.10, 1.12.2 and 1.17.1 - 1.20.2
- Additional dependencies per minecraft version below

| Minecraft | Architectury API | Fabric Loader (\*1) |      Forge (\*2)      |    NeoForge (\*3)     |
| :-------: | :--------------: | :-----------------: | :-------------------: | :-------------------: |
|  1.7.10   |        -         |          -          | 10.13.2.1300 or later |           -           |
|  1.12.2   |        -         |          -          | 14.23.0.2486 or later |           -           |
|  1.17.1   | 2.10.10 or later |   0.12.6 or later   |   37.0.89 or later    |           -           |
|   1.18    | 3.9.62 or later  |   0.13.0 or later   |   38.0.17 or later    |           -           |
|  1.18.1   | 3.9.62 or later  |   0.13.0 or later   |    39.0.0 or later    |           -           |
|  1.18.2   | 4.4.61 or later  |   0.13.2 or later   |    40.0.0 or later    |           -           |
|   1.19    | 5.5.16 or later  |   0.14.6 or later   |    41.0.1 or later    |           -           |
|  1.19.1   | 6.0.34 or later  |   0.14.8 or later   |    42.0.0 or later    |           -           |
|  1.19.2   | 6.0.37 or later  |   0.14.8 or later   |    43.0.0 or later    |           -           |
|  1.19.3   | 7.0.63 or later  |  0.14.10 or later   |    44.0.0 or later    |           -           |
|  1.19.4   | 8.1.73 or later  |  0.14.14 or later   |    45.0.0 or later    |           -           |
|   1.20    |  9.0.6 or later  |  0.14.21 or later   |    46.0.1 or later    |           -           |
|  1.20.1   |  9.0.8 or later  |  0.14.21 or later   |    47.0.0 or later    |           -           |
|  1.20.2   | 10.0.7 or later  |  0.14.22 or later   |    48.0.0 or later    | 20.2.21-beta or later |

\*1: Only when using Fabric\
\*2: Only when using Forge\
\*3: Only when using NeoForge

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

For example, if `waitTime` is 15 minutes, and the last player leaves 14 minutes
before `enableTimeEnd`, automatic stop will not activate as it will be outside
the enabled time by the time `waitTime` expires.\
If you wish to initiate the automatic stop wait check until that time, specify
that time plus `waitTime` as `enableTimeEnd`.
