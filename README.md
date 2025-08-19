# UPI Alerter 🔊

An Android application that provides real-time audio notifications for UPI (Unified Payments Interface) transactions. The app monitors incoming SMS messages from banks to detect payment confirmations and announces them audibly using text-to-speech technology, functioning like commercial UPI sound boxes used by merchants.

## 🚀 Features

### Core Functionality

- **Real-time Transaction Detection** - Monitors SMS messages for UPI payment confirmations
- **Audio Announcements** - Uses Text-to-Speech (TTS) to announce "Payment received rupees [amount]"
- **Bank Validation** - Only processes messages from official bank senders (ending with -S)
- **Transaction History** - Maintains a local database of all detected transactions using Room
- **Dual Monitoring** - Supports both SMS and notification-based detection (configurable)

### Smart Features

- **Multi-bank Support** - Works with all major Indian banks and UPI platforms
- **Intelligent Parsing** - Advanced regex patterns to extract transaction amounts accurately
- **Amount Formatting** - Smart formatting removes unnecessary decimals (1653.00 → 1653)
- **Background Processing** - Runs continuously without affecting device performance
- **Battery Optimization** - Handles Android battery optimization for reliable operation

### Security & Privacy

- **Official Bank Validation** - Only processes messages from verified bank senders
- **Local Storage** - All transaction data stored locally on device
- **No External Communication** - No data transmitted to external servers
- **Permission Control** - Granular control over SMS and notification access

## 📱 Screenshots & UI

The app features a clean Material Design interface with:

- Toggle switches for SMS and notification monitoring
- Permission management buttons with status indicators
- Transaction history viewer
- TTS test functionality
- Real-time status display

## 🛠️ Technical Stack

- **Platform**: Android (API 29+)
- **Language**: Java
- **Architecture**: Clean Architecture with Repository pattern
- **Database**: Room (SQLite) for local persistence
- **UI Framework**: Material Design Components
- **Background Processing**: Foreground Services
- **Text-to-Speech**: Android TTS API with Indian English support

## 📂 Project Structure

```
app/src/main/java/com/yourpackage/upialertsystem/
├── activities/
│   ├── MainActivity.java          # Main configuration interface
│   └── HistoryActivity.java       # Transaction history viewer
├── adapters/
│   └── TransactionAdapter.java    # RecyclerView adapter for transactions
├── database/
│   ├── TransactionDao.java        # Room DAO for database operations
│   └── TransactionDatabase.java   # Room database configuration
├── models/
│   └── Transaction.java           # Transaction data model
├── receivers/
│   └── SMSReceiver.java          # SMS broadcast receiver
├── services/
│   ├── NotificationListener.java  # Notification listener service
│   └── SMSListener.java          # SMS processing service
└── utils/
    ├── BankValidator.java        # Bank message validation
    ├── PermissionHelper.java     # Android permissions management
    ├── TTSHelper.java           # Text-to-speech functionality
    └── UPIParser.java           # UPI message parsing logic
```

## 🔧 Installation & Setup

### Prerequisites

- Android device running Android 10 (API 29) or higher
- SMS permission for reading bank messages
- Notification access (optional, for notification-based detection)

### Installation Steps

1. Clone the repository
2. Open in Android Studio
3. Build and install the APK
4. Grant required permissions:
   - SMS permission for reading bank messages
   - Notification access (optional)
   - Disable battery optimization for reliable background operation

### Configuration

1. Open the app and toggle SMS monitoring ON
2. Grant SMS permission when prompted
3. Optionally enable notification monitoring
4. Test TTS functionality using the test button
5. View transaction history in the History section

## 🏦 Supported Banks & Platforms

The app works with all major Indian banks and UPI platforms including:

- State Bank of India (SBI)
- HDFC Bank
- ICICI Bank
- Axis Bank
- Kotak Mahindra Bank
- Paytm
- PhonePe
- Google Pay (GPay)
- BHIM
- And many more...

## 🔍 How It Works

### SMS Processing Flow

1. **SMS Reception** - BroadcastReceiver intercepts incoming SMS messages
2. **Bank Validation** - Validates sender ends with "-S" (official bank format)
3. **UPI Detection** - Checks if message contains UPI-related keywords
4. **Amount Parsing** - Uses regex patterns to extract transaction amount
5. **Database Storage** - Saves transaction details to local Room database
6. **TTS Announcement** - Announces "Payment received rupees [amount]"

### Parsing Patterns

The app uses sophisticated regex patterns to detect:

- **Received Transactions**: "received", "credited" with amount
- **Sent Transactions**: "sent", "debited" with amount
- **Amount Formats**: Rs. 1,234.56, INR 1234, etc.
- **Multiple Banks**: Handles various bank message formats

## 📊 Database Schema

```sql
CREATE TABLE transactions (
    id INTEGER PRIMARY KEY AUTOINCREMENT,
    amount TEXT,
    sender TEXT,
    timestamp TEXT,
    type TEXT,           -- 'received' or 'sent'
    source TEXT,         -- 'sms' or 'notification'
    rawMessage TEXT
);
```

## 🎯 Use Cases

Perfect for:

- **Small Merchants** - Audio confirmation of customer payments
- **Market Vendors** - Hands-free payment monitoring while serving customers
- **Service Providers** - Instant payment notifications during service delivery
- **Accessibility** - Audio feedback for visually impaired users
- **Busy Environments** - Audio alerts when visual confirmation isn't practical

## 🔒 Privacy & Security

- **Local Processing** - All data processing happens on-device
- **No Network Access** - App doesn't require internet connectivity
- **Bank Validation** - Only processes messages from verified bank senders
- **Secure Storage** - Uses Android's secure local storage mechanisms
- **Permission Control** - Users have full control over granted permissions

## 📋 Version Information

- **Current Version**: 1.0
- **Target SDK**: Android 14 (API 34)
- **Minimum SDK**: Android 10 (API 29)
- **Package**: com.yourpackage.upialertsystem
- **APK Name**: UPI Alert System.apk

## 🤝 Contributing

Contributions are welcome! Please feel free to submit a Pull Request. For major changes, please open an issue first to discuss what you would like to change.

## 📄 License

This project is open source. Please check the license file for more details.

## 🐛 Known Issues & Limitations

- Requires SMS permission which some users may be hesitant to grant
- TTS quality depends on device's text-to-speech engine
- May not work with all regional bank message formats
- Battery optimization settings may need manual adjustment on some devices

## � FDownload APK

You can download and try the app here:
[📲 Download UPI Alert System APK](app/release/UPI Alert System.apk)

## 🔮 Future Enhancements

- Support for multiple languages
- Customizable TTS messages
- Transaction filtering and search
- Export functionality for transaction history
- Integration with popular accounting apps
- Support for QR code-based payments

## 🧑‍💻 Developer

**Justin Titus J**  
[LinkedIn](https://www.linkedin.com/in/justin-titus-j) • [GitHub](https://github.com/Justin-Titus)

---

**Note**: This app is designed to help merchants and individuals get audio feedback for UPI transactions. It processes SMS messages locally and doesn't transmit any data externally, ensuring complete privacy and security.
