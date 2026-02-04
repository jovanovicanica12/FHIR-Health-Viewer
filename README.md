# FHIR Health Viewer (Android)

Mini Android aplikacija koja demonstrira interoperabilnost u zdravstvu kroz korišćenje **FHIR (Fast Healthcare Interoperability Resources)** standarda.  
Aplikacija se povezuje na javni FHIR server i prikazuje podatke o pacijentima i njihovim merenjima (observations).

---

## Funkcionalnosti

- Prikaz liste pacijenata
- Search pacijenata po imenu
- Prikaz detalja pacijenta
- Prikaz/sakrivanje liste observations za izabranog pacijenta

---

## Tehnologije

- Kotlin
- Jetpack Compose (Material 3)
- Retrofit + Gson (REST komunikacija)
- FHIR REST API

---

## FHIR Server

Aplikacija koristi javni FHIR server (R4):

- Base URL: `https://server.fire.ly/r4/`

---

## Korišćeni endpointi

- `GET /Patient?_count=30&_summary=true`
- `GET /Observation?subject=Patient/{id}&_count=20&_summary=true&_sort=-date`

---

## Pokretanje projekta
### Preduslovi
- Android Studio
- Android SDK
- Internet konekcija

### Korak 1: Kloniranje repozitorijuma
```bash
git clone https://github.com/jovanovicanica12/FHIR-Health-Viewer.git 
```

### Korak 2: Otvori projekat u Android Studio

### Korak 3: Pokreni aplikaciju na emulatoru ili fizičkom uređaju