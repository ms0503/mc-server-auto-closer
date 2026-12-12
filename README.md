# MC Server Auto Closer

[![License](https://img.shields.io/badge/License-MIT-00cc00.svg)](LICENSE.md)
[![Modrinth downloads](https://img.shields.io/modrinth/dt/eNYGqJbG?label=Modrinth+downloads&logo=modrinth)](https://modrinth.com/project/eNYGqJbG)
![Supported platforms](https://img.shields.io/badge/Forge-1.7.10,1.12.2-blue)
![Supported platforms](https://img.shields.io/badge/Fabric_%2F_Forge-1.16.5,1.17.1,1.18%E2%80%931.18.2,1.19%E2%80%931.19.4-blue)
![Supported platforms](https://img.shields.io/badge/Fabric_%2F_Forge_%2F_NeoForged-1.20%E2%80%931.20.4-blue)
![Supported platforms](https://img.shields.io/badge/Fabric_%2F_NeoForged-1.20.5%E2%80%931.20.6,1.21%E2%80%931.21.11,26.1.2%E2%80%9326.4-blue)
![Supported platforms](https://img.shields.io/badge/Fabric-26.1%E2%80%9326.1.1-blue)

[ja](https://github.com/ms0503/mc-server-auto-closer/blob/HEAD/README.ja.md)

This is a mod that automatically shuts down the Minecraft server if it remains
unattended for a set period of time.

## Dependencies

- Minecraft 1.7.10, 1.12.2 and 1.16.5 - 26.4
- Additional dependencies per minecraft version below

| Minecraft | Architectury API | Fabric Loader (\*1) |      Forge (\*2)      |     NeoForge (\*3)      | Quilt Loader (\*4, \*5) |
| :-------: | :--------------: | :-----------------: | :-------------------: | :---------------------: | :---------------------: |
|  1.7.10   |        -         |          -          | 10.13.2.1300 or later |            -            |            -            |
|  1.12.2   |        -         |          -          | 14.23.0.2486 or later |            -            |            -            |
|  1.16.5   | 1.32.63 or later |   0.13.0 or later   |   36.2.26 or later    |            -            |     0.17.4 or later     |
|  1.17.1   | 2.10.10 or later |   0.12.6 or later   |   37.0.89 or later    |            -            |     0.17.5 or later     |
|   1.18    | 3.9.62 or later  |   0.13.0 or later   |   38.0.17 or later    |            -            |     0.17.7 or later     |
|  1.18.1   | 3.9.62 or later  |   0.13.0 or later   |    39.0.0 or later    |            -            |     0.17.6 or later     |
|  1.18.2   | 4.4.61 or later  |   0.13.2 or later   |    40.0.0 or later    |            -            |     0.17.4 or later     |
|   1.19    | 5.5.16 or later  |   0.14.6 or later   |    41.0.1 or later    |            -            |     0.17.4 or later     |
|  1.19.1   | 6.0.34 or later  |   0.14.8 or later   |    42.0.0 or later    |            -            |     0.17.5 or later     |
|  1.19.2   | 6.0.37 or later  |   0.14.8 or later   |    43.0.0 or later    |            -            |     0.17.6 or later     |
|  1.19.3   | 7.0.63 or later  |  0.14.10 or later   |    44.0.0 or later    |            -            |     0.17.7 or later     |
|  1.19.4   | 8.1.73 or later  |  0.14.14 or later   |    45.0.0 or later    |            -            |     0.18.3 or later     |
|   1.20    |  9.0.6 or later  |  0.14.21 or later   |    46.0.1 or later    |            -            |    0.18.10 or later     |
|  1.20.1   |  9.0.8 or later  |  0.14.21 or later   |    47.0.0 or later    |            -            |     0.19.0 or later     |
|  1.20.2   | 10.0.7 or later  |  0.14.22 or later   |    48.0.0 or later    |  20.2.21-beta or later  |     0.23.1 or later     |
|  1.20.3   | 11.0.8 or later  |  0.14.23 or later   |           -           |            -            |     0.21.2 or later     |
|  1.20.3   | 11.0.7 or later  |          -          |    49.0.1 or later    |  20.3.1-beta or later   |            -            |
|  1.20.4   | 11.0.8 or later  |  0.14.23 or later   |           -           |            -            |     0.23.1 or later     |
|  1.20.4   | 11.0.7 or later  |          -          |    49.0.3 or later    |  20.4.0-beta or later   |            -            |
|  1.20.5   | 12.0.26 or later |   0.15.6 or later   |           -           |  20.5.0-beta or later   |     0.24.0 or later     |
|  1.20.6   | 12.0.27 or later |   0.15.6 or later   |           -           |  20.6.1-beta or later   |     0.25.0 or later     |
|   1.21    | 13.0.1 or later  |  0.15.11 or later   |           -           |  21.0.0-beta or later   |     0.26.0 or later     |
|  1.21.1   | 13.0.6 or later  |  0.15.11 or later   |           -           |     21.1.1 or later     |     0.26.0 or later     |
|  1.21.2   | 14.0.3 or later  |   0.16.7 or later   |           -           |  21.2.0-beta or later   |     0.27.0 or later     |
|  1.21.3   | 14.0.4 or later  |   0.16.7 or later   |           -           |  21.3.0-beta or later   |     0.27.0 or later     |
|  1.21.4   | 15.0.1 or later  |   0.16.9 or later   |           -           |  21.4.0-beta or later   |     0.27.1 or later     |
|  1.21.5   | 16.0.3 or later  |  0.16.10 or later   |           -           |  21.5.0-beta or later   |     0.28.0 or later     |
|  1.21.6   | 17.0.6 or later  |  0.16.13 or later   |           -           |            -            |     0.29.0 or later     |
|  1.21.6   | 17.0.4 or later  |          -          |           -           |  21.6.0-beta or later   |            -            |
|  1.21.7   | 17.0.6 or later  |  0.16.13 or later   |           -           |  21.7.0-beta or later   |     0.29.0 or later     |
|  1.21.8   | 17.0.8 or later  |  0.16.13 or later   |           -           |  21.8.0-beta or later   |     0.29.0 or later     |
|  1.21.9   | 18.0.3 or later  |   0.17.0 or later   |           -           |  21.9.0-beta or later   |     0.29.2 or later     |
|  1.21.10  | 18.0.5 or later  |   0.17.0 or later   |           -           |  21.10.0-beta or later  |     0.29.2 or later     |
|  1.21.11  | 19.0.1 or later  |   0.17.3 or later   |           -           |  21.11.0-beta or later  |     0.30.0 or later     |
|   26.1    | 20.0.2 or later  |   0.18.5 or later   |           -           |            -            |     0.30.0 or later     |
|  26.1.1   | 20.0.2 or later  |   0.18.5 or later   |           -           |            -            |     0.30.0 or later     |
|  26.1.2   | 20.0.2 or later  |   0.18.5 or later   |           -           | 26.1.2.21-beta or later |     0.30.0 or later     |
|   26.2    | 21.0.2 or later  |   0.19.3 or later   |           -           | 26.2.0.0-beta or later  |     0.30.1 or later     |
|   26.3    | 22.0.1 or later  |   0.19.5 or later   |           -           | 26.3.0.0-beta or later  |     0.30.2 or later     |
|   26.4    | 23.0.1 or later  |   0.20.0 or later   |           -           | 26.4.0.0-beta or later  |            -            |

\*1: Only when using Fabric\
\*2: Only when using Forge\
\*3: Only when using NeoForge\
\*4: Only when using Quilt\
\*5: Use Fabric version instead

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
