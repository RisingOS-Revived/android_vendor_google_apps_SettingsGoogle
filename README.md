# SettingsGoogle

Source-built Google Settings on top of AOSP Settings (`Settings-core`).
It overrides AOSP `Settings`.

Tree path: `vendor/unbundled_google/packages/SettingsGoogle`

## Modules

| Module | Type | Description |
|---|---|---|
| `SettingsGoogle` | app | Pixel Settings |
| `SettingsGoogle-core` | library | `com.google.android.settings` code and Google-added resources |
| `SettingsGoogle-SimpleMode` | library | Simple View, own R package |
| `SettingsGoogle-GeneralAccess` | library | Application class and feature factory |
| `SettingsGoogle-LocalePicker` | library | Setup wizard language and region picker, own R package |

## Layout

```
SettingsGoogle/
├── Android.bp                 SettingsGoogle, SettingsGoogle-core
├── AndroidManifest.xml        app manifest
├── AndroidManifest-res.xml    SettingsGoogle-core manifest
├── src/                       Google code
├── res/, res-product/         Google-added resources only
│
├── GeneralAccess/             application class, feature factory
├── LocalePicker/              setup wizard language and region picker
├── SimpleMode/                Simple View
│
└── overlay/
    └── no-rro/                overrides of AOSP Settings resources
```

## Product integration

Nothing here adds itself to a product. The platform source is expected to
do the wiring in its product makefiles:

```make
PRODUCT_PACKAGES += SettingsGoogle

PRODUCT_PACKAGE_OVERLAYS += vendor/unbundled_google/packages/SettingsGoogle/overlay/no-rro
PRODUCT_ENFORCE_RRO_EXCLUDED_OVERLAYS += vendor/unbundled_google/packages/SettingsGoogle/overlay/no-rro
```

- `overlay/no-rro` must stay a static overlay. It mirrors the AOSP paths of
  Settings' `res` and `res-product`.
- The platform also provides the privapp permissions file.
- Some features still come from the stock product/vendor RROs and Pixel
  sysconfig features.
