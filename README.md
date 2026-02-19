# Apartment Management System - SQLite CRUD Operations

A comprehensive Android application for managing apartment records using SQLite database. This app demonstrates full CRUD (Create, Read, Update, Delete) operations with an intuitive user interface.

## 📱 Features

- **Create Apartments**: Add new apartment records with detailed information
- **Read Apartments**: View all apartments in a scrollable list with complete details
- **Update Apartments**: Modify existing apartment records by ID
- **Delete Apartments**: Remove apartment records from the database
- **Smart UI Navigation**: Context-aware forms that show only relevant fields for each operation
- **Input Validation**: Validates user input for numeric fields and required fields
- **Daily Rent Calculation**: Automatically calculates daily rent from monthly rent amount

## 🏗️ Project Structure

```
app/
├── src/
│   ├── main/
│   │   ├── java/com/example/quiz_four/
│   │   │   ├── MainActivity.java          # Main CRUD operations activity
│   │   │   ├── ApartmentActivity.java     # Form for creating/updating apartments
│   │   │   ├── ApartmentListActivity.java # List view of all apartments
│   │   │   ├── ApartmentAdapter.java      # Custom adapter for ListView
│   │   │   ├── Apartment.java             # Apartment model class
│   │   │   └── DatabaseHelper.java        # SQLite database helper
│   │   └── res/
│   │       ├── layout/
│   │       │   ├── activity_main.xml           # Main activity layout
│   │       │   ├── activity_apartment.xml      # Apartment form layout
│   │       │   ├── activity_apartment_list.xml # List activity layout
│   │       │   └── item_apartment.xml          # List item layout
│   │       └── ...
```

## 🛠️ Technologies Used

- **Language**: Java
- **Platform**: Android
- **Database**: SQLite
- **UI Framework**: Android Material Design Components
- **Architecture**: MVC (Model-View-Controller)
- **Minimum SDK**: 24 (Android 7.0)
- **Target SDK**: 36 (Android 14+)

## 📋 Apartment Model

Each apartment record contains the following fields:

- `apartmentId` (Integer) - Auto-generated unique identifier
- `unitNumber` (String) - Apartment unit number
- `squareFootage` (Float) - Size of the apartment in square feet
- `rentAmount` (Double) - Monthly rent amount
- `isAirBnb` (Boolean) - Whether the apartment is available on AirBnB
- `allowsPets` (Boolean) - Pet-friendly status
- `location` (String) - Apartment location/address

## 🚀 Getting Started

### Prerequisites

- Android Studio (latest version recommended)
- Android SDK (API level 24 or higher)
- Java JDK 11 or higher
- Android device or emulator running Android 7.0+

### Installation

1. Clone the repository:
   ```bash
   git clone <repository-url>
   cd QUIZFOUR
   ```

2. Open the project in Android Studio:
   - File → Open → Select the project directory

3. Sync Gradle files:
   - Android Studio will automatically sync Gradle dependencies

4. Run the app:
   - Click the "Run" button or press `Shift + F10`
   - Select an emulator or connected device

## 💻 Usage

### Create Apartment
1. Click the **"Create"** button
2. Fill in the apartment details:
   - Unit Number (required)
   - Square Footage (optional)
   - Rent Amount (optional)
   - Check "Is AirBnB" if applicable
   - Check "Allows Pets" if applicable
   - Location (optional)
3. Click **"Save"** to create the apartment

### Read All Apartments
1. Click the **"Read All"** button
2. View all apartments displayed with:
   - Unit Number
   - Square Footage
   - Daily Rent (calculated from monthly rent)
   - AirBnB status
   - Pet-friendly status
   - Location

### Update Apartment
1. Click the **"Update"** button
2. Enter the **Apartment ID** of the apartment to update
3. Modify the fields you want to update
4. Click **"Update"** to save changes

### Delete Apartment
1. Click the **"Delete"** button
2. Enter the **Apartment ID** of the apartment to delete
3. Click **"Delete"** to confirm removal

## 🗄️ Database Schema

The SQLite database uses the following schema:

```sql
CREATE TABLE apartment (
    apartmentId INTEGER PRIMARY KEY AUTOINCREMENT,
    unitNumber TEXT,
    squareFootage REAL,
    rentAmount REAL,
    isAirBnb INTEGER,
    allowsPets INTEGER,
    location TEXT
)
```

## 📸 Screenshots

_Add screenshots of your app here_

## 🎨 UI Features

- **Material Design**: Modern Material Design 3 components
- **Responsive Layout**: Scrollable forms for different screen sizes
- **Context-Aware Forms**: Different forms shown based on selected operation
- **Card-Based Layout**: Clean card views for apartment items
- **Color Scheme**: Purple theme matching Material Design guidelines

## 🔧 Key Components

### DatabaseHelper
- Manages all SQLite database operations
- Handles CRUD operations for apartment records
- Provides methods for querying and updating data

### MainActivity
- Main entry point for CRUD operations
- Context-aware form display
- Handles user interactions and form submissions

### ApartmentListActivity
- Displays all apartments in a ListView
- Shows calculated daily rent
- Provides Edit and Delete buttons for each apartment

### ApartmentAdapter
- Custom adapter for displaying apartment items
- Handles Edit and Delete button clicks
- Formats apartment data for display

## 📝 Code Quality

- Comprehensive JavaDoc documentation
- Input validation for all user inputs
- Error handling with user-friendly messages
- Clean code structure following Android best practices

## 🤝 Contributing

Contributions are welcome! Please feel free to submit a Pull Request.

## 📄 License

This project is open source and available for educational purposes.

## 🙏 Acknowledgments

- **AI Assistant**: This project was developed with assistance from AI coding assistants (Cursor AI) for code generation, documentation, and implementation guidance.
- Android Material Design Components
- SQLite Database

## 👤 Author

**Idukundiriho Japhet**

## 📧 Contact

For questions or suggestions, please open an issue in the repository.

---

**Note**: This project was created as part of a learning exercise to demonstrate SQLite CRUD operations in Android development.
