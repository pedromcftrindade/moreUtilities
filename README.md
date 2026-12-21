# ✨ More Utilities

![Minecraft](https://img.shields.io/badge/Minecraft-26.3-62B47A?style=for-the-badge&logo=minecraft&logoColor=white)
![Fabric](https://img.shields.io/badge/Loader-Fabric%200.20.1-DBD0B4?style=for-the-badge)
![Java](https://img.shields.io/badge/Java-25%2B-ED8B00?style=for-the-badge&logo=openjdk&logoColor=white)
![License](https://img.shields.io/badge/License-CC0--1.0-lightgrey?style=for-the-badge)

A **Minecraft (Fabric)** mod that adds new utility items and food recipes to expand the vanilla experience, with full support for **English (EN-US)** and **Portuguese (PT-PT)** (more to be added in the future).

---

## 📦 Current Content

### 🍯 Items & Food

| Item | ID | Description / Properties | Recipe |
| :--- | :--- | :--- | :--- |
| **Glass Jar** | `more-utilities:glass_jar` | Reusable container (*Ingredients* tab). | 5× Glass |
| **Honey Bread** | `more-utilities:honey_bread` | Restores **8** hunger (`0.6` saturation). | 1× Bread + 1× Honey Bottle |
| **Sweet Berry Jam** | `more-utilities:sweet_berry_jam` | Restores **6** hunger (`0.3` saturation), stacks up to **16**, and returns a **Glass Jar** when consumed. | 1× Glass Jar + 3× Sweet Berries |

---

## 📋 Requirements

- **Minecraft:** `26.3`
- **Fabric Loader:** `>= 0.20.1`
- **Fabric API:** `0.170.0+26.3` (or compatible)
- **Java:** `25` or higher

---

## 🛠️ Development & Building

### 1. Clone the repository
```bash
git clone <repository-url>
cd moreUtilities
```

### 2. Run the Minecraft client
```bash
# Linux / macOS
./gradlew runClient

# Windows
.\gradlew.bat runClient
```

### 3. Build the `.jar` file
```bash
# Linux / macOS
./gradlew build

# Windows
.\gradlew.bat build
```
The compiled `.jar` will be located in `build/libs/`.

---

## 🌐 Supported Languages

- 🇺🇸 English (`en_us`)
- 🇵🇹 Portuguese (`pt_pt`)

---

## 📄 License

This project is licensed under **CC0-1.0** — see the [LICENSE](LICENSE) file for details.