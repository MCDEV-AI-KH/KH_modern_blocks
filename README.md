# KH_modern_blocks

現代都市風のブロックを追加するMOD（MCDEV-AI-KH）。

- 環境: **Minecraft 26.1.2 / NeoForge 26.1.2.130 / Java 25 / Gradle 9.2.1**
- 開発ルール・ビルド方法: [CLAUDE.md](CLAUDE.md)

## ビルドと起動

`JAVA_HOME` を Java 25 にしてから、PowerShell でこのフォルダに移動して実行する。

```powershell
.\gradlew.bat build        # ビルド（build\libs\ に jar ができる）
.\gradlew.bat runClient    # このMODを入れた状態でマイクラを起動
```
