# MC Server Auto Closer

[![License](https://img.shields.io/badge/License-MIT-00cc00.svg)](LICENSE.md)
[![Modrinth downloads](https://img.shields.io/modrinth/dt/eNYGqJbG?label=Modrinth+downloads&logo=modrinth)](https://modrinth.com/project/eNYGqJbG)
![Supported platforms](https://img.shields.io/badge/Forge-1.7.10,1.12.2-blue)
![Supported platforms](https://img.shields.io/badge/Fabric_%2F_Forge-1.16.5,1.17.1,1.18%E2%80%931.18.2,1.19%E2%80%931.19.4-blue)
![Supported platforms](https://img.shields.io/badge/Fabric_%2F_Forge_%2F_NeoForged-1.20%E2%80%931.20.2,1.20.4-blue)
![Supported platforms](https://img.shields.io/badge/Fabric_%2F_NeoForged-1.20.5%E2%80%931.20.6-blue)

[en](https://github.com/ms0503/mc-server-auto-closer/blob/HEAD/README.md)

Minecraftサーバーが無人状態で一定時間経過した場合に、自動でサーバーを停止させるMODです。

## 依存関係

- Minecraft 1.7.10・1.12.2・1.17.1〜1.20.2
- 以下のMinecraftバージョンごとの追加依存

| Minecraft | Architectury API | Fabric Loader (\*1) |  Forge (\*2)   | NeoForge (\*3) |
| :-------: | :--------------: | :-----------------: | :------------: | :------------: |
|  1.7.10   |        -         |          -          | 10.13.2.1300〜 |       -        |
|  1.12.2   |        -         |          -          | 14.23.0.2486〜 |       -        |
|  1.17.1   |    2.10.10〜     |      0.12.6〜       |   37.0.89〜    |       -        |
|   1.18    |     3.9.62〜     |      0.13.0〜       |   38.0.17〜    |       -        |
|  1.18.1   |     3.9.62〜     |      0.13.0〜       |    39.0.0〜    |       -        |
|  1.18.2   |     4.4.61〜     |      0.13.2〜       |    40.0.0〜    |       -        |
|   1.19    |     5.5.16〜     |      0.14.6〜       |    41.0.1〜    |       -        |
|  1.19.1   |     6.0.34〜     |      0.14.8〜       |    42.0.0〜    |       -        |
|  1.19.2   |     6.0.37〜     |      0.14.8〜       |    43.0.0〜    |       -        |
|  1.19.3   |     7.0.63〜     |      0.14.10〜      |    44.0.0〜    |       -        |
|  1.19.4   |     8.1.73〜     |      0.14.14〜      |    45.0.0〜    |       -        |
|   1.20    |     9.0.6〜      |      0.14.21〜      |    46.0.1〜    |       -        |
|  1.20.1   |     9.0.8〜      |      0.14.21〜      |    47.0.0〜    |       -        |
|  1.20.2   |     10.0.7〜     |      0.14.22〜      |    48.0.0〜    | 20.2.21-beta〜 |

\*1: Fabricを使用する場合のみ\
\*2: Forgeを使用する場合のみ\
\*3: NeoForgeを使用する場合のみ

## 設定

設定ファイルは`config/mc_server_auto_closer.json`です。

### `waitTime`

無人状態になってから停止させるまで待機する時間です。\
単位はmsです。\
初期値は`900000`ms (=15分)です。

### `enableTimeStart`/`enableTimeEnd`

自動停止を有効化する時間を指定します。\
`HH:MM:SS`で指定します。\
初期値はそれぞれ`02:00:00`/`08:00:00`です。

例えば、`waitTime`が15分だとした時、`enableTimeEnd`の14分前に最後のプレイヤーが抜けた場合、`waitTime`
が満了する頃には有効化時間外であるため自動停止は働きません。\
「その時間まで自動停止待機開始判定をさせたい」場合には、その時間+`waitTime`を`enableTimeEnd`に指定してください。
