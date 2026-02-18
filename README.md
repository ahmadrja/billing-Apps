# Premium AI Billing (Android)

Production-oriented Android billing application using **Kotlin + MVVM + Clean Architecture + Jetpack Compose + Room + Firebase + Hilt**.

## Implemented modules (functional)

### 1) Business profile foundation
- Multi-business local model with active business selection.
- GSTIN, address, bank account, UPI id, invoice prefix/counter fields in entity and persistence.

### 2) Product & inventory
- Product create/list/delete from Compose screen.
- Includes category, HSN/SAC, prices, GST slab, stock and low-stock threshold.
- Auto stock deduction is triggered on invoice creation.

### 3) Customer management
- Customer create/list/delete from Compose screen.
- GST optional field, credit limit, outstanding balance tracking.
- Outstanding updates automatically when due remains after invoice payment.

### 4) Billing engine
- GST invoice creation with real tax split via CGST/SGST/IGST.
- Partial payment support and due amount calculation.
- Invoice list is persisted and displayed.
- Invoice write also updates stock and customer outstanding.

### 5) Expenses
- Expense add/list with categories and note.

### 6) Dashboard + AI + Reports
- Dashboard card metrics from live Room flows.
- AI insights generated from metrics via `GenerateAiInsightsUseCase`.
- Reports screen shows today/monthly/total sales, profit, receivables, invoice count.

### 7) Settings, security, platform hardening
- Encrypted SharedPreferences with auto-sync toggle.
- WorkManager + Hilt worker integration.
- Android 12 splash screen + adaptive launcher icons.
- Backup and data extraction policy XML configured.

## Architecture
- `data/` local DAOs/entities/repository and remote placeholders.
- `domain/` models, repository contract, use-cases.
- `presentation/` Compose screens and ViewModels with lifecycle-safe flow collection.
- `core/` DI, security, GST and PDF utilities.

## Build
```bash
./gradlew assembleDebug
```

> Note: In this container, Android Gradle Plugin resolution from Google Maven is blocked (HTTP 403), so full compile/test cannot be completed here.
