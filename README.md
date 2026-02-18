# Premium AI Billing (Android)

Production-oriented Android billing app scaffold using **Kotlin + MVVM + Clean Architecture + Jetpack Compose + Room + Firebase + Hilt**.

## Step-by-step delivery

### 1) Project architecture setup
- Clean Architecture folders:
  - `data/` (Room, repository impl, Firebase integration)
  - `domain/` (models, repositories, use cases)
  - `presentation/` (Compose screens, navigation, view models)
  - `core/` (DI, security, GST utilities, PDF generation)
- Hilt dependency graph for DB/repository/Firebase.

### 2) Database schema
Implemented Room entities and DAOs for:
- Business profile (multi-business)
- Customers
- Products & inventory
- Invoices + invoice items
- Expenses

Includes GST fields (CGST/SGST/IGST), payment status, HSN/SAC and stock thresholds.

### 3) UI screens
Compose Material3 navigation with feature routes:
- Dashboard
- Customers
- Products
- Invoices
- Reports
- Expenses
- AI Insights
- Settings

Dark/light support via Material 3 theme.

### 4) Business logic
- Offline-first repository.
- GST calculator utility supporting intra/inter state tax.
- Invoice creation use case with tax breakup and payment status.
- Dashboard metrics aggregation from Room flows.

### 5) Reports generation
- PDF GST summary generation using Android `PdfDocument` API.

### 6) AI module integration
- `GenerateAiInsightsUseCase` to create business-oriented suggestions:
  - high receivables reminders
  - low stock recommendations
  - monthly performance summary

### 7) Final optimization checklist
- Minification enabled for release.
- Encrypted shared preferences for sensitive key-value data.
- No verbose logging of secrets.
- Offline-first data model with optional Firebase sync worker.
- Target/compile SDK set to 35 and min SDK 24.

## Play Store & compliance notes
Before release, complete:
1. Replace launcher icons and app branding.
2. Add privacy policy URL and in-app data safety disclosures.
3. Configure Firebase security rules (least privilege + auth checks).
4. Add phone OTP and email sign-in UI flows.
5. Add import/export and Google Drive backup runtime permission flow.
6. Add printer SDK integration and device-specific QA.
7. Add full UI/instrumentation test coverage and CI.

## Build
```bash
./gradlew assembleDebug
```


## Recent hardening updates
- Updated to newer plugin and dependency versions for Kotlin/AGP/Hilt/Firebase/Navigation.
- Added proper app launcher icons (adaptive icon) and Android 12+ splash screen theme.
- Added `data_extraction_rules.xml` and improved backup policy declarations in manifest.
- Improved dashboard state collection and bottom navigation state restoration.
