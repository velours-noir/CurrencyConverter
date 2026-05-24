# Currency Converter

A real-time currency converter desktop application built with Java Swing, featuring a modern dark UI and live exchange rates for 160+ world currencies.

![Java](https://img.shields.io/badge/Java-25-ED8B00?style=flat-square&logo=openjdk&logoColor=white)
![License](https://img.shields.io/badge/License-MIT-green?style=flat-square)
![Platform](https://img.shields.io/badge/Platform-Windows-blue?style=flat-square)

---

## Features

- **160+ currencies** — all major world currencies including exotic ones
- **Live exchange rates** — fetched from [open.er-api.com](https://open.er-api.com), no API key required
- **Offline fallback** — works with cached rates if the network is unavailable
- **Popular currencies grid** — click any currency chip to instantly set it as the target
- **Swap button** — flip From/To with one click (or `Ctrl+S`)
- **Copy result** — copy the converted value to clipboard with one click
- **Auto-refresh** — rates update automatically every hour
- **Keyboard shortcuts**: `Ctrl+R` refresh, `Ctrl+S` swap

## Screenshot

```
┌─────────────────────────────────────────────────────────┐
│  $  Currency Converter          Live exchange rates      │
│     Real-time exchange rates · 160+ currencies  [↻ Refresh] │
├─────────────────────────────────────────────────────────┤
│  AMOUNT                                                  │
│  ┌───────────────────────────────────────────────────┐  │
│  │  1                                                │  │
│  └───────────────────────────────────────────────────┘  │
│                                                          │
│  FROM              ⇄          TO                         │
│  ┌──────────────┐      ┌──────────────────────────────┐  │
│  │ USD          │      │ EUR                          │  │
│  └──────────────┘      └──────────────────────────────┘  │
│                                                          │
│  ─────────────────────────────────────────────────────  │
│                                                          │
│  0.9200  EUR                              [Copy]         │
│  1 USD = 0.92 EUR  ·  1 EUR = 1.0869 USD                │
├─────────────────────────────────────────────────────────┤
│  POPULAR CURRENCIES                                      │
│  ┌────────────────────┐  ┌────────────────────────────┐  │
│  │ EUR  Euro    0.9200│  │ GBP  Brit. Pound    0.7900 │  │
│  ├────────────────────┤  ├────────────────────────────┤  │
│  │ JPY  Jap. Yen 149.5│  │ CHF  Swiss Franc    0.8800 │  │
│  └────────────────────┘  └────────────────────────────┘  │
├─────────────────────────────────────────────────────────┤
│  ● 161 currencies loaded             Updated 14:32:01   │
└─────────────────────────────────────────────────────────┘
```

## Getting Started

### Option 1 — Windows Installer (recommended)

Download `CurrencyConverter-1.0.0.exe` from the [Releases](../../releases) page and run it.
No Java installation required — the runtime is bundled inside. After install the app appears in the Start menu and in "Apps & Features".

### Option 2 — Build from Source

**Prerequisites:** JDK 25, WiX Toolset v3.14+ (for the installer)

```powershell
# Clone the repository
git clone https://github.com/your-username/CurrencyConverter.git
cd CurrencyConverter

# Compile
javac src/CurrencyConverter.java -d out/production/CurrencyConverter

# Run directly
java -cp out/production/CurrencyConverter CurrencyConverter

# Build installer
jar cfm CurrencyConverter.jar manifest.txt -C out/production/CurrencyConverter .
jpackage --input . --name CurrencyConverter --main-jar CurrencyConverter.jar --main-class CurrencyConverter --type exe --dest dist --win-dir-chooser --win-shortcut --win-menu --app-version 1.0.0
```

### With IntelliJ IDEA

1. Open the project folder in IntelliJ IDEA
2. Set the SDK to Java 25
3. Run `CurrencyConverter.main()`

## How It Works

Exchange rates are fetched from the free [ExchangeRate-API](https://open.er-api.com) endpoint on startup and automatically refreshed every hour. All rates are relative to USD as the base currency; cross-rate conversion uses the formula:

```
result = (amount / rate_from) × rate_to
```

If the network request fails, the app falls back to a built-in set of approximate rates so it remains functional offline.

## Supported Currencies (sample)

| Code | Currency              | Code | Currency           |
|------|-----------------------|------|--------------------|
| USD  | US Dollar             | EUR  | Euro               |
| GBP  | British Pound         | JPY  | Japanese Yen       |
| CHF  | Swiss Franc           | CAD  | Canadian Dollar    |
| AUD  | Australian Dollar     | CNY  | Chinese Yuan       |
| INR  | Indian Rupee          | BRL  | Brazilian Real     |
| KRW  | South Korean Won      | SGD  | Singapore Dollar   |
| AED  | UAE Dirham            | KWD  | Kuwaiti Dinar      |
| ...  | *160+ total*          |      |                    |

## License

MIT — see [LICENSE](LICENSE) for details.

## Acknowledgments

- Exchange rates provided by [open.er-api.com](https://open.er-api.com) (free tier, no key required)
