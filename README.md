# Android Image Processor (ML Kit App)

An Android app that lets users capture or select photos, analyze them using **Google Firebase Machine Learning (ML) Kit** — including barcode detection, image content (labeling) recognition, and text (OCR) extraction — and save/edit the results in **Firebase Realtime Database**.

## Features

- **Capture or select images** — take a photo with the camera or choose one from the device gallery
- **ML Kit analysis** — automatically runs one of three readers on the chosen image:
- **Barcode Reader** — detects and decodes barcodes/QR codes
- **Content Reader** — recognizes image content/labels with confidence scores
- **Text Reader (OCR)** — extracts text from the image
- **Edit results** — review and edit the ML Kit output before saving
- **Firebase Realtime Database** — save, update, and delete analyzed results
- **List view** — browse all previously analyzed images and their results, with options to view, edit, or delete each entry

## Tech Stack

- **Language:** Java/Kotlin (Android)
- **IDE:** Android Studio
- **ML:** Google Firebase ML Kit (Barcode Scanning, Image Labeling, Text Recognition)
- **Backend:** Firebase Realtime Database
- **Storage:** Device internal storage / gallery for images

## App Flow

The app is built around 7 activities:

| Activity | Purpose |
|---|---|
| **Activity 1** | Start screen — choose Barcode Reader, Content Reader, Text Reader, or view the List of Analysed Images |
| **Activity 2** | Get Image screen — displays the selected reader type; buttons to Open Camera or Load Image |
| **Activity 3** | Built-in camera activity — capture a photo |
| **Activity 4** | Built-in gallery picker — select an existing image |
| **Activity 5** | Edit screen — shows the ML Kit result as editable text alongside the image; Save writes to Firebase and returns to the list |
| **Activity 6** | List view — shows all analyzed images/results loaded from Firebase (images from local storage); tapping an item opens Activity 7 |
| **Activity 7** | Item detail screen — Edit (goes to Activity 5), Delete (removes from list + Firebase), or Cancel (returns to list unchanged) |

**Flow summary:**
1. User picks a reader on Activity 1 → Activity 2.
2. User captures (Activity 3) or loads (Activity 4) an image.
3. Image is sent to ML Kit; result is shown on Activity 2 with an Edit button.
4. Edit opens Activity 5, where the user edits the text and taps Save.
5. Save writes the entry to Firebase Realtime Database and opens Activity 6 (list view).
6. Tapping a list item opens Activity 7, showing Edit / Delete / Cancel options.

## Data Model (Firebase Realtime Database)

Each analyzed entry is stored with:

```json
{
  "filename": "20250226105714311713",
  "reader": "Barcode Reader",
  "text": "Detected barcode: WIFI:S:SB1Guest;P:12345;T:WEP;;"
}
```

- `filename` — used to link back to the locally stored image
- `reader` — which ML Kit reader was used (Barcode / Content / Text)
- `text` — the (possibly user-edited) analysis result

## Prerequisites

- [Android Studio](https://developer.android.com/studio) (latest stable version)
- A [Firebase project](https://console.firebase.google.com/) with:
  - **Realtime Database** enabled
  - **ML Kit** APIs enabled (Barcode Scanning, Image Labeling, Text Recognition)
- Your `google-services.json` file placed in the app module directory
- A physical device or emulator with camera support (for full functionality)

## Setup & Usage

1. Clone/open the project in Android Studio.
2. Add your own `google-services.json` (from your Firebase project) to the `app/` directory.
3. Sync Gradle to download dependencies (ML Kit, Firebase Realtime Database, etc.).
4. Build and run on a device or emulator.
5. From the start screen, choose a reader, capture/load an image, review the ML Kit result, edit if needed, and save.
6. View, edit, or delete saved entries from the **List of Analysed Images** screen.

## Permissions

The app requests the following at runtime:
- **Camera** — to capture photos
- **Storage/Media access** — to load images from the gallery and save captured photos

## Project Structure

```
.
├── app/
│   ├── src/main/java/...          # Activities (1–7) and supporting classes
│   ├── src/main/res/layout/       # XML layouts for each activity
│   ├── google-services.json       # Firebase config (not committed to VCS)
├── build.gradle
└── README.md
```

## Notes

- Built entirely from scratch in Android Studio for the *Mobile Technologies (11492)* take-home assignment, University of Canberra.
- Uses Firebase ML Kit for on-device/cloud analysis rather than any custom-trained model.

## License

This project was created for academic purposes as part of a university assignment.
