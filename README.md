# Tajir - Android E-Commerce Application

A modern Android e-commerce application built with Jetpack Compose and following clean architecture principles.

## 🚀 Features

### Core Features
- **Product Catalog**: Browse and search products with advanced filtering
- **Shopping Cart**: Add, remove, and manage cart items
- **User Authentication**: Secure login and registration system
- **Multi-language Support**: Arabic, French, English with system language detection
- **Theme Customization**: Dynamic theming with color schemes and dark/light mode
- **Product Variants**: Support for product variations with pricing and discounts
- **Discount System**: Real-time discount calculations with expiry dates
- **Currency Formatting**: Localized DZD (Algerian Dinar) currency display
- **Favorites**: Save and manage favorite products
- **User Profiles**: Comprehensive user account management
- **Settings**: Customizable app preferences and configurations

### Technical Features
- **Offline Support**: Local data caching with Room database
- **Real-time Updates**: Live data synchronization
- **Image Optimization**: Cloudinary integration for image management
- **Network Resilience**: Robust API communication with Ktor
- **Material Design 3**: Modern UI with adaptive navigation
- **Responsive Design**: Optimized for different screen sizes

## 🏗️ Architecture

The project follows **Clean Architecture** principles with clear separation of concerns:

```
├── core/           # Shared utilities and base components
├── auth/           # Authentication module
├── main/           # Main navigation and UI components
├── settings/       # App settings and preferences
└── di/            # Dependency injection configuration
```

### Architecture Layers
- **Presentation Layer**: Compose UI components and ViewModels
- **Domain Layer**: Business logic and use cases
- **Data Layer**: Repository pattern with local and remote data sources

## 🛠️ Tech Stack

### Core Technologies
- **Kotlin** - Primary programming language
- **Jetpack Compose** - Modern UI toolkit
- **Material Design 3** - UI design system
- **Coroutines & Flow** - Asynchronous programming

### Architecture & DI
- **Koin** - Dependency injection framework
- **Clean Architecture** - Architectural pattern
- **MVVM** - Presentation layer pattern

### Database & Storage
- **Room** - Local database
- **DataStore** - Preferences storage
- **KSP** - Kotlin Symbol Processing

### Networking & API
- **Ktor** - HTTP client
- **Kotlinx Serialization** - JSON serialization
- **Gson** - Alternative JSON parsing

### UI & UX
- **Material 3 Expressive** - Enhanced Material Design components
- **Coil** - Image loading
- **Cloudinary** - Cloud image management

### Additional Libraries
- **Timber** - Logging
- **Material Kolor** - Dynamic color theming
- **KMPalette** - Color extraction
- **Truth** - Testing assertions

## 📱 Minimum Requirements

- **Android API 30** (Android 11)
- **Target SDK 36**
- **Compile SDK 36**
- **Java 21**
- **Kotlin 2.2**

## 🚀 Getting Started

### Prerequisites
- Android Studio Hedgehog or later
- JDK 21 or higher
- Git

### Installation

1. **Clone the repository**
   ```bash
   git clone https://github.com/YounesBouhouche/tajir-app.git
   cd tajir
   ```

2. **Open in Android Studio**
   - Open Android Studio
   - Select "Open an Existing Project"
   - Navigate to the cloned directory

3. **Configure Firebase (if applicable)**
   - Add your `google-services.json` to the `app/` directory
   - Configure Firebase services as needed

4. **Build and Run**
   ```bash
   ./gradlew assembleDebug
   ```

## 🏪 Key Modules

### Authentication Module (`auth/`)
- User registration and login
- Session management
- OAuth integration support

### Core Module (`core/`)
- **Domain Models**: Product, Order, User entities
- **Utilities**: Currency formatting, date conversion, discount calculations
- **UI Components**: Reusable Compose components
- **Database**: Room entities and DAOs

### Main Module (`main/`)
- Navigation setup
- Product listing and details
- Shopping cart functionality
- User profile management

### Settings Module (`settings/`)
- Theme customization
- Language selection
- App preferences
- Locale management

## 💰 Business Logic

### Currency System
- **DZD Support**: Full Algerian Dinar formatting
- **Localization**: Adapts to user's language preference
- **Discount Calculations**: Real-time price calculations with expiry validation

### Discount Engine
- **Variant-based Discounts**: Support for product variant-specific promotions
- **Time-based Validation**: Automatic discount expiry handling
- **Percentage Calculations**: Dynamic discount percentage computation

### Product Management
- **Multi-variant Support**: Size, color, and other variations
- **Inventory Tracking**: Real-time stock management
- **Image Gallery**: Multiple product images with optimization

## 🎨 UI/UX Features

- **Material Design 3**: Latest design principles
- **Dynamic Theming**: Adapts to system colors
- **Dark/Light Mode**: User preference or system-based
- **Smooth Animations**: Material motion throughout the app
- **Responsive Layout**: Works across different screen sizes
- **Accessibility**: Full accessibility support

## 🌍 Internationalization

Supported languages:
- **Arabic (ar)** - Primary language
- **French (fr)** - Secondary language  
- **English (en)** - International language
- **System Default** - Follows device language

## 🧪 Testing

The project includes comprehensive testing setup:
- **Unit Tests**: Business logic validation
- **Integration Tests**: Database and repository testing
- **UI Tests**: Compose UI testing with Espresso

Run tests:
```bash
./gradlew test
./gradlew connectedAndroidTest
```

## 📄 License

This project is licensed under the MIT License - see the [LICENSE](LICENSE) file for details.

## 🤝 Contributing

1. Fork the project
2. Create your feature branch (`git checkout -b feature/AmazingFeature`)
3. Commit your changes (`git commit -m 'Add some AmazingFeature'`)
4. Push to the branch (`git push origin feature/AmazingFeature`)
5. Open a Pull Request

## 📞 Support

For support and questions:
- Create an issue on GitHub
- Contact the development team

## 🔄 Version History

- **v1.0** - Initial release with core e-commerce functionality
- Multi-language support
- Product catalog and shopping cart
- User authentication and profiles

---

**Built with ❤️ using Jetpack Compose and Clean Architecture**
