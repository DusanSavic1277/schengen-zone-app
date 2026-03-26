# SchengenApp.v3

## Description
SchengenApp.v3 is a simple Java Swing desktop application for tracking how many Schengen days each person has left.

The application is intended for managing people who travel and need to stay within the 90 days in the last 180 days rule. For each person, the user can enter travel dates and the program automatically calculates how many available days remain.

## Main Features
- Add a new person to the list
- Delete an existing person
- View the number of remaining Schengen days for each person
- Select travel days from the previous 180 day period
- Automatically recalculate remaining days based on selected dates
- Save and load data from a local file so the information is preserved between application runs

## Technologies Used
- Java
- Java Swing for the graphical user interface
- Object Serialization for saving data

## Project Structure
- **Main** - starts the application
- **MainFrame** - main application window
- **Person** - model class that stores person data and reserved travel dates
- **DataService** - handles saving and loading data from data.dat
- **DaysTableModel** - connects the list of people to the table in the UI
- **DatePickerDialog** - dialog window for selecting travel dates

## How It Works
1. The application starts and loads previously saved people from the `data.dat` file.
2. The user can add a new person by entering a name.
3. Each person starts with 90 available days.
4. By clicking the value in the "Remaining Days" column, the user opens a dialog with selectable dates.
5. The application checks all selected dates inside the last 180 days and calculates the remaining number of days.
6. All changes are saved locally.

## Running the Project
You can run this project in any Java IDE such as:
- NetBeans
- IntelliJ IDEA
- Eclipse

Steps:
1. Open the project in your Java IDE.
2. Make sure a JDK is installed.
3. Run the Main class.

## Data Storage
The application stores data in a file named data.dat.
This file is used to save the list of people and their selected travel dates.

## Notes
This project was created for the company where my mother works. She asked whether something like this could be built because they needed a simple way to track Schengen stay days for their drivers. I agreed to make it in order to help and make their daily work a little easier.

The application is a simple desktop project intended for basic Schengen stay tracking. It uses a straightforward user interface and local file storage without external libraries.
