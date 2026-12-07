# MC Server Auto Closer

[![License](https://img.shields.io/badge/License-MIT-00cc00.svg)](LICENSE.md)
[![Modrinth downloads](https://img.shields.io/modrinth/dt/eNYGqJbG?label=Modrinth+downloads&logo=modrinth)](https://modrinth.com/project/eNYGqJbG)
![Supported platforms](https://img.shields.io/badge/Forge-1.7.10,1.12.2-blue)
![Supported platforms](https://img.shields.io/badge/Fabric_%2F_Forge-1.16.5,1.17.1,1.18–1.18.2,1.19–1.19.4-blue)
![Supported platforms](https://img.shields.io/badge/Fabric_%2F_Forge_%2F_NeoForged-1.20–1.20.2,1.20.4-blue)
![Supported platforms](https://img.shields.io/badge/Fabric_%2F_NeoForged-1.20.5–1.20.6-blue)

[en](https://github.com/ms0503/mc-server-auto-closer/blob/HEAD/README.md)

Minecraftサーバーが無人状態で一定時間経過した場合に、自動でサーバーを停止させるMODです。

## 依存関係

- Minecraft 1.17.1〜1.20.2
- Architectury API
  - 2.10.10〜 (1.17.1)
  - 3.9.62〜 (1.18 - 1.18.1)
  - 4.4.61〜 (1.18.2)
  - 5.5.16〜 (1.19)
  - 6.0.34〜 (1.19.1)
  - 6.0.37〜 (1.19.2)
  - 7.0.63〜 (1.19.3)
  - 8.1.73〜 (1.19.4)
  - 9.0.6〜 (1.20)
  - 9.0.8〜 (1.20.1)
  - 10.0.7〜 (1.20.2 with Fabric)
  - 10.0.8〜 (1.20.2 with Forge)
  - 10.0.11〜 (1.20.2 with NeoForge)
- 以下のMODローダーごとの追加依存

### Fabric

- Fabric Loader
  - 0.12.6〜 (1.17.1)
  - 0.13.0〜 (1.18 - 1.18.1)
  - 0.13.2〜 (1.18.2)
  - 0.14.6〜 (1.19)
  - 0.14.8〜 (1.19.1 - 1.19.2)
  - 0.14.10〜 (1.19.3)
  - 0.14.14〜 (1.19.4)
  - 0.14.21〜 (1.20 - 1.20.1)
  - 0.14.22〜 (1.20.2)

### Forge

- Forge
  - 1.17.1-37.0.89〜 (1.17.1)
  - 1.18-38.0.17〜 (1.18)
  - 1.18.1-39.0.0〜 (1.18.1)
  - 1.18.2-40.0.0〜 (1.18.2)
  - 1.19-41.0.1〜 (1.19)
  - 1.19.1-42.0.0〜 (1.19.1)
  - 1.19.2-43.0.0〜 (1.19.2)
  - 1.19.3-44.0.0〜 (1.19.3)
  - 1.19.4-45.0.0〜 (1.19.4)
  - 1.20-46.0.1〜 (1.20)
  - 1.20.1-47.0.0〜 (1.20.1)
  - 1.20.2-48.0.0〜 (1.20.2)

### NeoForge

- NeoForge
  - 20.2.21-beta or later (1.20.2)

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
