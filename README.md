# Body & Care Works

An Android e-commerce application for body and care products, built with Firebase for authentication and database management.

## Features

- User registration and login
- Product browsing and dashboard
- Shopping cart functionality
- Secure checkout process
- Firebase integration for real-time data

## Technologies Used

- **Language**: Java
- **Framework**: Android SDK
- **Backend**: Firebase (Authentication, Realtime Database, Analytics)
- **Image Loading**: Glide
- **UI**: Material Design Components

## Prerequisites

- Android Studio (latest version recommended)
- Minimum SDK: API 24 (Android 7.0)
- Target SDK: API 35 (Android 15)
- Java 11

## Setup Instructions

1. **Clone the repository**:
   ```bash
   git clone <repository-url>
   cd dhyey_desai_project2
   ```

2. **Open in Android Studio**:
   - Launch Android Studio
   - Select "Open an existing Android Studio project"
   - Navigate to the cloned directory and select it

3. **Configure Firebase**:
   - Ensure `google-services.json` is placed in the `app/` directory
   - The file should be obtained from your Firebase project console

4. **Build the project**:
   - Sync Gradle files
   - Run the app on an emulator or physical device

## Project Structure

- `app/src/main/java/`: Main source code
  - `MainActivity.java`: Entry point
  - `SignInActivity.java`: User sign-in
  - `LoginActivity.java`: User login
  - `DashboardActivity.java`: Product dashboard
  - `CartActivity.java`: Shopping cart
  - `CheckoutActivity.java`: Payment/checkout
  - `ThankyouActivity.java`: Order confirmation
- `app/src/main/res/`: Resources (layouts, drawables, etc.)
- `app/src/main/AndroidManifest.xml`: App manifest

## Permissions

- Internet access for Firebase communication

## Contributing

1. Fork the repository
2. Create a feature branch
3. Commit your changes
4. Push to the branch
5. Open a Pull Request

## License

This project is licensed under the MIT License - see the LICENSE file for details.